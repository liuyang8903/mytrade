package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class x84 {
    private static final x84 c = new x84();
    private final ConcurrentMap b = new ConcurrentHashMap();
    private final b94 a = new h84();

    private x84() {
    }

    public static x84 a() {
        return c;
    }

    public final a94 b(Class cls) {
        l74.f(cls, "messageType");
        a94 a94Var = (a94) this.b.get(cls);
        if (a94Var != null) {
            return a94Var;
        }
        a94 a = this.a.a(cls);
        l74.f(cls, "messageType");
        l74.f(a, "schema");
        a94 a94Var2 = (a94) this.b.putIfAbsent(cls, a);
        return a94Var2 == null ? a : a94Var2;
    }
}
