package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ed4 extends ws3 {
    private final xc4 o;

    public ed4(xc4 xc4Var) {
        super("internal.logger");
        this.o = xc4Var;
        this.n.put("log", new ad4(this, false, true));
        this.n.put("silent", new cc4(this, "silent"));
        ((ws3) this.n.get("silent")).m("log", new ad4(this, true, true));
        this.n.put("unmonitored", new tc4(this, "unmonitored"));
        ((ws3) this.n.get("unmonitored")).m("log", new ad4(this, false, false));
    }

    @Override // defpackage.ws3
    public final rt3 b(v14 v14Var, List list) {
        return rt3.e;
    }
}
