package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class zk implements cp0 {
    private final Context a;

    public zk(Context context) {
        this.a = context;
    }

    @Override // defpackage.cp0
    public String a() {
        return eu2.o(this.a).toString();
    }

    @Override // defpackage.cp0
    public String b() {
        StringBuilder g = eu2.g();
        if (!eu2.a(g, "community") || !eu2.a(g, "attaches")) {
            return null;
        }
        g.append("/");
        return g.toString();
    }

    @Override // defpackage.cp0
    public String c() {
        StringBuilder g = eu2.g();
        if (!eu2.a(g, "community")) {
            return null;
        }
        g.append("/");
        return g.toString();
    }
}
