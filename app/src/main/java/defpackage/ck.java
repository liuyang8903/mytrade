package defpackage;

import net.metaquotes.analytics.Analytics;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ck implements r4 {
    @Override // defpackage.r4
    public void a(String str) {
        b(new u4(str));
    }

    @Override // defpackage.r4
    public void b(u4 u4Var) {
        Analytics.sendEvent(u4Var);
    }
}
