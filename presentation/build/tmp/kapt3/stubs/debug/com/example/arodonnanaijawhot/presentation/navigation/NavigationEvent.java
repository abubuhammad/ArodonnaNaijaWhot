package com.example.arodonnanaijawhot.presentation.navigation;

/**
 * Navigation events that can be triggered from ViewModels.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b\u00a8\u0006\t"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/navigation/NavigationEvent;", "", "()V", "NavigateBack", "NavigateTo", "NavigateWithArg", "Lcom/example/arodonnanaijawhot/presentation/navigation/NavigationEvent$NavigateBack;", "Lcom/example/arodonnanaijawhot/presentation/navigation/NavigationEvent$NavigateTo;", "Lcom/example/arodonnanaijawhot/presentation/navigation/NavigationEvent$NavigateWithArg;", "presentation_debug"})
public abstract class NavigationEvent {
    
    private NavigationEvent() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/navigation/NavigationEvent$NavigateBack;", "Lcom/example/arodonnanaijawhot/presentation/navigation/NavigationEvent;", "()V", "presentation_debug"})
    public static final class NavigateBack extends com.example.arodonnanaijawhot.presentation.navigation.NavigationEvent {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.arodonnanaijawhot.presentation.navigation.NavigationEvent.NavigateBack INSTANCE = null;
        
        private NavigateBack() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/navigation/NavigationEvent$NavigateTo;", "Lcom/example/arodonnanaijawhot/presentation/navigation/NavigationEvent;", "screen", "Lcom/example/arodonnanaijawhot/presentation/navigation/Screen;", "(Lcom/example/arodonnanaijawhot/presentation/navigation/Screen;)V", "getScreen", "()Lcom/example/arodonnanaijawhot/presentation/navigation/Screen;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "presentation_debug"})
    public static final class NavigateTo extends com.example.arodonnanaijawhot.presentation.navigation.NavigationEvent {
        @org.jetbrains.annotations.NotNull()
        private final com.example.arodonnanaijawhot.presentation.navigation.Screen screen = null;
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.arodonnanaijawhot.presentation.navigation.Screen component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.arodonnanaijawhot.presentation.navigation.NavigationEvent.NavigateTo copy(@org.jetbrains.annotations.NotNull()
        com.example.arodonnanaijawhot.presentation.navigation.Screen screen) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
        
        public NavigateTo(@org.jetbrains.annotations.NotNull()
        com.example.arodonnanaijawhot.presentation.navigation.Screen screen) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.arodonnanaijawhot.presentation.navigation.Screen getScreen() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u00c6\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0006H\u00d6\u0001R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2 = {"Lcom/example/arodonnanaijawhot/presentation/navigation/NavigationEvent$NavigateWithArg;", "Lcom/example/arodonnanaijawhot/presentation/navigation/NavigationEvent;", "screen", "Lcom/example/arodonnanaijawhot/presentation/navigation/Screen;", "args", "", "", "", "(Lcom/example/arodonnanaijawhot/presentation/navigation/Screen;Ljava/util/Map;)V", "getArgs", "()Ljava/util/Map;", "getScreen", "()Lcom/example/arodonnanaijawhot/presentation/navigation/Screen;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "presentation_debug"})
    public static final class NavigateWithArg extends com.example.arodonnanaijawhot.presentation.navigation.NavigationEvent {
        @org.jetbrains.annotations.NotNull()
        private final com.example.arodonnanaijawhot.presentation.navigation.Screen screen = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.Map<java.lang.String, java.lang.Object> args = null;
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.arodonnanaijawhot.presentation.navigation.Screen component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, java.lang.Object> component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.arodonnanaijawhot.presentation.navigation.NavigationEvent.NavigateWithArg copy(@org.jetbrains.annotations.NotNull()
        com.example.arodonnanaijawhot.presentation.navigation.Screen screen, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, ? extends java.lang.Object> args) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
        
        public NavigateWithArg(@org.jetbrains.annotations.NotNull()
        com.example.arodonnanaijawhot.presentation.navigation.Screen screen, @org.jetbrains.annotations.NotNull()
        java.util.Map<java.lang.String, ? extends java.lang.Object> args) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.arodonnanaijawhot.presentation.navigation.Screen getScreen() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.Map<java.lang.String, java.lang.Object> getArgs() {
            return null;
        }
    }
}