package defpackage;

import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class wq3 extends sc3 {
    private final ob3 o;

    public wq3(ob3 ob3Var) {
        super("internal.eventLogger");
        this.o = ob3Var;
    }

    @Override // defpackage.sc3
    public final nd3 a(rl3 rl3Var, List list) {
        en3.h(this.m, 3, list);
        String f = rl3Var.b((nd3) list.get(0)).f();
        long a = (long) en3.a(rl3Var.b((nd3) list.get(1)).e().doubleValue());
        nd3 b = rl3Var.b((nd3) list.get(2));
        this.o.e(f, a, b instanceof fd3 ? en3.g((fd3) b) : new HashMap());
        return nd3.e;
    }
}
