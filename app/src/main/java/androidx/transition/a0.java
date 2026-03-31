package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import androidx.transition.Transition;
import defpackage.k43;
import defpackage.ka2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class a0 {
    static Animator a(View view, y yVar, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator, Transition transition) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (((int[]) yVar.b.getTag(ka2.i)) != null) {
            f = (r2[0] - i) + translationX;
            f2 = (r2[1] - i2) + translationY;
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
        if (f == f3 && f2 == f4) {
            return null;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f, f3), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f2, f4));
        a aVar = new a(view, yVar.b, translationX, translationY);
        transition.a(aVar);
        ofPropertyValuesHolder.addListener(aVar);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class a extends AnimatorListenerAdapter implements Transition.g {
        private final View a;
        private final View b;
        private int[] c;
        private float d;
        private float e;
        private final float f;
        private final float g;
        private boolean h;

        a(View view, View view2, float f, float f2) {
            this.b = view;
            this.a = view2;
            this.f = f;
            this.g = f2;
            int i = ka2.i;
            int[] iArr = (int[]) view2.getTag(i);
            this.c = iArr;
            if (iArr != null) {
                view2.setTag(i, null);
            }
        }

        private void h() {
            if (this.c == null) {
                this.c = new int[2];
            }
            this.b.getLocationOnScreen(this.c);
            this.a.setTag(ka2.i, this.c);
        }

        @Override // androidx.transition.Transition.g
        public void b(Transition transition) {
            h();
            this.d = this.b.getTranslationX();
            this.e = this.b.getTranslationY();
            this.b.setTranslationX(this.f);
            this.b.setTranslationY(this.g);
        }

        @Override // androidx.transition.Transition.g
        public void c(Transition transition, boolean z) {
            if (this.h) {
                return;
            }
            this.a.setTag(ka2.i, null);
        }

        @Override // androidx.transition.Transition.g
        public void d(Transition transition) {
            c(transition, false);
        }

        @Override // androidx.transition.Transition.g
        public void e(Transition transition) {
            this.h = true;
            this.b.setTranslationX(this.f);
            this.b.setTranslationY(this.g);
        }

        @Override // androidx.transition.Transition.g
        public /* synthetic */ void f(Transition transition, boolean z) {
            k43.b(this, transition, z);
        }

        @Override // androidx.transition.Transition.g
        public void g(Transition transition) {
            this.b.setTranslationX(this.d);
            this.b.setTranslationY(this.e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.h = true;
            this.b.setTranslationX(this.f);
            this.b.setTranslationY(this.g);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            if (z) {
                return;
            }
            this.b.setTranslationX(this.f);
            this.b.setTranslationY(this.g);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // androidx.transition.Transition.g
        public void a(Transition transition) {
        }
    }
}
