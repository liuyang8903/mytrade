package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a0 extends ClickableSpan {
    private final int m;
    private final j1 n;
    private final int o;

    public a0(int i, j1 j1Var, int i2) {
        this.m = i;
        this.n = j1Var;
        this.o = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.m);
        this.n.d0(this.o, bundle);
    }
}
