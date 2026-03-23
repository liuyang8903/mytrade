package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class us3 {
    private static final us3 c = new us3();
    private final ConcurrentMap b = new ConcurrentHashMap();
    private final ys3 a = new es3();

    private us3() {
    }

    public static us3 a() {
        return c;
    }

    public final xs3 b(Class cls) {
        ir3.f(cls, "messageType");
        xs3 xs3Var = (xs3) this.b.get(cls);
        if (xs3Var != null) {
            return xs3Var;
        }
        xs3 a = this.a.a(cls);
        ir3.f(cls, "messageType");
        ir3.f(a, "schema");
        xs3 xs3Var2 = (xs3) this.b.putIfAbsent(cls, a);
        return xs3Var2 == null ? a : xs3Var2;
    }
}
