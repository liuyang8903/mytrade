package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class yv3 extends hu3 {
    @Override // defpackage.hu3
    public final rt3 a(String str, v14 v14Var, List list) {
        if (str == null || str.isEmpty() || !v14Var.h(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        rt3 d = v14Var.d(str);
        if (d instanceof ws3) {
            return ((ws3) d).b(v14Var, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
