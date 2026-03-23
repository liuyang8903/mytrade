package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class nq3 {
    private static volatile nq3 b;
    static final nq3 c = new nq3(true);
    private final Map a = Collections.EMPTY_MAP;

    nq3(boolean z) {
    }

    public static nq3 a() {
        nq3 nq3Var = b;
        if (nq3Var != null) {
            return nq3Var;
        }
        synchronized (nq3.class) {
            try {
                nq3 nq3Var2 = b;
                if (nq3Var2 != null) {
                    return nq3Var2;
                }
                nq3 a = uq3.a(nq3.class);
                b = a;
                return a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ar3 b(ms3 ms3Var, int i) {
        g03.a(this.a.get(new mq3(ms3Var, i)));
        return null;
    }
}
