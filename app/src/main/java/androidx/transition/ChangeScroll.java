package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChangeScroll extends Transition {
    private static final String[] Z = {"android:changeScroll:x", "android:changeScroll:y"};

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void o0(y yVar) {
        yVar.a.put("android:changeScroll:x", Integer.valueOf(yVar.b.getScrollX()));
        yVar.a.put("android:changeScroll:y", Integer.valueOf(yVar.b.getScrollY()));
    }

    @Override // androidx.transition.Transition
    public String[] K() {
        return Z;
    }

    @Override // androidx.transition.Transition
    public void l(y yVar) {
        o0(yVar);
    }

    @Override // androidx.transition.Transition
    public void o(y yVar) {
        o0(yVar);
    }

    @Override // androidx.transition.Transition
    public Animator s(ViewGroup viewGroup, y yVar, y yVar2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (yVar == null || yVar2 == null) {
            return null;
        }
        View view = yVar2.b;
        int intValue = ((Integer) yVar.a.get("android:changeScroll:x")).intValue();
        int intValue2 = ((Integer) yVar2.a.get("android:changeScroll:x")).intValue();
        int intValue3 = ((Integer) yVar.a.get("android:changeScroll:y")).intValue();
        int intValue4 = ((Integer) yVar2.a.get("android:changeScroll:y")).intValue();
        if (intValue != intValue2) {
            view.setScrollX(intValue);
            objectAnimator = ObjectAnimator.ofInt(view, "scrollX", intValue, intValue2);
        } else {
            objectAnimator = null;
        }
        if (intValue3 != intValue4) {
            view.setScrollY(intValue3);
            objectAnimator2 = ObjectAnimator.ofInt(view, "scrollY", intValue3, intValue4);
        }
        return x.c(objectAnimator, objectAnimator2);
    }
}
