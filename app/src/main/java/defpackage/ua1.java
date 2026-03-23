package defpackage;

import android.text.TextUtils;
import java.util.Locale;
import net.metaquotes.channels.g;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.TradeInfoRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ua1 implements o9 {
    @Override // defpackage.o9
    public void a(g gVar) {
        AccountRecord accountRecord;
        a r0 = a.r0();
        TradeInfoRecord tradeInfoRecord = new TradeInfoRecord();
        if (r0 != null) {
            accountRecord = r0.accountsGet(r0.h());
            r0.tradeGetInfo(tradeInfoRecord);
        } else {
            accountRecord = null;
        }
        if (accountRecord != null) {
            gVar.a("account", accountRecord.n);
            gVar.b("broker", accountRecord.o);
        }
        if (accountRecord == null || TextUtils.isEmpty(accountRecord.u) || accountRecord.w <= 0) {
            return;
        }
        String str = accountRecord.q ? "1" : "0";
        gVar.b("balance", yn2.f(tradeInfoRecord.b, tradeInfoRecord.a));
        gVar.b("currency", accountRecord.u);
        gVar.b("acc_type", str);
        gVar.b("leverage", String.valueOf((int) accountRecord.w));
        gVar.b("lang", c81.j(Locale.getDefault()));
    }
}
