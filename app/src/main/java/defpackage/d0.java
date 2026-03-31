package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class d0 extends ClickableSpan {
    private final int m;
    private final c1 n;
    private final int o;

    public d0(int i, c1 c1Var, int i2) {
        this.m = i;
        this.n = c1Var;
        this.o = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.m);
        this.n.j0(this.o, bundle);
    }
}
