package com.Nexus.Nexus.config;

import com.Nexus.Nexus.models.MyUserDetails;
import com.Nexus.Nexus.services.JWTService;
import com.Nexus.Nexus.services.MyUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

import java.security.Principal;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Autowired
    JWTService jwtService;

    @Autowired
    private MyUserDetailsService myUserDetailsService;

    @Override
    public void configureClientInboundChannel(ChannelRegistration registration) {
        registration.interceptors(new ChannelInterceptor() {
            @Override
            public Message<?> preSend(Message<?> message, MessageChannel channel) {
                StompHeaderAccessor accessor =
                        MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);

                if (StompCommand.CONNECT.equals(accessor.getCommand())) {
                    String authHeader = accessor.getFirstNativeHeader("Authorization");

                    if (authHeader != null && authHeader.startsWith("Bearer ")) {
                        String token = authHeader.substring(7);

                        String username = jwtService.extractUsername(token);
                        String userId = jwtService.extractUserId(token);

                        if (username != null && userId != null) {
                            UserDetails userDetails = myUserDetailsService.loadUserByUsername(username);

                            if (jwtService.validateToken(token, userDetails)) {
                                Principal principal = new UsernamePasswordAuthenticationToken(
                                        userId.toString(),
                                        null,
                                        userDetails.getAuthorities()
                                );

                                accessor.setUser(principal);
                                System.out.println("WebSocket User Authenticated: " + userId);
                            }
                        }
                    }
                }
                return message;
            }
        });
    }



    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.setApplicationDestinationPrefixes("/app");
        //to enable 1-1 messaging
        registry.enableSimpleBroker("/queue","/topic");
        registry.setUserDestinationPrefix("/user");
    }
}
