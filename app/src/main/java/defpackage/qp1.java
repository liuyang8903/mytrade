package defpackage;

import defpackage.oj2;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class qp1 implements m41 {
    private final Object a;
    private List b;
    private final t51 c;

    public qp1(final String str, Object obj) {
        v11.e(str, "serialName");
        v11.e(obj, "objectInstance");
        this.a = obj;
        this.b = j10.h();
        this.c = w51.b(b61.n, new jr0() { // from class: op1
            @Override // defpackage.jr0
            public final Object b() {
                fc2 g;
                g = qp1.g(str, this);
                return g;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fc2 g(String str, final qp1 qp1Var) {
        return lc2.b(str, oj2.c.a, new fc2[0], new lr0() { // from class: pp1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                qu2 h;
                h = qp1.h(qp1.this, (h00) obj);
                return h;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 h(qp1 qp1Var, h00 h00Var) {
        v11.e(h00Var, "$this$buildSerialDescriptor");
        h00Var.h(qp1Var.b);
        return qu2.a;
    }

    @Override // defpackage.m41, defpackage.sc2
    public fc2 a() {
        return (fc2) this.c.getValue();
    }

    @Override // defpackage.sc2
    public void c(ei0 ei0Var, Object obj) {
        v11.e(ei0Var, "encoder");
        v11.e(obj, "value");
        ei0Var.m(a()).i(a());
    }
}
