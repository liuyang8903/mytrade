package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class it1 implements Serializable {
    private final Object m;
    private final Object n;

    public it1(Object obj, Object obj2) {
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
        if (!(obj instanceof it1)) {
            return false;
        }
        it1 it1Var = (it1) obj;
        return v11.a(this.m, it1Var.m) && v11.a(this.n, it1Var.n);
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
