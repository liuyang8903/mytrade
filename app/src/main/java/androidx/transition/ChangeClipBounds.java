package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import defpackage.a12;
import defpackage.tr2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChangeClipBounds extends Transition {
    private static final String[] Z = {"android:clipBounds:clip"};
    static final Rect a0 = new Rect();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class a extends AnimatorListenerAdapter implements Transition.f {
        private final Rect a;
        private final Rect b;
        private final View c;

        a(View view, Rect rect, Rect rect2) {
            this.c = view;
            this.a = rect;
            this.b = rect2;
        }

        @Override // androidx.transition.Transition.f
        public void b(Transition transition) {
            Rect clipBounds = this.c.getClipBounds();
            if (clipBounds == null) {
                clipBounds = ChangeClipBounds.a0;
            }
            this.c.setTag(a12.e, clipBounds);
            this.c.setClipBounds(this.b);
        }

        @Override // androidx.transition.Transition.f
        public /* synthetic */ void c(Transition transition, boolean z) {
            tr2.a(this, transition, z);
        }

        @Override // androidx.transition.Transition.f
        public /* synthetic */ void f(Transition transition, boolean z) {
            tr2.b(this, transition, z);
        }

        @Override // androidx.transition.Transition.f
        public void g(Transition transition) {
            View view = this.c;
            int i = a12.e;
            this.c.setClipBounds((Rect) view.getTag(i));
            this.c.setTag(i, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            if (z) {
                this.c.setClipBounds(this.a);
            } else {
                this.c.setClipBounds(this.b);
            }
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
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void o0(y yVar, boolean z) {
        View view = yVar.b;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect rect = z ? (Rect) view.getTag(a12.e) : null;
        if (rect == null) {
            rect = view.getClipBounds();
        }
        Rect rect2 = rect != a0 ? rect : null;
        yVar.a.put("android:clipBounds:clip", rect2);
        if (rect2 == null) {
            yVar.a.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // androidx.transition.Transition
    public String[] K() {
        return Z;
    }

    @Override // androidx.transition.Transition
    public void l(y yVar) {
        o0(yVar, false);
    }

    @Override // androidx.transition.Transition
    public void o(y yVar) {
        o0(yVar, true);
    }

    @Override // androidx.transition.Transition
    public Animator s(ViewGroup viewGroup, y yVar, y yVar2) {
        if (yVar == null || yVar2 == null || !yVar.a.containsKey("android:clipBounds:clip") || !yVar2.a.containsKey("android:clipBounds:clip")) {
            return null;
        }
        Rect rect = (Rect) yVar.a.get("android:clipBounds:clip");
        Rect rect2 = (Rect) yVar2.a.get("android:clipBounds:clip");
        if (rect == null && rect2 == null) {
            return null;
        }
        Rect rect3 = rect == null ? (Rect) yVar.a.get("android:clipBounds:bounds") : rect;
        Rect rect4 = rect2 == null ? (Rect) yVar2.a.get("android:clipBounds:bounds") : rect2;
        if (rect3.equals(rect4)) {
            return null;
        }
        yVar2.b.setClipBounds(rect);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(yVar2.b, (Property<View, V>) c0.c, new m(new Rect()), rect3, rect4);
        a aVar = new a(yVar2.b, rect, rect2);
        ofObject.addListener(aVar);
        b(aVar);
        return ofObject;
    }
}
