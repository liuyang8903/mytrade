package defpackage;

import android.text.TextUtils;
import net.metaquotes.metatrader4.terminal.a;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class tm1 implements ch1 {
    @Override // defpackage.ch1
    public void a(bh1 bh1Var) {
        a r0 = a.r0();
        String networkLinkId = r0 != null ? r0.networkLinkId() : null;
        if (TextUtils.isEmpty(networkLinkId)) {
            return;
        }
        bh1Var.b("utm_link", networkLinkId);
    }
}
