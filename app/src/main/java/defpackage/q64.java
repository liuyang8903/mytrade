package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class q64 {
    private static volatile q64 b;
    static final q64 c = new q64(true);
    private final Map a = Collections.EMPTY_MAP;

    q64(boolean z) {
    }

    public static q64 a() {
        q64 q64Var = b;
        if (q64Var != null) {
            return q64Var;
        }
        synchronized (q64.class) {
            try {
                q64 q64Var2 = b;
                if (q64Var2 != null) {
                    return q64Var2;
                }
                q64 a = x64.a(q64.class);
                b = a;
                return a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final d74 b(p84 p84Var, int i) {
        he3.a(this.a.get(new p64(p84Var, i)));
        return null;
    }
}
