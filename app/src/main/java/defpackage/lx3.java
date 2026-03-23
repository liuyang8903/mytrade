package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class lx3 extends sc3 {
    private final wx3 o;

    public lx3(wx3 wx3Var) {
        super("internal.registerCallback");
        this.o = wx3Var;
    }

    @Override // defpackage.sc3
    public final nd3 a(rl3 rl3Var, List list) {
        en3.h(this.m, 3, list);
        String f = rl3Var.b((nd3) list.get(0)).f();
        nd3 b = rl3Var.b((nd3) list.get(1));
        if (!(b instanceof kd3)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        nd3 b2 = rl3Var.b((nd3) list.get(2));
        if (!(b2 instanceof fd3)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        fd3 fd3Var = (fd3) b2;
        if (!fd3Var.l("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.o.a(f, fd3Var.l("priority") ? en3.b(fd3Var.o("priority").e().doubleValue()) : 1000, (kd3) b, fd3Var.o("type").f());
        return nd3.e;
    }
}
