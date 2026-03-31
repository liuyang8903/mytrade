package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zd4 {
    final TreeMap a = new TreeMap();
    final TreeMap b = new TreeMap();

    private static final int c(v14 v14Var, ot3 ot3Var, rt3 rt3Var) {
        rt3 b = ot3Var.b(v14Var, Collections.singletonList(rt3Var));
        if (b instanceof ss3) {
            return i34.b(b.e().doubleValue());
        }
        return -1;
    }

    public final void a(String str, int i, ot3 ot3Var, String str2) {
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
        treeMap.put(Integer.valueOf(i), ot3Var);
    }

    public final void b(v14 v14Var, sr3 sr3Var) {
        b84 b84Var = new b84(sr3Var);
        for (Integer num : this.a.keySet()) {
            pr3 clone = sr3Var.b().clone();
            int c = c(v14Var, (ot3) this.a.get(num), b84Var);
            if (c == 2 || c == -1) {
                sr3Var.f(clone);
            }
        }
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            c(v14Var, (ot3) this.b.get((Integer) it.next()), b84Var);
        }
    }
}
