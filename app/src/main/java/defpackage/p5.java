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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class p5 {
    private static final List a = new ArrayList();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends AnimatorListenerAdapter {
        final /* synthetic */ p11 a;

        a(p11 p11Var) {
            this.a = p11Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p11 p11Var = this.a;
            if (p11Var != null) {
                p11Var.a();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends AnimatorListenerAdapter {
        final /* synthetic */ p11 a;

        b(p11 p11Var) {
            this.a = p11Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p11 p11Var = this.a;
            if (p11Var != null) {
                p11Var.a();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d extends AnimatorListenerAdapter {
        final /* synthetic */ View a;
        final /* synthetic */ e21 b;
        final /* synthetic */ int c;
        final /* synthetic */ p11 d;
        final /* synthetic */ boolean e;

        d(View view, e21 e21Var, int i, p11 p11Var, boolean z) {
            this.a = view;
            this.b = e21Var;
            this.c = i;
            this.d = p11Var;
            this.e = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.setVisibility(8);
            e21 e21Var = this.b;
            if (e21Var != null) {
                e21Var.a(Integer.valueOf(this.c));
            }
            p11 p11Var = this.d;
            if (p11Var != null) {
                p11Var.a();
            }
            if (this.e) {
                this.a.getLayoutParams().height = -2;
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class e extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;
        final /* synthetic */ View b;
        final /* synthetic */ float c;
        final /* synthetic */ p11 d;

        e(boolean z, View view, float f, p11 p11Var) {
            this.a = z;
            this.b = view;
            this.c = f;
            this.d = p11Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                this.b.setY(this.c);
            }
            p11 p11Var = this.d;
            if (p11Var != null) {
                p11Var.a();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class f extends AnimatorListenerAdapter {
        final /* synthetic */ p11 a;

        f(p11 p11Var) {
            this.a = p11Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p11 p11Var = this.a;
            if (p11Var != null) {
                p11Var.a();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class g extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;
        final /* synthetic */ View b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ p11 f;

        g(boolean z, View view, int i, int i2, int i3, p11 p11Var) {
            this.a = z;
            this.b = view;
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = p11Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                p5.s(this.b, this.c, this.d, this.e, false, this.f);
                return;
            }
            p11 p11Var = this.f;
            if (p11Var != null) {
                p11Var.a();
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

    public static void E(View view, int i, int i2, p11 p11Var) {
        view.setTranslationY(-i);
        view.animate().translationYBy(i).setDuration(i2).setListener(new f(p11Var)).start();
    }

    public static void F(View view, int i, int i2, boolean z, p11 p11Var) {
        view.animate().translationY(i).setDuration(i2).setListener(new e(z, view, view.getY(), p11Var)).start();
    }

    public static /* synthetic */ void a(View view, ValueAnimator valueAnimator) {
        view.getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        view.requestLayout();
    }

    public static /* synthetic */ void b(View view, ValueAnimator valueAnimator) {
        view.getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        view.requestLayout();
    }

    public static /* synthetic */ void c(final View view, long j, e21 e21Var, int i, p11 p11Var, boolean z) {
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
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                p5.a(view, valueAnimator);
            }
        });
        ofInt.addListener(new c(e21Var, i, p11Var, z, view));
        ofInt.start();
    }

    public static void d(View view, float f2) {
        e(view, f2, 100);
    }

    public static void e(View view, float f2, int i) {
        f(view, f2, i, null);
    }

    public static void f(View view, float f2, int i, p11 p11Var) {
        view.animate().cancel();
        view.animate().alpha(f2).setDuration(i).setListener(new a(p11Var)).start();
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

    public static void q(View view, p11 p11Var) {
        if (view.getVisibility() == 8) {
            return;
        }
        t(view, -1L, null, 0, p11Var).start();
    }

    public static void r(View view, int i, int i2, int i3, boolean z) {
        s(view, i, i2, i3, z, null);
    }

    public static void s(View view, int i, int i2, int i3, boolean z, p11 p11Var) {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(view, "backgroundColor", i80.c(view.getContext(), i), i80.c(view.getContext(), i2));
        ofInt.setDuration(i3);
        ofInt.setEvaluator(new ArgbEvaluator());
        ofInt.addListener(new g(z, view, i2, i, i3, p11Var));
        ofInt.start();
    }

    private static Animator t(final View view, long j, e21 e21Var, int i, p11 p11Var) {
        boolean z = view.getLayoutParams().height == -2;
        int measuredHeight = view.getMeasuredHeight();
        ValueAnimator ofInt = ValueAnimator.ofInt(view.getMeasuredHeight(), 0);
        if (j == -1) {
            j = o(measuredHeight, view.getContext());
        }
        ofInt.setDuration(j);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                p5.b(view, valueAnimator);
            }
        });
        ofInt.addListener(new d(view, e21Var, i, p11Var, z));
        return ofInt;
    }

    private static void u(final View view, final long j, final e21 e21Var, final int i, final p11 p11Var) {
        final boolean z = view.getLayoutParams().height == -2;
        view.getLayoutParams().height = 0;
        view.setVisibility(0);
        view.post(new Runnable() { // from class: m5
            @Override // java.lang.Runnable
            public final void run() {
                p5.c(view, j, e21Var, i, p11Var, z);
            }
        });
    }

    public static void v(View view) {
        w(view, null);
    }

    public static void w(View view, p11 p11Var) {
        if (view.getVisibility() == 0) {
            return;
        }
        u(view, -1L, null, 0, p11Var);
    }

    public static void x(View view, float f2) {
        z(view, f2, 100, null);
    }

    public static void y(View view, float f2, int i) {
        z(view, f2, i, null);
    }

    public static void z(View view, float f2, int i, p11 p11Var) {
        view.animate().scaleX(f2).scaleY(f2).setDuration(i).setListener(new b(p11Var)).start();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends AnimatorListenerAdapter {
        final /* synthetic */ e21 a;
        final /* synthetic */ int b;
        final /* synthetic */ p11 c;
        final /* synthetic */ boolean d;
        final /* synthetic */ View e;

        c(e21 e21Var, int i, p11 p11Var, boolean z, View view) {
            this.a = e21Var;
            this.b = i;
            this.c = p11Var;
            this.d = z;
            this.e = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e21 e21Var = this.a;
            if (e21Var != null) {
                e21Var.a(Integer.valueOf(this.b));
            }
            p11 p11Var = this.c;
            if (p11Var != null) {
                p11Var.a();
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
