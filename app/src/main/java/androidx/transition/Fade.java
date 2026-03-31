package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import defpackage.k43;
import defpackage.k53;
import defpackage.ka2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class Fade extends Visibility {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class a extends AnimatorListenerAdapter implements Transition.g {
        private final View a;
        private boolean b = false;

        a(View view) {
            this.a = view;
        }

        @Override // androidx.transition.Transition.g
        public void b(Transition transition) {
            this.a.setTag(ka2.h, Float.valueOf(this.a.getVisibility() == 0 ? c0.b(this.a) : 0.0f));
        }

        @Override // androidx.transition.Transition.g
        public /* synthetic */ void c(Transition transition, boolean z) {
            k43.a(this, transition, z);
        }

        @Override // androidx.transition.Transition.g
        public void g(Transition transition) {
            this.a.setTag(ka2.h, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            c0.f(this.a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.a.hasOverlappingRendering() && this.a.getLayerType() == 0) {
                this.b = true;
                this.a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            if (this.b) {
                this.a.setLayerType(0, null);
            }
            if (z) {
                return;
            }
            c0.f(this.a, 1.0f);
            c0.a(this.a);
        }

        @Override // androidx.transition.Transition.g
        public void a(Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void d(Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void e(Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void f(Transition transition, boolean z) {
        }
    }

    public Fade(int i) {
        A0(i);
    }

    private Animator B0(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        c0.f(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) c0.b, f2);
        a aVar = new a(view);
        ofFloat.addListener(aVar);
        I().a(aVar);
        return ofFloat;
    }

    private static float C0(y yVar, float f) {
        Float f2;
        return (yVar == null || (f2 = (Float) yVar.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void p(y yVar) {
        super.p(yVar);
        Float f = (Float) yVar.b.getTag(ka2.h);
        if (f == null) {
            f = yVar.b.getVisibility() == 0 ? Float.valueOf(c0.b(yVar.b)) : Float.valueOf(0.0f);
        }
        yVar.a.put("android:fade:transitionAlpha", f);
    }

    @Override // androidx.transition.Visibility
    public Animator w0(ViewGroup viewGroup, View view, y yVar, y yVar2) {
        c0.c(view);
        return B0(view, C0(yVar, 0.0f), 1.0f);
    }

    @Override // androidx.transition.Visibility
    public Animator y0(ViewGroup viewGroup, View view, y yVar, y yVar2) {
        c0.c(view);
        Animator B0 = B0(view, C0(yVar, 1.0f), 0.0f);
        if (B0 == null) {
            c0.f(view, C0(yVar2, 1.0f));
        }
        return B0;
    }

    public Fade() {
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o.f);
        A0(k53.g(obtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, u0()));
        obtainStyledAttributes.recycle();
    }
}
