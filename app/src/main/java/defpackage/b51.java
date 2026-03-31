package defpackage;

import androidx.lifecycle.f0;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b51 {
    private final Map a = new LinkedHashMap();

    public final void a(w81 w81Var, nv0 nv0Var) {
        k61.e(w81Var, "clazz");
        k61.e(nv0Var, "initializer");
        if (!this.a.containsKey(w81Var)) {
            this.a.put(w81Var, new pb3(w81Var, nv0Var));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + wb3.a(w81Var) + '.').toString());
    }

    public final f0.c b() {
        return vb3.a.a(this.a.values());
    }
}
