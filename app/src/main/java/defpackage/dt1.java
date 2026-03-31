package defpackage;

import android.text.TextUtils;
import net.metaquotes.metatrader4.terminal.a;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class dt1 implements dn1 {
    @Override // defpackage.dn1
    public void a(cn1 cn1Var) {
        a r0 = a.r0();
        String networkLinkId = r0 != null ? r0.networkLinkId() : null;
        if (TextUtils.isEmpty(networkLinkId)) {
            return;
        }
        cn1Var.b("utm_link", networkLinkId);
    }
}
