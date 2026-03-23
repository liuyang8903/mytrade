package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class z03 {
    public static final z03 b;
    private final l a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        private static Field a;
        private static Field b;
        private static Field c;
        private static boolean d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                c = declaredField3;
                declaredField3.setAccessible(true);
                d = true;
            } catch (ReflectiveOperationException e) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
            }
        }

        public static z03 a(View view) {
            if (d && view.isAttachedToWindow()) {
                try {
                    Object obj = a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) b.get(obj);
                        Rect rect2 = (Rect) c.get(obj);
                        if (rect != null && rect2 != null) {
                            z03 a2 = new b().c(c11.c(rect)).d(c11.c(rect2)).a();
                            a2.u(a2);
                            a2.d(view.getRootView());
                            return a2;
                        }
                    }
                } catch (IllegalAccessException e) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e.getMessage(), e);
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class e extends d {
        e() {
        }

        @Override // z03.f
        void c(int i, c11 c11Var) {
            this.c.setInsets(n.a(i), c11Var.f());
        }

        e(z03 z03Var) {
            super(z03Var);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class f {
        private final z03 a;
        c11[] b;

        f() {
            this(new z03((z03) null));
        }

        protected final void a() {
            c11[] c11VarArr = this.b;
            if (c11VarArr != null) {
                c11 c11Var = c11VarArr[m.b(1)];
                c11 c11Var2 = this.b[m.b(2)];
                if (c11Var2 == null) {
                    c11Var2 = this.a.f(2);
                }
                if (c11Var == null) {
                    c11Var = this.a.f(1);
                }
                g(c11.a(c11Var, c11Var2));
                c11 c11Var3 = this.b[m.b(16)];
                if (c11Var3 != null) {
                    f(c11Var3);
                }
                c11 c11Var4 = this.b[m.b(32)];
                if (c11Var4 != null) {
                    d(c11Var4);
                }
                c11 c11Var5 = this.b[m.b(64)];
                if (c11Var5 != null) {
                    h(c11Var5);
                }
            }
        }

        abstract z03 b();

        void c(int i, c11 c11Var) {
            if (this.b == null) {
                this.b = new c11[9];
            }
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    this.b[m.b(i2)] = c11Var;
                }
            }
        }

        abstract void e(c11 c11Var);

        abstract void g(c11 c11Var);

        f(z03 z03Var) {
            this.a = z03Var;
        }

        void d(c11 c11Var) {
        }

        void f(c11 c11Var) {
        }

        void h(c11 c11Var) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class i extends h {
        i(z03 z03Var, WindowInsets windowInsets) {
            super(z03Var, windowInsets);
        }

        @Override // z03.l
        z03 a() {
            WindowInsets consumeDisplayCutout;
            consumeDisplayCutout = this.c.consumeDisplayCutout();
            return z03.x(consumeDisplayCutout);
        }

        @Override // z03.g, z03.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.c, iVar.c) && Objects.equals(this.g, iVar.g);
        }

        @Override // z03.l
        ie0 f() {
            DisplayCutout displayCutout;
            displayCutout = this.c.getDisplayCutout();
            return ie0.e(displayCutout);
        }

        @Override // z03.l
        public int hashCode() {
            return this.c.hashCode();
        }

        i(z03 z03Var, i iVar) {
            super(z03Var, iVar);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class k extends j {
        static final z03 q;

        static {
            WindowInsets windowInsets;
            windowInsets = WindowInsets.CONSUMED;
            q = z03.x(windowInsets);
        }

        k(z03 z03Var, WindowInsets windowInsets) {
            super(z03Var, windowInsets);
        }

        @Override // z03.g, z03.l
        public c11 g(int i) {
            Insets insets;
            insets = this.c.getInsets(n.a(i));
            return c11.e(insets);
        }

        @Override // z03.g, z03.l
        public boolean p(int i) {
            boolean isVisible;
            isVisible = this.c.isVisible(n.a(i));
            return isVisible;
        }

        k(z03 z03Var, k kVar) {
            super(z03Var, kVar);
        }

        @Override // z03.g, z03.l
        final void d(View view) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class m {
        public static int a() {
            return 8;
        }

        static int b(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 4) {
                return 2;
            }
            if (i == 8) {
                return 3;
            }
            if (i == 16) {
                return 4;
            }
            if (i == 32) {
                return 5;
            }
            if (i == 64) {
                return 6;
            }
            if (i == 128) {
                return 7;
            }
            if (i == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i);
        }

        public static int c() {
            return 32;
        }

        public static int d() {
            return 7;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class n {
        static int a(int i) {
            int statusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i & i3) != 0) {
                    if (i3 == 1) {
                        statusBars = WindowInsets.Type.statusBars();
                    } else if (i3 == 2) {
                        statusBars = WindowInsets.Type.navigationBars();
                    } else if (i3 == 4) {
                        statusBars = WindowInsets.Type.captionBar();
                    } else if (i3 == 8) {
                        statusBars = WindowInsets.Type.ime();
                    } else if (i3 == 16) {
                        statusBars = WindowInsets.Type.systemGestures();
                    } else if (i3 == 32) {
                        statusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i3 == 64) {
                        statusBars = WindowInsets.Type.tappableElement();
                    } else if (i3 == 128) {
                        statusBars = WindowInsets.Type.displayCutout();
                    }
                    i2 |= statusBars;
                }
            }
            return i2;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = k.q;
        } else {
            b = l.b;
        }
    }

    private z03(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.a = new k(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.a = new j(this, windowInsets);
        } else if (i2 >= 28) {
            this.a = new i(this, windowInsets);
        } else {
            this.a = new h(this, windowInsets);
        }
    }

    static c11 o(c11 c11Var, int i2, int i3, int i4, int i5) {
        int max = Math.max(0, c11Var.a - i2);
        int max2 = Math.max(0, c11Var.b - i3);
        int max3 = Math.max(0, c11Var.c - i4);
        int max4 = Math.max(0, c11Var.d - i5);
        return (max == i2 && max2 == i3 && max3 == i4 && max4 == i5) ? c11Var : c11.b(max, max2, max3, max4);
    }

    public static z03 x(WindowInsets windowInsets) {
        return y(windowInsets, null);
    }

    public static z03 y(WindowInsets windowInsets, View view) {
        z03 z03Var = new z03((WindowInsets) ow1.g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            z03Var.u(ix2.J(view));
            z03Var.d(view.getRootView());
        }
        return z03Var;
    }

    public z03 a() {
        return this.a.a();
    }

    public z03 b() {
        return this.a.b();
    }

    public z03 c() {
        return this.a.c();
    }

    void d(View view) {
        this.a.d(view);
    }

    public ie0 e() {
        return this.a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z03) {
            return tp1.a(this.a, ((z03) obj).a);
        }
        return false;
    }

    public c11 f(int i2) {
        return this.a.g(i2);
    }

    public c11 g() {
        return this.a.i();
    }

    public c11 h() {
        return this.a.j();
    }

    public int hashCode() {
        l lVar = this.a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    public int i() {
        return this.a.k().d;
    }

    public int j() {
        return this.a.k().a;
    }

    public int k() {
        return this.a.k().c;
    }

    public int l() {
        return this.a.k().b;
    }

    public boolean m() {
        return !this.a.k().equals(c11.e);
    }

    public z03 n(int i2, int i3, int i4, int i5) {
        return this.a.m(i2, i3, i4, i5);
    }

    public boolean p() {
        return this.a.n();
    }

    public boolean q(int i2) {
        return this.a.p(i2);
    }

    public z03 r(int i2, int i3, int i4, int i5) {
        return new b(this).d(c11.b(i2, i3, i4, i5)).a();
    }

    void s(c11[] c11VarArr) {
        this.a.q(c11VarArr);
    }

    void t(c11 c11Var) {
        this.a.r(c11Var);
    }

    void u(z03 z03Var) {
        this.a.s(z03Var);
    }

    void v(c11 c11Var) {
        this.a.t(c11Var);
    }

    public WindowInsets w() {
        l lVar = this.a;
        if (lVar instanceof g) {
            return ((g) lVar).c;
        }
        return null;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class c extends f {
        private static Field e = null;
        private static boolean f = false;
        private static Constructor g = null;
        private static boolean h = false;
        private WindowInsets c;
        private c11 d;

        c() {
            this.c = i();
        }

        private static WindowInsets i() {
            if (!f) {
                try {
                    e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
                }
                f = true;
            }
            Field field = e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
                }
            }
            if (!h) {
                try {
                    g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
                }
                h = true;
            }
            Constructor constructor = g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
                }
            }
            return null;
        }

        @Override // z03.f
        z03 b() {
            a();
            z03 x = z03.x(this.c);
            x.s(this.b);
            x.v(this.d);
            return x;
        }

        @Override // z03.f
        void e(c11 c11Var) {
            this.d = c11Var;
        }

        @Override // z03.f
        void g(c11 c11Var) {
            WindowInsets windowInsets = this.c;
            if (windowInsets != null) {
                this.c = windowInsets.replaceSystemWindowInsets(c11Var.a, c11Var.b, c11Var.c, c11Var.d);
            }
        }

        c(z03 z03Var) {
            super(z03Var);
            this.c = z03Var.w();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class d extends f {
        final WindowInsets.Builder c;

        d() {
            this.c = h13.a();
        }

        @Override // z03.f
        z03 b() {
            WindowInsets build;
            a();
            build = this.c.build();
            z03 x = z03.x(build);
            x.s(this.b);
            return x;
        }

        @Override // z03.f
        void d(c11 c11Var) {
            this.c.setMandatorySystemGestureInsets(c11Var.f());
        }

        @Override // z03.f
        void e(c11 c11Var) {
            this.c.setStableInsets(c11Var.f());
        }

        @Override // z03.f
        void f(c11 c11Var) {
            this.c.setSystemGestureInsets(c11Var.f());
        }

        @Override // z03.f
        void g(c11 c11Var) {
            this.c.setSystemWindowInsets(c11Var.f());
        }

        @Override // z03.f
        void h(c11 c11Var) {
            this.c.setTappableElementInsets(c11Var.f());
        }

        d(z03 z03Var) {
            super(z03Var);
            WindowInsets.Builder a;
            WindowInsets w = z03Var.w();
            if (w != null) {
                a = g13.a(w);
            } else {
                a = h13.a();
            }
            this.c = a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class h extends g {
        private c11 m;

        h(z03 z03Var, WindowInsets windowInsets) {
            super(z03Var, windowInsets);
            this.m = null;
        }

        @Override // z03.l
        z03 b() {
            return z03.x(this.c.consumeStableInsets());
        }

        @Override // z03.l
        z03 c() {
            return z03.x(this.c.consumeSystemWindowInsets());
        }

        @Override // z03.l
        final c11 i() {
            if (this.m == null) {
                this.m = c11.b(this.c.getStableInsetLeft(), this.c.getStableInsetTop(), this.c.getStableInsetRight(), this.c.getStableInsetBottom());
            }
            return this.m;
        }

        @Override // z03.l
        boolean n() {
            return this.c.isConsumed();
        }

        @Override // z03.l
        public void t(c11 c11Var) {
            this.m = c11Var;
        }

        h(z03 z03Var, h hVar) {
            super(z03Var, hVar);
            this.m = null;
            this.m = hVar.m;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class g extends l {
        private static boolean h = false;
        private static Method i;
        private static Class j;
        private static Field k;
        private static Field l;
        final WindowInsets c;
        private c11[] d;
        private c11 e;
        private z03 f;
        c11 g;

        g(z03 z03Var, WindowInsets windowInsets) {
            super(z03Var);
            this.e = null;
            this.c = windowInsets;
        }

        @SuppressLint({"WrongConstant"})
        private c11 u(int i2, boolean z) {
            c11 c11Var = c11.e;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i2 & i3) != 0) {
                    c11Var = c11.a(c11Var, v(i3, z));
                }
            }
            return c11Var;
        }

        private c11 w() {
            z03 z03Var = this.f;
            return z03Var != null ? z03Var.g() : c11.e;
        }

        private c11 x(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!h) {
                z();
            }
            Method method = i;
            if (method != null && j != null && k != null) {
                try {
                    Object invoke = method.invoke(view, null);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) k.get(l.get(invoke));
                    if (rect != null) {
                        return c11.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void z() {
            try {
                i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                j = cls;
                k = cls.getDeclaredField("mVisibleInsets");
                l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                k.setAccessible(true);
                l.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
            h = true;
        }

        @Override // z03.l
        void d(View view) {
            c11 x = x(view);
            if (x == null) {
                x = c11.e;
            }
            r(x);
        }

        @Override // z03.l
        void e(z03 z03Var) {
            z03Var.u(this.f);
            z03Var.t(this.g);
        }

        @Override // z03.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.g, ((g) obj).g);
            }
            return false;
        }

        @Override // z03.l
        public c11 g(int i2) {
            return u(i2, false);
        }

        @Override // z03.l
        final c11 k() {
            if (this.e == null) {
                this.e = c11.b(this.c.getSystemWindowInsetLeft(), this.c.getSystemWindowInsetTop(), this.c.getSystemWindowInsetRight(), this.c.getSystemWindowInsetBottom());
            }
            return this.e;
        }

        @Override // z03.l
        z03 m(int i2, int i3, int i4, int i5) {
            b bVar = new b(z03.x(this.c));
            bVar.d(z03.o(k(), i2, i3, i4, i5));
            bVar.c(z03.o(i(), i2, i3, i4, i5));
            return bVar.a();
        }

        @Override // z03.l
        boolean o() {
            return this.c.isRound();
        }

        @Override // z03.l
        @SuppressLint({"WrongConstant"})
        boolean p(int i2) {
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i2 & i3) != 0 && !y(i3)) {
                    return false;
                }
            }
            return true;
        }

        @Override // z03.l
        public void q(c11[] c11VarArr) {
            this.d = c11VarArr;
        }

        @Override // z03.l
        void r(c11 c11Var) {
            this.g = c11Var;
        }

        @Override // z03.l
        void s(z03 z03Var) {
            this.f = z03Var;
        }

        protected c11 v(int i2, boolean z) {
            c11 g;
            int i3;
            if (i2 == 1) {
                return z ? c11.b(0, Math.max(w().b, k().b), 0, 0) : c11.b(0, k().b, 0, 0);
            }
            if (i2 == 2) {
                if (z) {
                    c11 w = w();
                    c11 i4 = i();
                    return c11.b(Math.max(w.a, i4.a), 0, Math.max(w.c, i4.c), Math.max(w.d, i4.d));
                }
                c11 k2 = k();
                z03 z03Var = this.f;
                g = z03Var != null ? z03Var.g() : null;
                int i5 = k2.d;
                if (g != null) {
                    i5 = Math.min(i5, g.d);
                }
                return c11.b(k2.a, 0, k2.c, i5);
            }
            if (i2 != 8) {
                if (i2 == 16) {
                    return j();
                }
                if (i2 == 32) {
                    return h();
                }
                if (i2 == 64) {
                    return l();
                }
                if (i2 != 128) {
                    return c11.e;
                }
                z03 z03Var2 = this.f;
                ie0 e = z03Var2 != null ? z03Var2.e() : f();
                return e != null ? c11.b(e.b(), e.d(), e.c(), e.a()) : c11.e;
            }
            c11[] c11VarArr = this.d;
            g = c11VarArr != null ? c11VarArr[m.b(8)] : null;
            if (g != null) {
                return g;
            }
            c11 k3 = k();
            c11 w2 = w();
            int i6 = k3.d;
            if (i6 > w2.d) {
                return c11.b(0, 0, 0, i6);
            }
            c11 c11Var = this.g;
            return (c11Var == null || c11Var.equals(c11.e) || (i3 = this.g.d) <= w2.d) ? c11.e : c11.b(0, 0, 0, i3);
        }

        protected boolean y(int i2) {
            if (i2 != 1 && i2 != 2) {
                if (i2 == 4) {
                    return false;
                }
                if (i2 != 8 && i2 != 128) {
                    return true;
                }
            }
            return !v(i2, false).equals(c11.e);
        }

        g(z03 z03Var, g gVar) {
            this(z03Var, new WindowInsets(gVar.c));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class j extends i {
        private c11 n;
        private c11 o;
        private c11 p;

        j(z03 z03Var, WindowInsets windowInsets) {
            super(z03Var, windowInsets);
            this.n = null;
            this.o = null;
            this.p = null;
        }

        @Override // z03.l
        c11 h() {
            Insets mandatorySystemGestureInsets;
            if (this.o == null) {
                mandatorySystemGestureInsets = this.c.getMandatorySystemGestureInsets();
                this.o = c11.e(mandatorySystemGestureInsets);
            }
            return this.o;
        }

        @Override // z03.l
        c11 j() {
            Insets systemGestureInsets;
            if (this.n == null) {
                systemGestureInsets = this.c.getSystemGestureInsets();
                this.n = c11.e(systemGestureInsets);
            }
            return this.n;
        }

        @Override // z03.l
        c11 l() {
            Insets tappableElementInsets;
            if (this.p == null) {
                tappableElementInsets = this.c.getTappableElementInsets();
                this.p = c11.e(tappableElementInsets);
            }
            return this.p;
        }

        @Override // z03.g, z03.l
        z03 m(int i, int i2, int i3, int i4) {
            WindowInsets inset;
            inset = this.c.inset(i, i2, i3, i4);
            return z03.x(inset);
        }

        j(z03 z03Var, j jVar) {
            super(z03Var, jVar);
            this.n = null;
            this.o = null;
            this.p = null;
        }

        @Override // z03.h, z03.l
        public void t(c11 c11Var) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        private final f a;

        public b() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.a = new e();
            } else if (i >= 29) {
                this.a = new d();
            } else {
                this.a = new c();
            }
        }

        public z03 a() {
            return this.a.b();
        }

        public b b(int i, c11 c11Var) {
            this.a.c(i, c11Var);
            return this;
        }

        public b c(c11 c11Var) {
            this.a.e(c11Var);
            return this;
        }

        public b d(c11 c11Var) {
            this.a.g(c11Var);
            return this;
        }

        public b(z03 z03Var) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.a = new e(z03Var);
            } else if (i >= 29) {
                this.a = new d(z03Var);
            } else {
                this.a = new c(z03Var);
            }
        }
    }

    public z03(z03 z03Var) {
        if (z03Var != null) {
            l lVar = z03Var.a;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30 && (lVar instanceof k)) {
                this.a = new k(this, (k) lVar);
            } else if (i2 >= 29 && (lVar instanceof j)) {
                this.a = new j(this, (j) lVar);
            } else if (i2 >= 28 && (lVar instanceof i)) {
                this.a = new i(this, (i) lVar);
            } else if (lVar instanceof h) {
                this.a = new h(this, (h) lVar);
            } else if (lVar instanceof g) {
                this.a = new g(this, (g) lVar);
            } else {
                this.a = new l(this);
            }
            lVar.e(this);
            return;
        }
        this.a = new l(this);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class l {
        static final z03 b = new b().a().a().b().c();
        final z03 a;

        l(z03 z03Var) {
            this.a = z03Var;
        }

        z03 a() {
            return this.a;
        }

        z03 b() {
            return this.a;
        }

        z03 c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return o() == lVar.o() && n() == lVar.n() && tp1.a(k(), lVar.k()) && tp1.a(i(), lVar.i()) && tp1.a(f(), lVar.f());
        }

        ie0 f() {
            return null;
        }

        c11 g(int i) {
            return c11.e;
        }

        c11 h() {
            return k();
        }

        public int hashCode() {
            return tp1.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        c11 i() {
            return c11.e;
        }

        c11 j() {
            return k();
        }

        c11 k() {
            return c11.e;
        }

        c11 l() {
            return k();
        }

        z03 m(int i, int i2, int i3, int i4) {
            return b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        boolean p(int i) {
            return true;
        }

        void d(View view) {
        }

        void e(z03 z03Var) {
        }

        public void q(c11[] c11VarArr) {
        }

        void r(c11 c11Var) {
        }

        void s(z03 z03Var) {
        }

        public void t(c11 c11Var) {
        }
    }
}
