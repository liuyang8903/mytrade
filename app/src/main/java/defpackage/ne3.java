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
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import defpackage.bf3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ne3 {
    private e a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class c extends e {
        private static final Interpolator f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
        private static final Interpolator g = new ko0();
        private static final Interpolator h = new DecelerateInterpolator(1.5f);
        private static final Interpolator i = new AccelerateInterpolator(1.5f);

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        private static class a implements View.OnApplyWindowInsetsListener {
            final b a;
            private bf3 b;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: ne3$c$a$a, reason: collision with other inner class name */
            class C0112a implements ValueAnimator.AnimatorUpdateListener {
                final /* synthetic */ ne3 a;
                final /* synthetic */ bf3 b;
                final /* synthetic */ bf3 c;
                final /* synthetic */ int d;
                final /* synthetic */ View e;

                C0112a(ne3 ne3Var, bf3 bf3Var, bf3 bf3Var2, int i, View view) {
                    this.a = ne3Var;
                    this.b = bf3Var;
                    this.c = bf3Var2;
                    this.d = i;
                    this.e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.a.f(valueAnimator.getAnimatedFraction());
                    c.l(this.e, c.p(this.b, this.c, this.a.c(), this.d), Collections.singletonList(this.a));
                }
            }

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            class b extends AnimatorListenerAdapter {
                final /* synthetic */ ne3 a;
                final /* synthetic */ View b;

                b(ne3 ne3Var, View view) {
                    this.a = ne3Var;
                    this.b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.a.f(1.0f);
                    c.j(this.b, this.a);
                }
            }

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: ne3$c$a$c, reason: collision with other inner class name */
            class RunnableC0113c implements Runnable {
                final /* synthetic */ View m;
                final /* synthetic */ ne3 n;
                final /* synthetic */ a o;
                final /* synthetic */ ValueAnimator p;

                RunnableC0113c(View view, ne3 ne3Var, a aVar, ValueAnimator valueAnimator) {
                    this.m = view;
                    this.n = ne3Var;
                    this.o = aVar;
                    this.p = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.m(this.m, this.n, this.o);
                    this.p.start();
                }
            }

            a(View view, b bVar) {
                this.a = bVar;
                bf3 E = ab3.E(view);
                this.b = E != null ? new bf3.a(E).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.b = bf3.A(windowInsets, view);
                    return c.n(view, windowInsets);
                }
                bf3 A = bf3.A(windowInsets, view);
                if (this.b == null) {
                    this.b = ab3.E(view);
                }
                if (this.b == null) {
                    this.b = A;
                    return c.n(view, windowInsets);
                }
                b o = c.o(view);
                if (o != null && Objects.equals(o.a, A)) {
                    return c.n(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                c.f(A, this.b, iArr, iArr2);
                int i = iArr[0];
                int i2 = iArr2[0];
                int i3 = i | i2;
                if (i3 == 0) {
                    this.b = A;
                    return c.n(view, windowInsets);
                }
                bf3 bf3Var = this.b;
                ne3 ne3Var = new ne3(i3, c.h(i, i2), (bf3.p.b() & i3) != 0 ? 160L : 250L);
                ne3Var.f(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(ne3Var.b());
                a g = c.g(A, bf3Var, i3);
                c.k(view, ne3Var, A, false);
                duration.addUpdateListener(new C0112a(ne3Var, A, bf3Var, i3, view));
                duration.addListener(new b(ne3Var, view));
                bz1.a(view, new RunnableC0113c(view, ne3Var, g, duration));
                this.b = A;
                return c.n(view, windowInsets);
            }
        }

        c(int i2, Interpolator interpolator, long j) {
            super(i2, interpolator, j);
        }

        static void f(bf3 bf3Var, bf3 bf3Var2, int[] iArr, int[] iArr2) {
            for (int i2 = 1; i2 <= 512; i2 <<= 1) {
                n51 f2 = bf3Var.f(i2);
                n51 f3 = bf3Var2.f(i2);
                int i3 = f2.a;
                int i4 = f3.a;
                boolean z = i3 > i4 || f2.b > f3.b || f2.c > f3.c || f2.d > f3.d;
                if (z != (i3 < i4 || f2.b < f3.b || f2.c < f3.c || f2.d < f3.d)) {
                    if (z) {
                        iArr[0] = iArr[0] | i2;
                    } else {
                        iArr2[0] = iArr2[0] | i2;
                    }
                }
            }
        }

        static a g(bf3 bf3Var, bf3 bf3Var2, int i2) {
            n51 f2 = bf3Var.f(i2);
            n51 f3 = bf3Var2.f(i2);
            return new a(n51.c(Math.min(f2.a, f3.a), Math.min(f2.b, f3.b), Math.min(f2.c, f3.c), Math.min(f2.d, f3.d)), n51.c(Math.max(f2.a, f3.a), Math.max(f2.b, f3.b), Math.max(f2.c, f3.c), Math.max(f2.d, f3.d)));
        }

        static Interpolator h(int i2, int i3) {
            if ((bf3.p.b() & i2) != 0) {
                return f;
            }
            if ((bf3.p.b() & i3) != 0) {
                return g;
            }
            if ((i2 & bf3.p.e()) != 0) {
                return h;
            }
            if ((bf3.p.e() & i3) != 0) {
                return i;
            }
            return null;
        }

        private static View.OnApplyWindowInsetsListener i(View view, b bVar) {
            return new a(view, bVar);
        }

        static void j(View view, ne3 ne3Var) {
            b o = o(view);
            if (o != null) {
                o.b(ne3Var);
                if (o.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    j(viewGroup.getChildAt(i2), ne3Var);
                }
            }
        }

        static void k(View view, ne3 ne3Var, bf3 bf3Var, boolean z) {
            b o = o(view);
            if (o != null) {
                o.a = bf3Var;
                if (!z) {
                    o.c(ne3Var);
                    z = o.a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    k(viewGroup.getChildAt(i2), ne3Var, bf3Var, z);
                }
            }
        }

        static void l(View view, bf3 bf3Var, List list) {
            b o = o(view);
            if (o != null) {
                bf3Var = o.d(bf3Var, list);
                if (o.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    l(viewGroup.getChildAt(i2), bf3Var, list);
                }
            }
        }

        static void m(View view, ne3 ne3Var, a aVar) {
            b o = o(view);
            if (o != null) {
                o.e(ne3Var, aVar);
                if (o.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    m(viewGroup.getChildAt(i2), ne3Var, aVar);
                }
            }
        }

        static WindowInsets n(View view, WindowInsets windowInsets) {
            return view.getTag(pa2.M) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b o(View view) {
            Object tag = view.getTag(pa2.U);
            if (tag instanceof a) {
                return ((a) tag).a;
            }
            return null;
        }

        static bf3 p(bf3 bf3Var, bf3 bf3Var2, float f2, int i2) {
            bf3.a aVar = new bf3.a(bf3Var);
            for (int i3 = 1; i3 <= 512; i3 <<= 1) {
                if ((i2 & i3) == 0) {
                    aVar.b(i3, bf3Var.f(i3));
                } else {
                    n51 f3 = bf3Var.f(i3);
                    n51 f4 = bf3Var2.f(i3);
                    float f5 = 1.0f - f2;
                    aVar.b(i3, bf3.p(f3, (int) (((f3.a - f4.a) * f5) + 0.5d), (int) (((f3.b - f4.b) * f5) + 0.5d), (int) (((f3.c - f4.c) * f5) + 0.5d), (int) (((f3.d - f4.d) * f5) + 0.5d)));
                }
            }
            return aVar.a();
        }

        static void q(View view, b bVar) {
            View.OnApplyWindowInsetsListener i2 = bVar != null ? i(view, bVar) : null;
            view.setTag(pa2.U, i2);
            if (view.getTag(pa2.L) == null && view.getTag(pa2.M) == null) {
                view.setOnApplyWindowInsetsListener(i2);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class e {
        private final int a;
        private float b;
        private final Interpolator c;
        private final long d;
        private float e = 1.0f;

        e(int i, Interpolator interpolator, long j) {
            this.a = i;
            this.c = interpolator;
            this.d = j;
        }

        public float a() {
            return this.e;
        }

        public long b() {
            return this.d;
        }

        public float c() {
            Interpolator interpolator = this.c;
            return interpolator != null ? interpolator.getInterpolation(this.b) : this.b;
        }

        public int d() {
            return this.a;
        }

        public void e(float f) {
            this.b = f;
        }
    }

    public ne3(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new d(i, interpolator, j);
        } else {
            this.a = new c(i, interpolator, j);
        }
    }

    static void e(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.i(view, bVar);
        } else {
            c.q(view, bVar);
        }
    }

    static ne3 g(WindowInsetsAnimation windowInsetsAnimation) {
        return new ne3(windowInsetsAnimation);
    }

    public float a() {
        return this.a.a();
    }

    public long b() {
        return this.a.b();
    }

    public float c() {
        return this.a.c();
    }

    public int d() {
        return this.a.d();
    }

    public void f(float f) {
        this.a.e(f);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class d extends e {
        private final WindowInsetsAnimation f;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        private static class a extends WindowInsetsAnimation$Callback {
            private final b a;
            private List b;
            private ArrayList c;
            private final HashMap d;

            a(b bVar) {
                super(bVar.a());
                this.d = new HashMap();
                this.a = bVar;
            }

            private ne3 a(WindowInsetsAnimation windowInsetsAnimation) {
                ne3 ne3Var = (ne3) this.d.get(windowInsetsAnimation);
                if (ne3Var != null) {
                    return ne3Var;
                }
                ne3 g = ne3.g(windowInsetsAnimation);
                this.d.put(windowInsetsAnimation, g);
                return g;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.a.b(a(windowInsetsAnimation));
                this.d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.a.c(a(windowInsetsAnimation));
            }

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
                    WindowInsetsAnimation a = ze3.a(list.get(size));
                    ne3 a2 = a(a);
                    fraction = a.getFraction();
                    a2.f(fraction);
                    this.c.add(a2);
                }
                return this.a.d(bf3.z(windowInsets), this.b).y();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.a.e(a(windowInsetsAnimation), a.d(bounds)).c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds f(a aVar) {
            we3.a();
            return ve3.a(aVar.a().f(), aVar.b().f());
        }

        public static n51 g(WindowInsetsAnimation.Bounds bounds) {
            Insets upperBound;
            upperBound = bounds.getUpperBound();
            return n51.e(upperBound);
        }

        public static n51 h(WindowInsetsAnimation.Bounds bounds) {
            Insets lowerBound;
            lowerBound = bounds.getLowerBound();
            return n51.e(lowerBound);
        }

        public static void i(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // ne3.e
        public float a() {
            float alpha;
            alpha = this.f.getAlpha();
            return alpha;
        }

        @Override // ne3.e
        public long b() {
            long durationMillis;
            durationMillis = this.f.getDurationMillis();
            return durationMillis;
        }

        @Override // ne3.e
        public float c() {
            float interpolatedFraction;
            interpolatedFraction = this.f.getInterpolatedFraction();
            return interpolatedFraction;
        }

        @Override // ne3.e
        public int d() {
            int typeMask;
            typeMask = this.f.getTypeMask();
            return typeMask;
        }

        @Override // ne3.e
        public void e(float f) {
            this.f.setFraction(f);
        }

        d(int i, Interpolator interpolator, long j) {
            this(ue3.a(i, interpolator, j));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        private final n51 a;
        private final n51 b;

        public a(n51 n51Var, n51 n51Var2) {
            this.a = n51Var;
            this.b = n51Var2;
        }

        public static a d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public n51 a() {
            return this.a;
        }

        public n51 b() {
            return this.b;
        }

        public WindowInsetsAnimation.Bounds c() {
            return d.f(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.a + " upper=" + this.b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.a = d.h(bounds);
            this.b = d.g(bounds);
        }
    }

    private ne3(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new d(windowInsetsAnimation);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class b {
        bf3 a;
        private final int b;

        public b(int i) {
            this.b = i;
        }

        public final int a() {
            return this.b;
        }

        public abstract bf3 d(bf3 bf3Var, List list);

        public abstract a e(ne3 ne3Var, a aVar);

        public void b(ne3 ne3Var) {
        }

        public void c(ne3 ne3Var) {
        }
    }
}
