package defpackage;

import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.ServerRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fa3 {
    public final void a(String str, String str2, String str3, boolean z) {
        boolean z2 = Settings.i("Preferential.UtmSource", null) != null;
        boolean z3 = Settings.i("Preferential.UtmCampaign", null) != null;
        if ((z2 || z3) && !z) {
            return;
        }
        Settings.r("Preferential.UtmSource", str);
        Settings.r("Preferential.UtmCampaign", str2);
        FintezaConnect.setCampaignParams(str2, str);
        Settings.r("Preferential.UtmSource", str);
        Settings.r("Preferential.UtmCampaign", str2);
        a r0 = a.r0();
        ServerRecord serversFind = r0 != null ? r0.serversFind(str3) : null;
        if (serversFind != null) {
            FintezaConnect.setCampaignParams(str2, str, serversFind.n, serversFind.s);
        } else {
            FintezaConnect.setCampaignParams(str2, str);
        }
    }
}
