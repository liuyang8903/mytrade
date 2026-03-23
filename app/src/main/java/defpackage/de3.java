package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class de3 {
    final List a = new ArrayList();

    protected de3() {
    }

    public abstract nd3 a(String str, rl3 rl3Var, List list);

    final nd3 b(String str) {
        if (this.a.contains(en3.e(str))) {
            throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
        }
        throw new IllegalArgumentException("Command not supported");
    }
}
