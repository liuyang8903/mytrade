package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class y53 implements iq1 {
    final /* synthetic */ dn2 a;
    final /* synthetic */ a63 b;

    y53(a63 a63Var, dn2 dn2Var) {
        this.b = a63Var;
        this.a = dn2Var;
    }

    @Override // defpackage.iq1
    public final void a(bn2 bn2Var) {
        Map map;
        map = this.b.b;
        map.remove(this.a);
    }
}
