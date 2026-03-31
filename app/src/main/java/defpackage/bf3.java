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
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class bf3 {
    public static final bf3 b;
    private final o a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class d extends c {
        d() {
        }

        @Override // bf3.g
        void c(int i, n51 n51Var) {
            this.c.setInsets(q.a(i), n51Var.f());
        }

        d(bf3 bf3Var) {
            super(bf3Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class e extends d {
        e() {
        }

        e(bf3 bf3Var) {
            super(bf3Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class f extends e {
        f() {
        }

        @Override // bf3.d, bf3.g
        void c(int i, n51 n51Var) {
            this.c.setInsets(r.a(i), n51Var.f());
        }

        f(bf3 bf3Var) {
            super(bf3Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class g {
        private final bf3 a;
        n51[] b;

        g() {
            this(new bf3((bf3) null));
        }

        protected final void a() {
            n51[] n51VarArr = this.b;
            if (n51VarArr != null) {
                n51 n51Var = n51VarArr[p.c(1)];
                n51 n51Var2 = this.b[p.c(2)];
                if (n51Var2 == null) {
                    n51Var2 = this.a.f(2);
                }
                if (n51Var == null) {
                    n51Var = this.a.f(1);
                }
                g(n51.a(n51Var, n51Var2));
                n51 n51Var3 = this.b[p.c(16)];
                if (n51Var3 != null) {
                    f(n51Var3);
                }
                n51 n51Var4 = this.b[p.c(32)];
                if (n51Var4 != null) {
                    d(n51Var4);
                }
                n51 n51Var5 = this.b[p.c(64)];
                if (n51Var5 != null) {
                    h(n51Var5);
                }
            }
        }

        abstract bf3 b();

        void c(int i, n51 n51Var) {
            if (this.b == null) {
                this.b = new n51[10];
            }
            for (int i2 = 1; i2 <= 512; i2 <<= 1) {
                if ((i & i2) != 0) {
                    this.b[p.c(i2)] = n51Var;
                }
            }
        }

        abstract void e(n51 n51Var);

        abstract void g(n51 n51Var);

        g(bf3 bf3Var) {
            this.a = bf3Var;
        }

        void d(n51 n51Var) {
        }

        void f(n51 n51Var) {
        }

        void h(n51 n51Var) {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class j extends i {
        j(bf3 bf3Var, WindowInsets windowInsets) {
            super(bf3Var, windowInsets);
        }

        @Override // bf3.o
        bf3 a() {
            WindowInsets consumeDisplayCutout;
            consumeDisplayCutout = this.c.consumeDisplayCutout();
            return bf3.z(consumeDisplayCutout);
        }

        @Override // bf3.h, bf3.o
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Objects.equals(this.c, jVar.c) && Objects.equals(this.g, jVar.g) && h.C(this.h, jVar.h);
        }

        @Override // bf3.o
        lg0 f() {
            DisplayCutout displayCutout;
            displayCutout = this.c.getDisplayCutout();
            return lg0.e(displayCutout);
        }

        @Override // bf3.o
        public int hashCode() {
            return this.c.hashCode();
        }

        j(bf3 bf3Var, j jVar) {
            super(bf3Var, jVar);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class l extends k {
        static final bf3 r;

        static {
            WindowInsets windowInsets;
            windowInsets = WindowInsets.CONSUMED;
            r = bf3.z(windowInsets);
        }

        l(bf3 bf3Var, WindowInsets windowInsets) {
            super(bf3Var, windowInsets);
        }

        @Override // bf3.h, bf3.o
        public n51 g(int i) {
            Insets insets;
            insets = this.c.getInsets(q.a(i));
            return n51.e(insets);
        }

        @Override // bf3.h, bf3.o
        public n51 h(int i) {
            Insets insetsIgnoringVisibility;
            insetsIgnoringVisibility = this.c.getInsetsIgnoringVisibility(q.a(i));
            return n51.e(insetsIgnoringVisibility);
        }

        @Override // bf3.h, bf3.o
        public boolean q(int i) {
            boolean isVisible;
            isVisible = this.c.isVisible(q.a(i));
            return isVisible;
        }

        l(bf3 bf3Var, l lVar) {
            super(bf3Var, lVar);
        }

        @Override // bf3.h, bf3.o
        final void d(View view) {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class m extends l {
        m(bf3 bf3Var, WindowInsets windowInsets) {
            super(bf3Var, windowInsets);
        }

        m(bf3 bf3Var, m mVar) {
            super(bf3Var, mVar);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class n extends m {
        static final bf3 s;

        static {
            WindowInsets windowInsets;
            windowInsets = WindowInsets.CONSUMED;
            s = bf3.z(windowInsets);
        }

        n(bf3 bf3Var, WindowInsets windowInsets) {
            super(bf3Var, windowInsets);
        }

        @Override // bf3.l, bf3.h, bf3.o
        public n51 g(int i) {
            Insets insets;
            insets = this.c.getInsets(r.a(i));
            return n51.e(insets);
        }

        @Override // bf3.l, bf3.h, bf3.o
        public n51 h(int i) {
            Insets insetsIgnoringVisibility;
            insetsIgnoringVisibility = this.c.getInsetsIgnoringVisibility(r.a(i));
            return n51.e(insetsIgnoringVisibility);
        }

        @Override // bf3.l, bf3.h, bf3.o
        public boolean q(int i) {
            boolean isVisible;
            isVisible = this.c.isVisible(r.a(i));
            return isVisible;
        }

        n(bf3 bf3Var, n nVar) {
            super(bf3Var, nVar);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class p {
        public static int a() {
            return ChatMessage.IS_IMAGE;
        }

        public static int b() {
            return 8;
        }

        static int c(int i) {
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
            if (i == 512) {
                return 9;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i);
        }

        public static int d() {
            return 32;
        }

        public static int e() {
            return 519;
        }

        public static int f() {
            return 64;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class q {
        static int a(int i) {
            int statusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 512; i3 <<= 1) {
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class r {
        static int a(int i) {
            int statusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 512; i3 <<= 1) {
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
                    } else if (i3 == 512) {
                        statusBars = WindowInsets.Type.systemOverlays();
                    }
                    i2 |= statusBars;
                }
            }
            return i2;
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            b = n.s;
        } else if (i2 >= 30) {
            b = l.r;
        } else {
            b = o.b;
        }
    }

    private bf3(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            this.a = new n(this, windowInsets);
            return;
        }
        if (i2 >= 31) {
            this.a = new m(this, windowInsets);
            return;
        }
        if (i2 >= 30) {
            this.a = new l(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.a = new k(this, windowInsets);
        } else if (i2 >= 28) {
            this.a = new j(this, windowInsets);
        } else {
            this.a = new i(this, windowInsets);
        }
    }

    public static bf3 A(WindowInsets windowInsets, View view) {
        bf3 bf3Var = new bf3((WindowInsets) b52.g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            bf3Var.v(ab3.E(view));
            bf3Var.d(view.getRootView());
            bf3Var.x(view.getWindowSystemUiVisibility());
        }
        return bf3Var;
    }

    static n51 p(n51 n51Var, int i2, int i3, int i4, int i5) {
        int max = Math.max(0, n51Var.a - i2);
        int max2 = Math.max(0, n51Var.b - i3);
        int max3 = Math.max(0, n51Var.c - i4);
        int max4 = Math.max(0, n51Var.d - i5);
        return (max == i2 && max2 == i3 && max3 == i4 && max4 == i5) ? n51Var : n51.c(max, max2, max3, max4);
    }

    public static bf3 z(WindowInsets windowInsets) {
        return A(windowInsets, null);
    }

    public bf3 a() {
        return this.a.a();
    }

    public bf3 b() {
        return this.a.b();
    }

    public bf3 c() {
        return this.a.c();
    }

    void d(View view) {
        this.a.d(view);
    }

    public lg0 e() {
        return this.a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bf3) {
            return sx1.a(this.a, ((bf3) obj).a);
        }
        return false;
    }

    public n51 f(int i2) {
        return this.a.g(i2);
    }

    public n51 g(int i2) {
        return this.a.h(i2);
    }

    public n51 h() {
        return this.a.j();
    }

    public int hashCode() {
        o oVar = this.a;
        if (oVar == null) {
            return 0;
        }
        return oVar.hashCode();
    }

    public n51 i() {
        return this.a.k();
    }

    public int j() {
        return this.a.l().d;
    }

    public int k() {
        return this.a.l().a;
    }

    public int l() {
        return this.a.l().c;
    }

    public int m() {
        return this.a.l().b;
    }

    public boolean n() {
        return !this.a.l().equals(n51.e);
    }

    public bf3 o(int i2, int i3, int i4, int i5) {
        return this.a.n(i2, i3, i4, i5);
    }

    public boolean q() {
        return this.a.o();
    }

    public boolean r(int i2) {
        return this.a.q(i2);
    }

    public bf3 s(int i2, int i3, int i4, int i5) {
        return new a(this).d(n51.c(i2, i3, i4, i5)).a();
    }

    void t(n51[] n51VarArr) {
        this.a.r(n51VarArr);
    }

    void u(n51 n51Var) {
        this.a.s(n51Var);
    }

    void v(bf3 bf3Var) {
        this.a.t(bf3Var);
    }

    void w(n51 n51Var) {
        this.a.u(n51Var);
    }

    void x(int i2) {
        this.a.v(i2);
    }

    public WindowInsets y() {
        o oVar = this.a;
        if (oVar instanceof h) {
            return ((h) oVar).c;
        }
        return null;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class b extends g {
        private static Field e = null;
        private static boolean f = false;
        private static Constructor g = null;
        private static boolean h = false;
        private WindowInsets c;
        private n51 d;

        b() {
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

        @Override // bf3.g
        bf3 b() {
            a();
            bf3 z = bf3.z(this.c);
            z.t(this.b);
            z.w(this.d);
            return z;
        }

        @Override // bf3.g
        void e(n51 n51Var) {
            this.d = n51Var;
        }

        @Override // bf3.g
        void g(n51 n51Var) {
            WindowInsets windowInsets = this.c;
            if (windowInsets != null) {
                this.c = windowInsets.replaceSystemWindowInsets(n51Var.a, n51Var.b, n51Var.c, n51Var.d);
            }
        }

        b(bf3 bf3Var) {
            super(bf3Var);
            this.c = bf3Var.y();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class c extends g {
        final WindowInsets.Builder c;

        c() {
            this.c = jf3.a();
        }

        @Override // bf3.g
        bf3 b() {
            WindowInsets build;
            a();
            build = this.c.build();
            bf3 z = bf3.z(build);
            z.t(this.b);
            return z;
        }

        @Override // bf3.g
        void d(n51 n51Var) {
            this.c.setMandatorySystemGestureInsets(n51Var.f());
        }

        @Override // bf3.g
        void e(n51 n51Var) {
            this.c.setStableInsets(n51Var.f());
        }

        @Override // bf3.g
        void f(n51 n51Var) {
            this.c.setSystemGestureInsets(n51Var.f());
        }

        @Override // bf3.g
        void g(n51 n51Var) {
            this.c.setSystemWindowInsets(n51Var.f());
        }

        @Override // bf3.g
        void h(n51 n51Var) {
            this.c.setTappableElementInsets(n51Var.f());
        }

        c(bf3 bf3Var) {
            super(bf3Var);
            WindowInsets.Builder a;
            WindowInsets y = bf3Var.y();
            if (y != null) {
                a = if3.a(y);
            } else {
                a = jf3.a();
            }
            this.c = a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class i extends h {
        private n51 n;

        i(bf3 bf3Var, WindowInsets windowInsets) {
            super(bf3Var, windowInsets);
            this.n = null;
        }

        @Override // bf3.o
        bf3 b() {
            return bf3.z(this.c.consumeStableInsets());
        }

        @Override // bf3.o
        bf3 c() {
            return bf3.z(this.c.consumeSystemWindowInsets());
        }

        @Override // bf3.o
        final n51 j() {
            if (this.n == null) {
                this.n = n51.c(this.c.getStableInsetLeft(), this.c.getStableInsetTop(), this.c.getStableInsetRight(), this.c.getStableInsetBottom());
            }
            return this.n;
        }

        @Override // bf3.o
        boolean o() {
            return this.c.isConsumed();
        }

        @Override // bf3.o
        public void u(n51 n51Var) {
            this.n = n51Var;
        }

        i(bf3 bf3Var, i iVar) {
            super(bf3Var, iVar);
            this.n = null;
            this.n = iVar.n;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class h extends o {
        private static boolean i = false;
        private static Method j;
        private static Class k;
        private static Field l;
        private static Field m;
        final WindowInsets c;
        private n51[] d;
        private n51 e;
        private bf3 f;
        n51 g;
        int h;

        h(bf3 bf3Var, WindowInsets windowInsets) {
            super(bf3Var);
            this.e = null;
            this.c = windowInsets;
        }

        @SuppressLint({"PrivateApi"})
        private static void B() {
            try {
                j = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                k = cls;
                l = cls.getDeclaredField("mVisibleInsets");
                m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                l.setAccessible(true);
                m.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
            i = true;
        }

        static boolean C(int i2, int i3) {
            return (i2 & 6) == (i3 & 6);
        }

        @SuppressLint({"WrongConstant"})
        private n51 w(int i2, boolean z) {
            n51 n51Var = n51.e;
            for (int i3 = 1; i3 <= 512; i3 <<= 1) {
                if ((i2 & i3) != 0) {
                    n51Var = n51.a(n51Var, x(i3, z));
                }
            }
            return n51Var;
        }

        private n51 y() {
            bf3 bf3Var = this.f;
            return bf3Var != null ? bf3Var.h() : n51.e;
        }

        private n51 z(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!i) {
                B();
            }
            Method method = j;
            if (method != null && k != null && l != null) {
                try {
                    Object invoke = method.invoke(view, null);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) l.get(m.get(invoke));
                    if (rect != null) {
                        return n51.d(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }

        protected boolean A(int i2) {
            if (i2 != 1 && i2 != 2) {
                if (i2 == 4) {
                    return false;
                }
                if (i2 != 8 && i2 != 128) {
                    return true;
                }
            }
            return !x(i2, false).equals(n51.e);
        }

        @Override // bf3.o
        void d(View view) {
            n51 z = z(view);
            if (z == null) {
                z = n51.e;
            }
            s(z);
        }

        @Override // bf3.o
        void e(bf3 bf3Var) {
            bf3Var.v(this.f);
            bf3Var.u(this.g);
            bf3Var.x(this.h);
        }

        @Override // bf3.o
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.g, hVar.g) && C(this.h, hVar.h);
        }

        @Override // bf3.o
        public n51 g(int i2) {
            return w(i2, false);
        }

        @Override // bf3.o
        public n51 h(int i2) {
            return w(i2, true);
        }

        @Override // bf3.o
        final n51 l() {
            if (this.e == null) {
                this.e = n51.c(this.c.getSystemWindowInsetLeft(), this.c.getSystemWindowInsetTop(), this.c.getSystemWindowInsetRight(), this.c.getSystemWindowInsetBottom());
            }
            return this.e;
        }

        @Override // bf3.o
        bf3 n(int i2, int i3, int i4, int i5) {
            a aVar = new a(bf3.z(this.c));
            aVar.d(bf3.p(l(), i2, i3, i4, i5));
            aVar.c(bf3.p(j(), i2, i3, i4, i5));
            return aVar.a();
        }

        @Override // bf3.o
        boolean p() {
            return this.c.isRound();
        }

        @Override // bf3.o
        @SuppressLint({"WrongConstant"})
        boolean q(int i2) {
            for (int i3 = 1; i3 <= 512; i3 <<= 1) {
                if ((i2 & i3) != 0 && !A(i3)) {
                    return false;
                }
            }
            return true;
        }

        @Override // bf3.o
        public void r(n51[] n51VarArr) {
            this.d = n51VarArr;
        }

        @Override // bf3.o
        void s(n51 n51Var) {
            this.g = n51Var;
        }

        @Override // bf3.o
        void t(bf3 bf3Var) {
            this.f = bf3Var;
        }

        @Override // bf3.o
        void v(int i2) {
            this.h = i2;
        }

        protected n51 x(int i2, boolean z) {
            n51 h;
            int i3;
            if (i2 == 1) {
                return z ? n51.c(0, Math.max(y().b, l().b), 0, 0) : (this.h & 4) != 0 ? n51.e : n51.c(0, l().b, 0, 0);
            }
            if (i2 == 2) {
                if (z) {
                    n51 y = y();
                    n51 j2 = j();
                    return n51.c(Math.max(y.a, j2.a), 0, Math.max(y.c, j2.c), Math.max(y.d, j2.d));
                }
                if ((this.h & 2) != 0) {
                    return n51.e;
                }
                n51 l2 = l();
                bf3 bf3Var = this.f;
                h = bf3Var != null ? bf3Var.h() : null;
                int i4 = l2.d;
                if (h != null) {
                    i4 = Math.min(i4, h.d);
                }
                return n51.c(l2.a, 0, l2.c, i4);
            }
            if (i2 != 8) {
                if (i2 == 16) {
                    return k();
                }
                if (i2 == 32) {
                    return i();
                }
                if (i2 == 64) {
                    return m();
                }
                if (i2 != 128) {
                    return n51.e;
                }
                bf3 bf3Var2 = this.f;
                lg0 e = bf3Var2 != null ? bf3Var2.e() : f();
                return e != null ? n51.c(e.b(), e.d(), e.c(), e.a()) : n51.e;
            }
            n51[] n51VarArr = this.d;
            h = n51VarArr != null ? n51VarArr[p.c(8)] : null;
            if (h != null) {
                return h;
            }
            n51 l3 = l();
            n51 y2 = y();
            int i5 = l3.d;
            if (i5 > y2.d) {
                return n51.c(0, 0, 0, i5);
            }
            n51 n51Var = this.g;
            return (n51Var == null || n51Var.equals(n51.e) || (i3 = this.g.d) <= y2.d) ? n51.e : n51.c(0, 0, 0, i3);
        }

        h(bf3 bf3Var, h hVar) {
            this(bf3Var, new WindowInsets(hVar.c));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class k extends j {
        private n51 o;
        private n51 p;
        private n51 q;

        k(bf3 bf3Var, WindowInsets windowInsets) {
            super(bf3Var, windowInsets);
            this.o = null;
            this.p = null;
            this.q = null;
        }

        @Override // bf3.o
        n51 i() {
            Insets mandatorySystemGestureInsets;
            if (this.p == null) {
                mandatorySystemGestureInsets = this.c.getMandatorySystemGestureInsets();
                this.p = n51.e(mandatorySystemGestureInsets);
            }
            return this.p;
        }

        @Override // bf3.o
        n51 k() {
            Insets systemGestureInsets;
            if (this.o == null) {
                systemGestureInsets = this.c.getSystemGestureInsets();
                this.o = n51.e(systemGestureInsets);
            }
            return this.o;
        }

        @Override // bf3.o
        n51 m() {
            Insets tappableElementInsets;
            if (this.q == null) {
                tappableElementInsets = this.c.getTappableElementInsets();
                this.q = n51.e(tappableElementInsets);
            }
            return this.q;
        }

        @Override // bf3.h, bf3.o
        bf3 n(int i, int i2, int i3, int i4) {
            WindowInsets inset;
            inset = this.c.inset(i, i2, i3, i4);
            return bf3.z(inset);
        }

        k(bf3 bf3Var, k kVar) {
            super(bf3Var, kVar);
            this.o = null;
            this.p = null;
            this.q = null;
        }

        @Override // bf3.i, bf3.o
        public void u(n51 n51Var) {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        private final g a;

        public a() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                this.a = new f();
                return;
            }
            if (i >= 31) {
                this.a = new e();
                return;
            }
            if (i >= 30) {
                this.a = new d();
            } else if (i >= 29) {
                this.a = new c();
            } else {
                this.a = new b();
            }
        }

        public bf3 a() {
            return this.a.b();
        }

        public a b(int i, n51 n51Var) {
            this.a.c(i, n51Var);
            return this;
        }

        public a c(n51 n51Var) {
            this.a.e(n51Var);
            return this;
        }

        public a d(n51 n51Var) {
            this.a.g(n51Var);
            return this;
        }

        public a(bf3 bf3Var) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                this.a = new f(bf3Var);
                return;
            }
            if (i >= 31) {
                this.a = new e(bf3Var);
                return;
            }
            if (i >= 30) {
                this.a = new d(bf3Var);
            } else if (i >= 29) {
                this.a = new c(bf3Var);
            } else {
                this.a = new b(bf3Var);
            }
        }
    }

    public bf3(bf3 bf3Var) {
        if (bf3Var != null) {
            o oVar = bf3Var.a;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34 && (oVar instanceof n)) {
                this.a = new n(this, (n) oVar);
            } else if (i2 >= 31 && (oVar instanceof m)) {
                this.a = new m(this, (m) oVar);
            } else if (i2 >= 30 && (oVar instanceof l)) {
                this.a = new l(this, (l) oVar);
            } else if (i2 >= 29 && (oVar instanceof k)) {
                this.a = new k(this, (k) oVar);
            } else if (i2 >= 28 && (oVar instanceof j)) {
                this.a = new j(this, (j) oVar);
            } else if (oVar instanceof i) {
                this.a = new i(this, (i) oVar);
            } else if (oVar instanceof h) {
                this.a = new h(this, (h) oVar);
            } else {
                this.a = new o(this);
            }
            oVar.e(this);
            return;
        }
        this.a = new o(this);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class o {
        static final bf3 b = new a().a().a().b().c();
        final bf3 a;

        o(bf3 bf3Var) {
            this.a = bf3Var;
        }

        bf3 a() {
            return this.a;
        }

        bf3 b() {
            return this.a;
        }

        bf3 c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return p() == oVar.p() && o() == oVar.o() && sx1.a(l(), oVar.l()) && sx1.a(j(), oVar.j()) && sx1.a(f(), oVar.f());
        }

        lg0 f() {
            return null;
        }

        n51 g(int i) {
            return n51.e;
        }

        n51 h(int i) {
            if ((i & 8) == 0) {
                return n51.e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return sx1.b(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
        }

        n51 i() {
            return l();
        }

        n51 j() {
            return n51.e;
        }

        n51 k() {
            return l();
        }

        n51 l() {
            return n51.e;
        }

        n51 m() {
            return l();
        }

        bf3 n(int i, int i2, int i3, int i4) {
            return b;
        }

        boolean o() {
            return false;
        }

        boolean p() {
            return false;
        }

        boolean q(int i) {
            return true;
        }

        void d(View view) {
        }

        void e(bf3 bf3Var) {
        }

        public void r(n51[] n51VarArr) {
        }

        void s(n51 n51Var) {
        }

        void t(bf3 bf3Var) {
        }

        public void u(n51 n51Var) {
        }

        void v(int i) {
        }
    }
}
