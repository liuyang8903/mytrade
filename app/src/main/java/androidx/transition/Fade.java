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
import defpackage.a12;
import defpackage.rs2;
import defpackage.tr2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class Fade extends Visibility {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class a extends AnimatorListenerAdapter implements Transition.f {
        private final View a;
        private boolean b = false;

        a(View view) {
            this.a = view;
        }

        @Override // androidx.transition.Transition.f
        public void b(Transition transition) {
            this.a.setTag(a12.h, Float.valueOf(this.a.getVisibility() == 0 ? c0.b(this.a) : 0.0f));
        }

        @Override // androidx.transition.Transition.f
        public /* synthetic */ void c(Transition transition, boolean z) {
            tr2.a(this, transition, z);
        }

        @Override // androidx.transition.Transition.f
        public void g(Transition transition) {
            this.a.setTag(a12.h, null);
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

        @Override // androidx.transition.Transition.f
        public void a(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void d(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void e(Transition transition) {
        }

        @Override // androidx.transition.Transition.f
        public void f(Transition transition, boolean z) {
        }
    }

    public Fade(int i) {
        v0(i);
    }

    private Animator w0(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        c0.f(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) c0.b, f2);
        a aVar = new a(view);
        ofFloat.addListener(aVar);
        D().b(aVar);
        return ofFloat;
    }

    private static float x0(y yVar, float f) {
        Float f2;
        return (yVar == null || (f2 = (Float) yVar.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void o(y yVar) {
        super.o(yVar);
        Float f = (Float) yVar.b.getTag(a12.h);
        if (f == null) {
            f = yVar.b.getVisibility() == 0 ? Float.valueOf(c0.b(yVar.b)) : Float.valueOf(0.0f);
        }
        yVar.a.put("android:fade:transitionAlpha", f);
    }

    @Override // androidx.transition.Visibility
    public Animator r0(ViewGroup viewGroup, View view, y yVar, y yVar2) {
        c0.c(view);
        return w0(view, x0(yVar, 0.0f), 1.0f);
    }

    @Override // androidx.transition.Visibility
    public Animator t0(ViewGroup viewGroup, View view, y yVar, y yVar2) {
        c0.c(view);
        Animator w0 = w0(view, x0(yVar, 1.0f), 0.0f);
        if (w0 == null) {
            c0.f(view, x0(yVar2, 1.0f));
        }
        return w0;
    }

    public Fade() {
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o.f);
        v0(rs2.g(obtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, p0()));
        obtainStyledAttributes.recycle();
    }
}
