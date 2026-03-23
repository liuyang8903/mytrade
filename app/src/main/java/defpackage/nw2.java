package defpackage;

import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.ServerRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class nw2 {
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
