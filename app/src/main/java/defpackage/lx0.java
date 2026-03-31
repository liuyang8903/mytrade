package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class lx0 {
    private static volatile lx0 b;
    private final Set a = new HashSet();

    lx0() {
    }

    public static lx0 a() {
        lx0 lx0Var;
        lx0 lx0Var2 = b;
        if (lx0Var2 != null) {
            return lx0Var2;
        }
        synchronized (lx0.class) {
            try {
                lx0Var = b;
                if (lx0Var == null) {
                    lx0Var = new lx0();
                    b = lx0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lx0Var;
    }

    Set b() {
        Set unmodifiableSet;
        synchronized (this.a) {
            unmodifiableSet = Collections.unmodifiableSet(this.a);
        }
        return unmodifiableSet;
    }
}
