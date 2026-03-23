package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class bt3 extends sc3 {
    final /* synthetic */ wu3 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bt3(tt3 tt3Var, String str, wu3 wu3Var) {
        super("getValue");
        this.o = wu3Var;
    }

    @Override // defpackage.sc3
    public final nd3 a(rl3 rl3Var, List list) {
        en3.h("getValue", 2, list);
        nd3 b = rl3Var.b((nd3) list.get(0));
        nd3 b2 = rl3Var.b((nd3) list.get(1));
        String l = this.o.l(b.f());
        return l != null ? new wd3(l) : b2;
    }
}
