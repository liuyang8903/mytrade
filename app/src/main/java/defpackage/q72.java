package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class q72 {
    private static final q72 c = new q72();
    static boolean d = false;
    private final ConcurrentMap b = new ConcurrentHashMap();
    private final dk2 a = new xg1();

    private q72() {
    }

    public static q72 a() {
        return c;
    }

    public ck2 b(Class cls, ck2 ck2Var) {
        j61.b(cls, "messageType");
        j61.b(ck2Var, "schema");
        return (ck2) this.b.putIfAbsent(cls, ck2Var);
    }

    public ck2 c(Class cls) {
        ck2 b;
        j61.b(cls, "messageType");
        ck2 ck2Var = (ck2) this.b.get(cls);
        return (ck2Var != null || (b = b(cls, (ck2Var = this.a.a(cls)))) == null) ? ck2Var : b;
    }

    public ck2 d(Object obj) {
        return c(obj.getClass());
    }
}
