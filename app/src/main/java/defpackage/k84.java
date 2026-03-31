package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class k84 {
    k84() {
    }

    public static final int a(int i, Object obj, Object obj2) {
        j84 j84Var = (j84) obj;
        he3.a(obj2);
        if (j84Var.isEmpty()) {
            return 0;
        }
        Iterator it = j84Var.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object b(Object obj, Object obj2) {
        j84 j84Var = (j84) obj;
        j84 j84Var2 = (j84) obj2;
        if (!j84Var2.isEmpty()) {
            if (!j84Var.m()) {
                j84Var = j84Var.h();
            }
            j84Var.k(j84Var2);
        }
        return j84Var;
    }
}
