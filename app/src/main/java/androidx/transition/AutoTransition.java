package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        G0();
    }

    private void G0() {
        D0(1);
        v0(new Fade(2)).v0(new ChangeBounds()).v0(new Fade(1));
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        G0();
    }
}
