package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class zn1 implements ValueAnimator.AnimatorUpdateListener {
    private final a a;
    private final View[] b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface a {
        void a(ValueAnimator valueAnimator, View view);
    }

    public zn1(a aVar, View... viewArr) {
        this.a = aVar;
        this.b = viewArr;
    }

    public static zn1 e(View... viewArr) {
        return new zn1(new a() { // from class: yn1
            @Override // zn1.a
            public final void a(ValueAnimator valueAnimator, View view) {
                zn1.g(valueAnimator, view);
            }
        }, viewArr);
    }

    public static zn1 f(View... viewArr) {
        return new zn1(new a() { // from class: xn1
            @Override // zn1.a
            public final void a(ValueAnimator valueAnimator, View view) {
                zn1.h(valueAnimator, view);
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

    public static zn1 k(View... viewArr) {
        return new zn1(new a() { // from class: vn1
            @Override // zn1.a
            public final void a(ValueAnimator valueAnimator, View view) {
                zn1.i(valueAnimator, view);
            }
        }, viewArr);
    }

    public static zn1 l(View... viewArr) {
        return new zn1(new a() { // from class: wn1
            @Override // zn1.a
            public final void a(ValueAnimator valueAnimator, View view) {
                zn1.j(valueAnimator, view);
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
