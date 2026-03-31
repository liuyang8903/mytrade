package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class mt3 implements rt3 {
    @Override // defpackage.rt3
    public final rt3 d() {
        return rt3.f;
    }

    @Override // defpackage.rt3
    public final Double e() {
        return Double.valueOf(0.0d);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof mt3;
    }

    @Override // defpackage.rt3
    public final String f() {
        return "null";
    }

    @Override // defpackage.rt3
    public final Boolean h() {
        return Boolean.FALSE;
    }

    public final int hashCode() {
        return 1;
    }

    @Override // defpackage.rt3
    public final Iterator i() {
        return null;
    }

    @Override // defpackage.rt3
    public final rt3 k(String str, v14 v14Var, List list) {
        throw new IllegalStateException(String.format("null has no function %s", str));
    }
}
