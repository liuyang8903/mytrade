package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract /* synthetic */ class xc3 {
    public static nd3 a(cd3 cd3Var, nd3 nd3Var, rl3 rl3Var, List list) {
        if (cd3Var.l(nd3Var.f())) {
            nd3 o = cd3Var.o(nd3Var.f());
            if (o instanceof sc3) {
                return ((sc3) o).a(rl3Var, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", nd3Var.f()));
        }
        if (!"hasOwnProperty".equals(nd3Var.f())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", nd3Var.f()));
        }
        en3.h("hasOwnProperty", 1, list);
        return cd3Var.l(rl3Var.b((nd3) list.get(0)).f()) ? nd3.j : nd3.k;
    }

    public static Iterator b(Map map) {
        return new ad3(map.keySet().iterator());
    }
}
