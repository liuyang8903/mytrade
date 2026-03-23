package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ge3 {
    final Map a = new HashMap();
    final uf3 b = new uf3();

    public ge3() {
        b(new be3());
        b(new ie3());
        b(new le3());
        b(new ef3());
        b(new qf3());
        b(new sf3());
        b(new wf3());
    }

    public final nd3 a(rl3 rl3Var, nd3 nd3Var) {
        en3.c(rl3Var);
        if (!(nd3Var instanceof pd3)) {
            return nd3Var;
        }
        pd3 pd3Var = (pd3) nd3Var;
        ArrayList b = pd3Var.b();
        String a = pd3Var.a();
        return (this.a.containsKey(a) ? (de3) this.a.get(a) : this.b).a(a, rl3Var, b);
    }

    final void b(de3 de3Var) {
        Iterator it = de3Var.a.iterator();
        while (it.hasNext()) {
            this.a.put(((yf3) it.next()).b().toString(), de3Var);
        }
    }
}
