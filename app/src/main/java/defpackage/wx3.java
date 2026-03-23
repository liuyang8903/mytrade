package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class wx3 {
    final TreeMap a = new TreeMap();
    final TreeMap b = new TreeMap();

    private static final int c(rl3 rl3Var, kd3 kd3Var, nd3 nd3Var) {
        nd3 a = kd3Var.a(rl3Var, Collections.singletonList(nd3Var));
        if (a instanceof oc3) {
            return en3.b(a.e().doubleValue());
        }
        return -1;
    }

    public final void a(String str, int i, kd3 kd3Var, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.a;
        }
        if (treeMap.containsKey(Integer.valueOf(i))) {
            i = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i), kd3Var);
    }

    public final void b(rl3 rl3Var, ob3 ob3Var) {
        yr3 yr3Var = new yr3(ob3Var);
        for (Integer num : this.a.keySet()) {
            lb3 clone = ob3Var.b().clone();
            int c = c(rl3Var, (kd3) this.a.get(num), yr3Var);
            if (c == 2 || c == -1) {
                ob3Var.f(clone);
            }
        }
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            c(rl3Var, (kd3) this.b.get((Integer) it.next()), yr3Var);
        }
    }
}
