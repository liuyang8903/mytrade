package defpackage;

import android.os.Bundle;
import net.metaquotes.metatrader4.types.TradeTransaction;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class qm2 extends m71 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm2(Bundle bundle) {
        super(bundle);
        k61.e(bundle, "bundle");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public qm2(TradeTransaction tradeTransaction) {
        this(new Bundle());
        k61.e(tradeTransaction, "transaction");
        h(false);
        this.d.putParcelable("trade_transaction", tradeTransaction);
    }
}
