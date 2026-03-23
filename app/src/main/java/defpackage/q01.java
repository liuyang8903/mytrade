package defpackage;

import androidx.lifecycle.f0;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class q01 {
    private final Map a = new LinkedHashMap();

    public final void a(c41 c41Var, lr0 lr0Var) {
        v11.e(c41Var, "clazz");
        v11.e(lr0Var, "initializer");
        if (!this.a.containsKey(c41Var)) {
            this.a.put(c41Var, new xx2(c41Var, lr0Var));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + ey2.a(c41Var) + '.').toString());
    }

    public final f0.c b() {
        return dy2.a.a(this.a.values());
    }
}
