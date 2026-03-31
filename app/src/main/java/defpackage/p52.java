package defpackage;

import defpackage.n52;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class p52 {
    public static final n52 a() {
        return new jo1(null, true, 1, null);
    }

    public static final jo1 b(n52.b... bVarArr) {
        k61.e(bVarArr, "pairs");
        jo1 jo1Var = new jo1(null, false, 1, null);
        jo1Var.g((n52.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
        return jo1Var;
    }
}
