package defpackage;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class u61 {
    private final sf2 a;
    private final Set b;

    public u61(sf2 sf2Var) {
        k61.e(sf2Var, "database");
        this.a = sf2Var;
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        k61.d(newSetFromMap, "newSetFromMap(...)");
        this.b = newSetFromMap;
    }
}
