package defpackage;

import android.os.Bundle;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pn1 extends q21 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn1(Bundle bundle) {
        super(bundle);
        v11.e(bundle, "bundle");
    }

    public final void k(int i) {
        this.d.putInt("action", i);
    }

    public final void l(int i) {
        this.d.putInt("order", i);
    }

    public final void m(String str) {
        v11.e(str, "symbol");
        this.d.putString("symbol", str);
    }

    public pn1() {
        this(new Bundle());
        g(0.8d);
        i(80);
        j(sd2.g(Integer.valueOf(R.id.nav_order), Integer.valueOf(R.id.nav_order_send)));
    }
}
