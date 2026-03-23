package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class bx3 extends sc3 {
    private final uw3 o;

    public bx3(uw3 uw3Var) {
        super("internal.logger");
        this.o = uw3Var;
        this.n.put("log", new xw3(this, false, true));
        this.n.put("silent", new zv3(this, "silent"));
        ((sc3) this.n.get("silent")).m("log", new xw3(this, true, true));
        this.n.put("unmonitored", new qw3(this, "unmonitored"));
        ((sc3) this.n.get("unmonitored")).m("log", new xw3(this, false, false));
    }

    @Override // defpackage.sc3
    public final nd3 a(rl3 rl3Var, List list) {
        return nd3.e;
    }
}
