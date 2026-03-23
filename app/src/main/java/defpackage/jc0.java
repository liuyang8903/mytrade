package defpackage;

import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class jc0 {
    private final pe1 a;
    private final cq2 b;
    private final d2 c;
    private final wd2 d;
    private final xg1 e;

    public jc0(pe1 pe1Var, cq2 cq2Var, d2 d2Var, wd2 wd2Var, xg1 xg1Var) {
        this.a = pe1Var;
        this.b = cq2Var;
        this.c = d2Var;
        this.d = wd2Var;
        this.e = xg1Var;
    }

    public void a() {
        this.a.b();
        this.b.a(null);
        this.d.putInt("GCM.Status", 4);
        this.e.a(null);
        this.c.L0();
        Publisher.publish(1009);
    }
}
