package defpackage;

import android.text.TextUtils;
import java.util.Locale;
import net.metaquotes.channels.g;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.TradeInfoRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class wf1 implements l9 {
    @Override // defpackage.l9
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
        gVar.b("balance", c03.f(tradeInfoRecord.b, tradeInfoRecord.a));
        gVar.b("currency", accountRecord.u);
        gVar.b("acc_type", str);
        gVar.b("leverage", String.valueOf((int) accountRecord.w));
        gVar.b("lang", fd1.j(Locale.getDefault()));
    }
}
