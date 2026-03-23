package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ht0 {
    private static volatile ht0 b;
    private final Set a = new HashSet();

    ht0() {
    }

    public static ht0 a() {
        ht0 ht0Var;
        ht0 ht0Var2 = b;
        if (ht0Var2 != null) {
            return ht0Var2;
        }
        synchronized (ht0.class) {
            try {
                ht0Var = b;
                if (ht0Var == null) {
                    ht0Var = new ht0();
                    b = ht0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ht0Var;
    }

    Set b() {
        Set unmodifiableSet;
        synchronized (this.a) {
            unmodifiableSet = Collections.unmodifiableSet(this.a);
        }
        return unmodifiableSet;
    }
}
