package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.f;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.types.TradeRecord;
import net.metaquotes.metatrader4.types.TradeTransaction;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class d02 extends f implements DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        Bundle L = L();
        a r0 = a.r0();
        if (r0 == null) {
            return;
        }
        if (!L.containsKey("transaction")) {
            throw new IllegalArgumentException();
        }
        r0.tradeTransaction((TradeTransaction) L.getParcelable("transaction"));
    }

    @Override // androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        H();
        Bundle L = L();
        if (!L.containsKey("transaction")) {
            throw new IllegalArgumentException();
        }
        TradeTransaction tradeTransaction = (TradeTransaction) L.getParcelable("transaction");
        if (tradeTransaction == null) {
            throw new IllegalArgumentException();
        }
        zh1 zh1Var = new zh1(R1());
        zh1Var.G(p0(R.string.delete_order_prompt, tradeTransaction.o, TradeRecord.c(tradeTransaction.s)));
        zh1Var.R(R.string.order_delete);
        zh1Var.M(R.string.delete, this);
        zh1Var.I(R.string.cancel, null);
        return zh1Var.a();
    }
}
