package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class bi1 implements ValueAnimator.AnimatorUpdateListener {
    private final a a;
    private final View[] b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface a {
        void a(ValueAnimator valueAnimator, View view);
    }

    public bi1(a aVar, View... viewArr) {
        this.a = aVar;
        this.b = viewArr;
    }

    public static bi1 e(View... viewArr) {
        return new bi1(new a() { // from class: ai1
            @Override // bi1.a
            public final void a(ValueAnimator valueAnimator, View view) {
                bi1.g(valueAnimator, view);
            }
        }, viewArr);
    }

    public static bi1 f(View... viewArr) {
        return new bi1(new a() { // from class: zh1
            @Override // bi1.a
            public final void a(ValueAnimator valueAnimator, View view) {
                bi1.h(valueAnimator, view);
            }
        }, viewArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(ValueAnimator valueAnimator, View view) {
        view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(ValueAnimator valueAnimator, View view) {
        Float f = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f.floatValue());
        view.setScaleY(f.floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(ValueAnimator valueAnimator, View view) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(ValueAnimator valueAnimator, View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static bi1 k(View... viewArr) {
        return new bi1(new a() { // from class: xh1
            @Override // bi1.a
            public final void a(ValueAnimator valueAnimator, View view) {
                bi1.i(valueAnimator, view);
            }
        }, viewArr);
    }

    public static bi1 l(View... viewArr) {
        return new bi1(new a() { // from class: yh1
            @Override // bi1.a
            public final void a(ValueAnimator valueAnimator, View view) {
                bi1.j(valueAnimator, view);
            }
        }, viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (View view : this.b) {
            this.a.a(valueAnimator, view);
        }
    }
}
