package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class hu3 {
    final List a = new ArrayList();

    protected hu3() {
    }

    public abstract rt3 a(String str, v14 v14Var, List list);

    final rt3 b(String str) {
        if (this.a.contains(i34.e(str))) {
            throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
        }
        throw new IllegalArgumentException("Command not supported");
    }
}
