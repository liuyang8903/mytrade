package defpackage;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e21 {
    private final t52 a;
    private final Set b;

    public e21(t52 t52Var) {
        v11.e(t52Var, "database");
        this.a = t52Var;
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        v11.d(newSetFromMap, "newSetFromMap(IdentityHashMap())");
        this.b = newSetFromMap;
    }
}
