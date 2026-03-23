package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import defpackage.z03;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class m03 {
    private e a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class c extends e {
        private static final Interpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
        private static final Interpolator f = new ql0();
        private static final Interpolator g = new DecelerateInterpolator();

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        private static class a implements View.OnApplyWindowInsetsListener {
            final b a;
            private z03 b;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: m03$c$a$a, reason: collision with other inner class name */
            class C0113a implements ValueAnimator.AnimatorUpdateListener {
                final /* synthetic */ m03 a;
                final /* synthetic */ z03 b;
                final /* synthetic */ z03 c;
                final /* synthetic */ int d;
                final /* synthetic */ View e;

                C0113a(m03 m03Var, z03 z03Var, z03 z03Var2, int i, View view) {
                    this.a = m03Var;
                    this.b = z03Var;
                    this.c = z03Var2;
                    this.d = i;
                    this.e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.a.e(valueAnimator.getAnimatedFraction());
                    c.k(this.e, c.o(this.b, this.c, this.a.b(), this.d), Collections.singletonList(this.a));
                }
            }

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            class b extends AnimatorListenerAdapter {
                final /* synthetic */ m03 a;
                final /* synthetic */ View b;

                b(m03 m03Var, View view) {
                    this.a = m03Var;
                    this.b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.a.e(1.0f);
                    c.i(this.b, this.a);
                }
            }

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: m03$c$a$c, reason: collision with other inner class name */
            class RunnableC0114c implements Runnable {
                final /* synthetic */ View m;
                final /* synthetic */ m03 n;
                final /* synthetic */ a o;
                final /* synthetic */ ValueAnimator p;

                RunnableC0114c(View view, m03 m03Var, a aVar, ValueAnimator valueAnimator) {
                    this.m = view;
                    this.n = m03Var;
                    this.o = aVar;
                    this.p = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.l(this.m, this.n, this.o);
                    this.p.start();
                }
            }

            a(View view, b bVar) {
                this.a = bVar;
                z03 J = ix2.J(view);
                this.b = J != null ? new z03.b(J).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.b = z03.y(windowInsets, view);
                    return c.m(view, windowInsets);
                }
                z03 y = z03.y(windowInsets, view);
                if (this.b == null) {
                    this.b = ix2.J(view);
                }
                if (this.b == null) {
                    this.b = y;
                    return c.m(view, windowInsets);
                }
                b n = c.n(view);
                if (n != null && Objects.equals(n.a, windowInsets)) {
                    return c.m(view, windowInsets);
                }
                int e = c.e(y, this.b);
                if (e == 0) {
                    return c.m(view, windowInsets);
                }
                z03 z03Var = this.b;
                m03 m03Var = new m03(e, c.g(e, y, z03Var), 160L);
                m03Var.e(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(m03Var.a());
                a f = c.f(y, z03Var, e);
                c.j(view, m03Var, windowInsets, false);
                duration.addUpdateListener(new C0113a(m03Var, y, z03Var, e, view));
                duration.addListener(new b(m03Var, view));
                ar1.a(view, new RunnableC0114c(view, m03Var, f, duration));
                this.b = y;
                return c.m(view, windowInsets);
            }
        }

        c(int i, Interpolator interpolator, long j) {
            super(i, interpolator, j);
        }

        static int e(z03 z03Var, z03 z03Var2) {
            int i = 0;
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if (!z03Var.f(i2).equals(z03Var2.f(i2))) {
                    i |= i2;
                }
            }
            return i;
        }

        static a f(z03 z03Var, z03 z03Var2, int i) {
            c11 f2 = z03Var.f(i);
            c11 f3 = z03Var2.f(i);
            return new a(c11.b(Math.min(f2.a, f3.a), Math.min(f2.b, f3.b), Math.min(f2.c, f3.c), Math.min(f2.d, f3.d)), c11.b(Math.max(f2.a, f3.a), Math.max(f2.b, f3.b), Math.max(f2.c, f3.c), Math.max(f2.d, f3.d)));
        }

        static Interpolator g(int i, z03 z03Var, z03 z03Var2) {
            return (i & 8) != 0 ? z03Var.f(z03.m.a()).d > z03Var2.f(z03.m.a()).d ? e : f : g;
        }

        private static View.OnApplyWindowInsetsListener h(View view, b bVar) {
            return new a(view, bVar);
        }

        static void i(View view, m03 m03Var) {
            b n = n(view);
            if (n != null) {
                n.b(m03Var);
                if (n.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    i(viewGroup.getChildAt(i), m03Var);
                }
            }
        }

        static void j(View view, m03 m03Var, WindowInsets windowInsets, boolean z) {
            b n = n(view);
            if (n != null) {
                n.a = windowInsets;
                if (!z) {
                    n.c(m03Var);
                    z = n.a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    j(viewGroup.getChildAt(i), m03Var, windowInsets, z);
                }
            }
        }

        static void k(View view, z03 z03Var, List list) {
            b n = n(view);
            if (n != null) {
                z03Var = n.d(z03Var, list);
                if (n.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    k(viewGroup.getChildAt(i), z03Var, list);
                }
            }
        }

        static void l(View view, m03 m03Var, a aVar) {
            b n = n(view);
            if (n != null) {
                n.e(m03Var, aVar);
                if (n.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    l(viewGroup.getChildAt(i), m03Var, aVar);
                }
            }
        }

        static WindowInsets m(View view, WindowInsets windowInsets) {
            return view.getTag(f12.L) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b n(View view) {
            Object tag = view.getTag(f12.S);
            if (tag instanceof a) {
                return ((a) tag).a;
            }
            return null;
        }

        static z03 o(z03 z03Var, z03 z03Var2, float f2, int i) {
            z03.b bVar = new z03.b(z03Var);
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) == 0) {
                    bVar.b(i2, z03Var.f(i2));
                } else {
                    c11 f3 = z03Var.f(i2);
                    c11 f4 = z03Var2.f(i2);
                    float f5 = 1.0f - f2;
                    bVar.b(i2, z03.o(f3, (int) (((f3.a - f4.a) * f5) + 0.5d), (int) (((f3.b - f4.b) * f5) + 0.5d), (int) (((f3.c - f4.c) * f5) + 0.5d), (int) (((f3.d - f4.d) * f5) + 0.5d)));
                }
            }
            return bVar.a();
        }

        static void p(View view, b bVar) {
            Object tag = view.getTag(f12.L);
            if (bVar == null) {
                view.setTag(f12.S, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener h = h(view, bVar);
            view.setTag(f12.S, h);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(h);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class e {
        private final int a;
        private float b;
        private final Interpolator c;
        private final long d;

        e(int i, Interpolator interpolator, long j) {
            this.a = i;
            this.c = interpolator;
            this.d = j;
        }

        public long a() {
            return this.d;
        }

        public float b() {
            Interpolator interpolator = this.c;
            return interpolator != null ? interpolator.getInterpolation(this.b) : this.b;
        }

        public int c() {
            return this.a;
        }

        public void d(float f) {
            this.b = f;
        }
    }

    public m03(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new d(i, interpolator, j);
        } else {
            this.a = new c(i, interpolator, j);
        }
    }

    static void d(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.h(view, bVar);
        } else {
            c.p(view, bVar);
        }
    }

    static m03 f(WindowInsetsAnimation windowInsetsAnimation) {
        return new m03(windowInsetsAnimation);
    }

    public long a() {
        return this.a.a();
    }

    public float b() {
        return this.a.b();
    }

    public int c() {
        return this.a.c();
    }

    public void e(float f) {
        this.a.d(f);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class d extends e {
        private final WindowInsetsAnimation e;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        private static class a extends WindowInsetsAnimation.Callback {
            private final b a;
            private List b;
            private ArrayList c;
            private final HashMap d;

            a(b bVar) {
                super(bVar.a());
                this.d = new HashMap();
                this.a = bVar;
            }

            private m03 a(WindowInsetsAnimation windowInsetsAnimation) {
                m03 m03Var = (m03) this.d.get(windowInsetsAnimation);
                if (m03Var != null) {
                    return m03Var;
                }
                m03 f = m03.f(windowInsetsAnimation);
                this.d.put(windowInsetsAnimation, f);
                return f;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.a.b(a(windowInsetsAnimation));
                this.d.remove(windowInsetsAnimation);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.a.c(a(windowInsetsAnimation));
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                float fraction;
                ArrayList arrayList = this.c;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.c = arrayList2;
                    this.b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation a = x03.a(list.get(size));
                    m03 a2 = a(a);
                    fraction = a.getFraction();
                    a2.e(fraction);
                    this.c.add(a2);
                }
                return this.a.d(z03.x(windowInsets), this.b).w();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.a.e(a(windowInsetsAnimation), a.d(bounds)).c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.e = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds e(a aVar) {
            u03.a();
            return t03.a(aVar.a().f(), aVar.b().f());
        }

        public static c11 f(WindowInsetsAnimation.Bounds bounds) {
            Insets upperBound;
            upperBound = bounds.getUpperBound();
            return c11.e(upperBound);
        }

        public static c11 g(WindowInsetsAnimation.Bounds bounds) {
            Insets lowerBound;
            lowerBound = bounds.getLowerBound();
            return c11.e(lowerBound);
        }

        public static void h(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // m03.e
        public long a() {
            long durationMillis;
            durationMillis = this.e.getDurationMillis();
            return durationMillis;
        }

        @Override // m03.e
        public float b() {
            float interpolatedFraction;
            interpolatedFraction = this.e.getInterpolatedFraction();
            return interpolatedFraction;
        }

        @Override // m03.e
        public int c() {
            int typeMask;
            typeMask = this.e.getTypeMask();
            return typeMask;
        }

        @Override // m03.e
        public void d(float f) {
            this.e.setFraction(f);
        }

        d(int i, Interpolator interpolator, long j) {
            this(s03.a(i, interpolator, j));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        private final c11 a;
        private final c11 b;

        public a(c11 c11Var, c11 c11Var2) {
            this.a = c11Var;
            this.b = c11Var2;
        }

        public static a d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public c11 a() {
            return this.a;
        }

        public c11 b() {
            return this.b;
        }

        public WindowInsetsAnimation.Bounds c() {
            return d.e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.a + " upper=" + this.b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.a = d.g(bounds);
            this.b = d.f(bounds);
        }
    }

    private m03(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new d(windowInsetsAnimation);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class b {
        WindowInsets a;
        private final int b;

        public b(int i) {
            this.b = i;
        }

        public final int a() {
            return this.b;
        }

        public abstract void b(m03 m03Var);

        public abstract z03 d(z03 z03Var, List list);

        public void c(m03 m03Var) {
        }

        public a e(m03 m03Var, a aVar) {
            return aVar;
        }
    }
}
