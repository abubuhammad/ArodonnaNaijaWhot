package com.example.arodonnanaijawhot.presentation.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n\u00a8\u0006\u000b"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState;", "", "()V", "Authenticated", "Idle", "Loading", "Unauthenticated", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState$Authenticated;", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState$Idle;", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState$Loading;", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState$Unauthenticated;", "presentation_debug"})
public abstract class AuthState {
    
    private AuthState() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState$Authenticated;", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState;", "()V", "presentation_debug"})
    public static final class Authenticated extends com.example.arodonnanaijawhot.presentation.viewmodel.AuthState {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.arodonnanaijawhot.presentation.viewmodel.AuthState.Authenticated INSTANCE = null;
        
        private Authenticated() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState$Idle;", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState;", "()V", "presentation_debug"})
    public static final class Idle extends com.example.arodonnanaijawhot.presentation.viewmodel.AuthState {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.arodonnanaijawhot.presentation.viewmodel.AuthState.Idle INSTANCE = null;
        
        private Idle() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState$Loading;", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState;", "()V", "presentation_debug"})
    public static final class Loading extends com.example.arodonnanaijawhot.presentation.viewmodel.AuthState {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.arodonnanaijawhot.presentation.viewmodel.AuthState.Loading INSTANCE = null;
        
        private Loading() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState$Unauthenticated;", "Lcom/example/arodonnanaijawhot/presentation/viewmodel/AuthState;", "()V", "presentation_debug"})
    public static final class Unauthenticated extends com.example.arodonnanaijawhot.presentation.viewmodel.AuthState {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.arodonnanaijawhot.presentation.viewmodel.AuthState.Unauthenticated INSTANCE = null;
        
        private Unauthenticated() {
        }
    }
}