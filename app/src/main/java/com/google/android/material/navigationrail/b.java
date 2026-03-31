package com.google.android.material.navigationrail;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.y;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class b extends Transition {
    b() {
    }

    @Override // androidx.transition.Transition
    public void m(y yVar) {
        yVar.a.put("NavigationRailLabelVisibility", Integer.valueOf(yVar.b.getVisibility()));
    }

    @Override // androidx.transition.Transition
    public void p(y yVar) {
        yVar.a.put("NavigationRailLabelVisibility", Integer.valueOf(yVar.b.getVisibility()));
    }

    @Override // androidx.transition.Transition
    public Animator t(ViewGroup viewGroup, y yVar, y yVar2) {
        if (yVar == null || yVar2 == null || yVar.a.get("NavigationRailLabelVisibility") == null || yVar2.a.get("NavigationRailLabelVisibility") == null) {
            return super.t(viewGroup, yVar, yVar2);
        }
        if (((Integer) yVar.a.get("NavigationRailLabelVisibility")).intValue() != 8 || ((Integer) yVar2.a.get("NavigationRailLabelVisibility")).intValue() != 0) {
            return super.t(viewGroup, yVar, yVar2);
        }
        final View view = yVar2.b;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.navigationrail.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                view.setTranslationX((1.0f - valueAnimator.getAnimatedFraction()) * (-30.0f));
            }
        });
        return ofFloat;
    }
}
