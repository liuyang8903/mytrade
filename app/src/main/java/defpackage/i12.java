package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class i12 implements Serializable {
    private final Object m;
    private final Object n;

    public i12(Object obj, Object obj2) {
        this.m = obj;
        this.n = obj2;
    }

    public final Object a() {
        return this.m;
    }

    public final Object b() {
        return this.n;
    }

    public final Object c() {
        return this.m;
    }

    public final Object d() {
        return this.n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i12)) {
            return false;
        }
        i12 i12Var = (i12) obj;
        return k61.a(this.m, i12Var.m) && k61.a(this.n, i12Var.n);
    }

    public int hashCode() {
        Object obj = this.m;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.n;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.m + ", " + this.n + ')';
    }
}
