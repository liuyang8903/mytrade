package defpackage;

import defpackage.bx0;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class rn0 {
    private static volatile rn0 b;
    static final rn0 c = new rn0(true);
    private final Map a = Collections.EMPTY_MAP;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        private final Object a;
        private final int b;

        a(Object obj, int i) {
            this.a = obj;
            this.b = i;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.a) * 65535) + this.b;
        }
    }

    rn0(boolean z) {
    }

    public static rn0 b() {
        rn0 rn0Var;
        if (q72.d) {
            return c;
        }
        rn0 rn0Var2 = b;
        if (rn0Var2 != null) {
            return rn0Var2;
        }
        synchronized (rn0.class) {
            try {
                rn0Var = b;
                if (rn0Var == null) {
                    rn0Var = qn0.a();
                    b = rn0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rn0Var;
    }

    public bx0.c a(dk1 dk1Var, int i) {
        he3.a(this.a.get(new a(dk1Var, i)));
        return null;
    }
}
