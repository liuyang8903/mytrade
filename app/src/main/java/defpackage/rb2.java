package defpackage;

import android.os.Bundle;
import net.metaquotes.metatrader4.types.TradeTransaction;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class rb2 extends q21 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb2(Bundle bundle) {
        super(bundle);
        v11.e(bundle, "bundle");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rb2(TradeTransaction tradeTransaction) {
        this(new Bundle());
        v11.e(tradeTransaction, "transaction");
        h(false);
        this.d.putParcelable("trade_transaction", tradeTransaction);
    }
}
