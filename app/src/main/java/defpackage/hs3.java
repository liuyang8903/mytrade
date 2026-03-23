package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class hs3 {
    hs3() {
    }

    public static final int a(int i, Object obj, Object obj2) {
        gs3 gs3Var = (gs3) obj;
        g03.a(obj2);
        if (gs3Var.isEmpty()) {
            return 0;
        }
        Iterator it = gs3Var.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object b(Object obj, Object obj2) {
        gs3 gs3Var = (gs3) obj;
        gs3 gs3Var2 = (gs3) obj2;
        if (!gs3Var2.isEmpty()) {
            if (!gs3Var.l()) {
                gs3Var = gs3Var.h();
            }
            gs3Var.k(gs3Var2);
        }
        return gs3Var;
    }
}
