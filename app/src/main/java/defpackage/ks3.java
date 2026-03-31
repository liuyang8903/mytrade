package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ks3 implements rt3 {
    private final boolean m;

    public ks3(Boolean bool) {
        this.m = bool == null ? false : bool.booleanValue();
    }

    @Override // defpackage.rt3
    public final rt3 d() {
        return new ks3(Boolean.valueOf(this.m));
    }

    @Override // defpackage.rt3
    public final Double e() {
        return Double.valueOf(true != this.m ? 0.0d : 1.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ks3) && this.m == ((ks3) obj).m;
    }

    @Override // defpackage.rt3
    public final String f() {
        return Boolean.toString(this.m);
    }

    @Override // defpackage.rt3
    public final Boolean h() {
        return Boolean.valueOf(this.m);
    }

    public final int hashCode() {
        return Boolean.valueOf(this.m).hashCode();
    }

    @Override // defpackage.rt3
    public final Iterator i() {
        return null;
    }

    @Override // defpackage.rt3
    public final rt3 k(String str, v14 v14Var, List list) {
        if ("toString".equals(str)) {
            return new au3(Boolean.toString(this.m));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(this.m), str));
    }

    public final String toString() {
        return String.valueOf(this.m);
    }
}
