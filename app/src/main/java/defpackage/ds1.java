package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.types.TradeRecord;
import net.metaquotes.metatrader4.types.TradeTransaction;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ds1 extends f implements DialogInterface.OnClickListener {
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
        FragmentActivity H = H();
        Bundle L = L();
        if (!L.containsKey("transaction")) {
            throw new IllegalArgumentException();
        }
        TradeTransaction tradeTransaction = (TradeTransaction) L.getParcelable("transaction");
        if (tradeTransaction == null) {
            throw new IllegalArgumentException();
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(H);
        builder.setMessage(p0(R.string.delete_order_prompt, tradeTransaction.o, TradeRecord.c(tradeTransaction.s)));
        builder.setTitle(R.string.order_delete);
        builder.setPositiveButton(R.string.delete, this);
        builder.setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null);
        return builder.create();
    }
}
