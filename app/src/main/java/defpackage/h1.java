package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.f;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.TradeInfoRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class h1 extends f {
    @Override // androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        TradeInfoRecord tradeInfoRecord;
        Bundle L = L();
        zh1 zh1Var = new zh1(R1());
        zh1Var.R(R.string.info);
        if (L != null && L.containsKey("account")) {
            Parcelable parcelable = L.getParcelable("account");
            if (parcelable instanceof AccountRecord) {
                AccountRecord accountRecord = (AccountRecord) parcelable;
                StringBuilder sb = new StringBuilder();
                a r0 = a.r0();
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
                c03.k(sb, tradeInfoRecord != null ? tradeInfoRecord.b : accountRecord.x, accountRecord.v);
                if (r0 != null && r0.h() == accountRecord.n) {
                    sb.append("\n access point: ");
                    sb.append(r0.g());
                }
                zh1Var.G(sb.toString());
            }
        }
        zh1Var.M(R.string.ok, null);
        return zh1Var.a();
    }
}
