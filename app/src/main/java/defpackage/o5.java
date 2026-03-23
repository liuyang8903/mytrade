package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.transition.AutoTransition;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class o5 {
    private static final List a = new ArrayList();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends AnimatorListenerAdapter {
        final /* synthetic */ dx0 a;

        a(dx0 dx0Var) {
            this.a = dx0Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            dx0 dx0Var = this.a;
            if (dx0Var != null) {
                dx0Var.a();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends AnimatorListenerAdapter {
        final /* synthetic */ dx0 a;

        b(dx0 dx0Var) {
            this.a = dx0Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            dx0 dx0Var = this.a;
            if (dx0Var != null) {
                dx0Var.a();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d extends AnimatorListenerAdapter {
        final /* synthetic */ View a;
        final /* synthetic */ sx0 b;
        final /* synthetic */ int c;
        final /* synthetic */ dx0 d;
        final /* synthetic */ boolean e;

        d(View view, sx0 sx0Var, int i, dx0 dx0Var, boolean z) {
            this.a = view;
            this.b = sx0Var;
            this.c = i;
            this.d = dx0Var;
            this.e = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.setVisibility(8);
            sx0 sx0Var = this.b;
            if (sx0Var != null) {
                sx0Var.a(Integer.valueOf(this.c));
            }
            dx0 dx0Var = this.d;
            if (dx0Var != null) {
                dx0Var.a();
            }
            if (this.e) {
                this.a.getLayoutParams().height = -2;
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;
        final /* synthetic */ View b;
        final /* synthetic */ float c;
        final /* synthetic */ dx0 d;

        e(boolean z, View view, float f, dx0 dx0Var) {
            this.a = z;
            this.b = view;
            this.c = f;
            this.d = dx0Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                this.b.setY(this.c);
            }
            dx0 dx0Var = this.d;
            if (dx0Var != null) {
                dx0Var.a();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class f extends AnimatorListenerAdapter {
        final /* synthetic */ dx0 a;

        f(dx0 dx0Var) {
            this.a = dx0Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            dx0 dx0Var = this.a;
            if (dx0Var != null) {
                dx0Var.a();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class g extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;
        final /* synthetic */ View b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ dx0 f;

        g(boolean z, View view, int i, int i2, int i3, dx0 dx0Var) {
            this.a = z;
            this.b = view;
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = dx0Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                o5.s(this.b, this.c, this.d, this.e, false, this.f);
                return;
            }
            dx0 dx0Var = this.f;
            if (dx0Var != null) {
                dx0Var.a();
            }
        }
    }

    public static void A(View view) {
        x(view, 1.0f);
    }

    public static void B(View view, int i) {
        y(view, 1.0f, i);
    }

    public static void C(View view) {
        x(view, 0.0f);
    }

    public static void D(View view, int i, int i2) {
        E(view, i, i2, null);
    }

    public static void E(View view, int i, int i2, dx0 dx0Var) {
        view.setTranslationY(-i);
        view.animate().translationYBy(i).setDuration(i2).setListener(new f(dx0Var)).start();
    }

    public static void F(View view, int i, int i2, boolean z, dx0 dx0Var) {
        view.animate().translationY(i).setDuration(i2).setListener(new e(z, view, view.getY(), dx0Var)).start();
    }

    public static /* synthetic */ void a(View view, ValueAnimator valueAnimator) {
        view.getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        view.requestLayout();
    }

    public static /* synthetic */ void b(View view, ValueAnimator valueAnimator) {
        view.getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        view.requestLayout();
    }

    public static /* synthetic */ void c(final View view, long j, sx0 sx0Var, int i, dx0 dx0Var, boolean z) {
        int i2 = 0;
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), Integer.MIN_VALUE), 0);
        int measuredHeight = view.getMeasuredHeight();
        if (view.getVisibility() == 0 && view.getHeight() > 0) {
            i2 = measuredHeight;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(i2, measuredHeight);
        if (j == -1) {
            j = o(measuredHeight, view.getContext());
        }
        ofInt.setDuration(j);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                o5.a(view, valueAnimator);
            }
        });
        ofInt.addListener(new c(sx0Var, i, dx0Var, z, view));
        ofInt.start();
    }

    public static void d(View view, float f2) {
        e(view, f2, 100);
    }

    public static void e(View view, float f2, int i) {
        f(view, f2, i, null);
    }

    public static void f(View view, float f2, int i, dx0 dx0Var) {
        view.animate().cancel();
        view.animate().alpha(f2).setDuration(i).setListener(new a(dx0Var)).start();
    }

    public static void g(View view) {
        d(view, 0.0f);
    }

    public static void h(View view, int i) {
        f(view, 0.0f, i, null);
    }

    public static void i(View view) {
        view.setAlpha(0.0f);
        d(view, 1.0f);
    }

    public static void j(View view, int i) {
        view.setAlpha(0.0f);
        e(view, 1.0f, i);
    }

    public static void k(View view, Integer num) {
        AutoTransition autoTransition = new AutoTransition();
        if (num != null) {
            autoTransition.setDuration(num.intValue());
        }
        n(view, autoTransition);
    }

    public static void l(View view) {
        m(view, null);
    }

    public static void m(View view, Integer num) {
        ChangeBounds changeBounds = new ChangeBounds();
        if (num != null) {
            changeBounds.setDuration(num.intValue());
        }
        n(view, changeBounds);
    }

    public static void n(View view, Transition transition) {
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            TransitionManager.beginDelayedTransition((ViewGroup) parent, transition);
        }
    }

    private static int o(int i, Context context) {
        return ((int) (i / context.getResources().getDisplayMetrics().density)) * 2;
    }

    public static void p(View view) {
        q(view, null);
    }

    public static void q(View view, dx0 dx0Var) {
        if (view.getVisibility() == 8) {
            return;
        }
        t(view, -1L, null, 0, dx0Var).start();
    }

    public static void r(View view, int i, int i2, int i3, boolean z) {
        s(view, i, i2, i3, z, null);
    }

    public static void s(View view, int i, int i2, int i3, boolean z, dx0 dx0Var) {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(view, "backgroundColor", c70.c(view.getContext(), i), c70.c(view.getContext(), i2));
        ofInt.setDuration(i3);
        ofInt.setEvaluator(new ArgbEvaluator());
        ofInt.addListener(new g(z, view, i2, i, i3, dx0Var));
        ofInt.start();
    }

    private static Animator t(final View view, long j, sx0 sx0Var, int i, dx0 dx0Var) {
        boolean z = view.getLayoutParams().height == -2;
        int measuredHeight = view.getMeasuredHeight();
        ValueAnimator ofInt = ValueAnimator.ofInt(view.getMeasuredHeight(), 0);
        if (j == -1) {
            j = o(measuredHeight, view.getContext());
        }
        ofInt.setDuration(j);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: m5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                o5.b(view, valueAnimator);
            }
        });
        ofInt.addListener(new d(view, sx0Var, i, dx0Var, z));
        return ofInt;
    }

    private static void u(final View view, final long j, final sx0 sx0Var, final int i, final dx0 dx0Var) {
        final boolean z = view.getLayoutParams().height == -2;
        view.getLayoutParams().height = 0;
        view.setVisibility(0);
        view.post(new Runnable() { // from class: l5
            @Override // java.lang.Runnable
            public final void run() {
                o5.c(view, j, sx0Var, i, dx0Var, z);
            }
        });
    }

    public static void v(View view) {
        w(view, null);
    }

    public static void w(View view, dx0 dx0Var) {
        if (view.getVisibility() == 0) {
            return;
        }
        u(view, -1L, null, 0, dx0Var);
    }

    public static void x(View view, float f2) {
        z(view, f2, 100, null);
    }

    public static void y(View view, float f2, int i) {
        z(view, f2, i, null);
    }

    public static void z(View view, float f2, int i, dx0 dx0Var) {
        view.animate().scaleX(f2).scaleY(f2).setDuration(i).setListener(new b(dx0Var)).start();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends AnimatorListenerAdapter {
        final /* synthetic */ sx0 a;
        final /* synthetic */ int b;
        final /* synthetic */ dx0 c;
        final /* synthetic */ boolean d;
        final /* synthetic */ View e;

        c(sx0 sx0Var, int i, dx0 dx0Var, boolean z, View view) {
            this.a = sx0Var;
            this.b = i;
            this.c = dx0Var;
            this.d = z;
            this.e = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            sx0 sx0Var = this.a;
            if (sx0Var != null) {
                sx0Var.a(Integer.valueOf(this.b));
            }
            dx0 dx0Var = this.c;
            if (dx0Var != null) {
                dx0Var.a();
            }
            if (this.d) {
                this.e.getLayoutParams().height = -2;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
