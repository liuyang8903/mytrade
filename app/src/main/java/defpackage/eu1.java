package defpackage;

import android.os.Bundle;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class eu1 extends m71 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu1(Bundle bundle) {
        super(bundle);
        k61.e(bundle, "bundle");
    }

    public final void k(int i) {
        this.d.putInt("action", i);
    }

    public final void l(int i) {
        this.d.putInt("order", i);
    }

    public final void m(String str) {
        k61.e(str, "symbol");
        this.d.putString("symbol", str);
    }

    public eu1() {
        this(new Bundle());
        g(0.8d);
        i(80);
        j(uo2.g(Integer.valueOf(R.id.nav_order), Integer.valueOf(R.id.nav_order_send)));
    }
}
