package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        B0();
    }

    private void B0() {
        y0(1);
        q0(new Fade(2)).q0(new ChangeBounds()).q0(new Fade(1));
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        B0();
    }
}
