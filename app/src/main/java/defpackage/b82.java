package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class b82 {
    public static final b82 a = new b82();
    private static final t51 b = w51.a(e.n);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements jr0 {
        final /* synthetic */ ClassLoader n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ClassLoader classLoader) {
            super(0);
            this.n = classLoader;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            boolean z;
            b82 b82Var = b82.a;
            Class l = b82Var.l(this.n);
            Method method = l.getMethod("getBounds", null);
            Method method2 = l.getMethod("getType", null);
            Method method3 = l.getMethod("getState", null);
            v11.d(method, "getBoundsMethod");
            if (b82Var.j(method, s32.b(Rect.class)) && b82Var.o(method)) {
                v11.d(method2, "getTypeMethod");
                Class cls = Integer.TYPE;
                if (b82Var.j(method2, s32.b(cls)) && b82Var.o(method2)) {
                    v11.d(method3, "getStateMethod");
                    if (b82Var.j(method3, s32.b(cls)) && b82Var.o(method3)) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements jr0 {
        final /* synthetic */ ClassLoader n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ClassLoader classLoader) {
            super(0);
            this.n = classLoader;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            boolean z;
            b82 b82Var = b82.a;
            Method method = b82Var.t(this.n).getMethod("getWindowLayoutComponent", null);
            Class v = b82Var.v(this.n);
            v11.d(method, "getWindowLayoutComponentMethod");
            if (b82Var.o(method)) {
                v11.d(v, "windowLayoutComponentClass");
                if (b82Var.k(method, v)) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends z41 implements jr0 {
        final /* synthetic */ ClassLoader n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ClassLoader classLoader) {
            super(0);
            this.n = classLoader;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            b82 b82Var = b82.a;
            Class v = b82Var.v(this.n);
            boolean z = false;
            Method method = v.getMethod("addWindowLayoutInfoListener", Activity.class, c82.a());
            Method method2 = v.getMethod("removeWindowLayoutInfoListener", c82.a());
            v11.d(method, "addListenerMethod");
            if (b82Var.o(method)) {
                v11.d(method2, "removeListenerMethod");
                if (b82Var.o(method2)) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends z41 implements jr0 {
        final /* synthetic */ ClassLoader n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ClassLoader classLoader) {
            super(0);
            this.n = classLoader;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean b() {
            b82 b82Var = b82.a;
            Method declaredMethod = b82Var.u(this.n).getDeclaredMethod("getWindowExtensions", null);
            Class t = b82Var.t(this.n);
            v11.d(declaredMethod, "getWindowExtensionsMethod");
            v11.d(t, "windowExtensionsClass");
            return Boolean.valueOf(b82Var.k(declaredMethod, t) && b82Var.o(declaredMethod));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class e extends z41 implements jr0 {
        public static final e n = new e();

        e() {
            super(0);
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WindowLayoutComponent b() {
            ClassLoader classLoader = b82.class.getClassLoader();
            if (classLoader == null || !b82.a.i(classLoader)) {
                return null;
            }
            try {
                return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
            } catch (UnsupportedOperationException unused) {
                return null;
            }
        }
    }

    private b82() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i(ClassLoader classLoader) {
        return Build.VERSION.SDK_INT >= 24 && r(classLoader) && p(classLoader) && q(classLoader) && n(classLoader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean j(Method method, c41 c41Var) {
        return k(method, z31.a(c41Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean k(Method method, Class cls) {
        return method.getReturnType().equals(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Class l(ClassLoader classLoader) {
        return classLoader.loadClass("androidx.window.extensions.layout.FoldingFeature");
    }

    private final boolean n(ClassLoader classLoader) {
        return s(new a(classLoader));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o(Method method) {
        return Modifier.isPublic(method.getModifiers());
    }

    private final boolean p(ClassLoader classLoader) {
        return s(new b(classLoader));
    }

    private final boolean q(ClassLoader classLoader) {
        return s(new c(classLoader));
    }

    private final boolean r(ClassLoader classLoader) {
        return s(new d(classLoader));
    }

    private final boolean s(jr0 jr0Var) {
        try {
            return ((Boolean) jr0Var.b()).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Class t(ClassLoader classLoader) {
        return classLoader.loadClass("androidx.window.extensions.WindowExtensions");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Class u(ClassLoader classLoader) {
        return classLoader.loadClass("androidx.window.extensions.WindowExtensionsProvider");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Class v(ClassLoader classLoader) {
        return classLoader.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
    }

    public final WindowLayoutComponent m() {
        return (WindowLayoutComponent) b.getValue();
    }
}
