package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.a;
import androidx.fragment.app.f;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.TradeInfoRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class o1 extends f {
    @Override // androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        TradeInfoRecord tradeInfoRecord;
        Bundle L = L();
        a.C0006a c0006a = new a.C0006a(R1());
        c0006a.o(R.string.info);
        if (L != null && L.containsKey("account")) {
            Parcelable parcelable = L.getParcelable("account");
            if (parcelable instanceof AccountRecord) {
                AccountRecord accountRecord = (AccountRecord) parcelable;
                StringBuilder sb = new StringBuilder();
                net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
                if (r0 == null || r0.h() != accountRecord.n) {
                    tradeInfoRecord = null;
                } else {
                    tradeInfoRecord = new TradeInfoRecord();
                    r0.tradeGetInfo(tradeInfoRecord);
                }
                sb.append(accountRecord.n);
                sb.append(" - ");
                sb.append(accountRecord.m);
                sb.append("\n");
                sb.append(accountRecord.t);
                sb.append("\n");
                sb.append(accountRecord.u);
                sb.append(" ");
                yn2.k(sb, tradeInfoRecord != null ? tradeInfoRecord.b : accountRecord.x, accountRecord.v);
                if (r0 != null && r0.h() == accountRecord.n) {
                    sb.append("\n access point: ");
                    sb.append(r0.g());
                }
                c0006a.g(sb.toString());
            }
        }
        c0006a.l(R.string.ok, null);
        return c0006a.a();
    }
}
