package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ri2 {
    public static final ri2 a = new ri2();
    private static final ra1 b = va1.a(e.m);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements lv0 {
        final /* synthetic */ ClassLoader m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ClassLoader classLoader) {
            super(0);
            this.m = classLoader;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            boolean z;
            ri2 ri2Var = ri2.a;
            Class l = ri2Var.l(this.m);
            Method method = l.getMethod("getBounds", null);
            Method method2 = l.getMethod("getType", null);
            Method method3 = l.getMethod("getState", null);
            k61.d(method, "getBoundsMethod");
            if (ri2Var.j(method, kd2.b(Rect.class)) && ri2Var.o(method)) {
                k61.d(method2, "getTypeMethod");
                Class cls = Integer.TYPE;
                if (ri2Var.j(method2, kd2.b(cls)) && ri2Var.o(method2)) {
                    k61.d(method3, "getStateMethod");
                    if (ri2Var.j(method3, kd2.b(cls)) && ri2Var.o(method3)) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends x91 implements lv0 {
        final /* synthetic */ ClassLoader m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ClassLoader classLoader) {
            super(0);
            this.m = classLoader;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            boolean z;
            ri2 ri2Var = ri2.a;
            Method method = ri2Var.t(this.m).getMethod("getWindowLayoutComponent", null);
            Class v = ri2Var.v(this.m);
            k61.d(method, "getWindowLayoutComponentMethod");
            if (ri2Var.o(method)) {
                k61.d(v, "windowLayoutComponentClass");
                if (ri2Var.k(method, v)) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends x91 implements lv0 {
        final /* synthetic */ ClassLoader m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ClassLoader classLoader) {
            super(0);
            this.m = classLoader;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            ri2 ri2Var = ri2.a;
            Class v = ri2Var.v(this.m);
            boolean z = false;
            Method method = v.getMethod("addWindowLayoutInfoListener", Activity.class, si2.a());
            Method method2 = v.getMethod("removeWindowLayoutInfoListener", si2.a());
            k61.d(method, "addListenerMethod");
            if (ri2Var.o(method)) {
                k61.d(method2, "removeListenerMethod");
                if (ri2Var.o(method2)) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends x91 implements lv0 {
        final /* synthetic */ ClassLoader m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ClassLoader classLoader) {
            super(0);
            this.m = classLoader;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            ri2 ri2Var = ri2.a;
            Method declaredMethod = ri2Var.u(this.m).getDeclaredMethod("getWindowExtensions", null);
            Class t = ri2Var.t(this.m);
            k61.d(declaredMethod, "getWindowExtensionsMethod");
            k61.d(t, "windowExtensionsClass");
            return Boolean.valueOf(ri2Var.k(declaredMethod, t) && ri2Var.o(declaredMethod));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class e extends x91 implements lv0 {
        public static final e m = new e();

        e() {
            super(0);
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WindowLayoutComponent invoke() {
            ClassLoader classLoader = ri2.class.getClassLoader();
            if (classLoader == null || !ri2.a.i(classLoader)) {
                return null;
            }
            try {
                return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
            } catch (UnsupportedOperationException unused) {
                return null;
            }
        }
    }

    private ri2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i(ClassLoader classLoader) {
        return Build.VERSION.SDK_INT >= 24 && r(classLoader) && p(classLoader) && q(classLoader) && n(classLoader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean j(Method method, w81 w81Var) {
        return k(method, t81.a(w81Var));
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

    private final boolean s(lv0 lv0Var) {
        try {
            return ((Boolean) lv0Var.invoke()).booleanValue();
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
