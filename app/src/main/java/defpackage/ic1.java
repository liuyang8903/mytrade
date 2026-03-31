package defpackage;

import defpackage.nv2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ic1 implements gn2 {
    private final gn2 a;
    private final int b;

    public /* synthetic */ ic1(gn2 gn2Var, qc0 qc0Var) {
        this(gn2Var);
    }

    @Override // defpackage.gn2
    public pn2 c() {
        return nv2.b.a;
    }

    @Override // defpackage.gn2
    public int d() {
        return this.b;
    }

    @Override // defpackage.gn2
    public String e(int i) {
        return String.valueOf(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ic1)) {
            return false;
        }
        ic1 ic1Var = (ic1) obj;
        return k61.a(this.a, ic1Var.a) && k61.a(a(), ic1Var.a());
    }

    @Override // defpackage.gn2
    public gn2 f(int i) {
        if (i >= 0) {
            return this.a;
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + a() + " expects only non-negative indices").toString());
    }

    @Override // defpackage.gn2
    public boolean g(int i) {
        if (i >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + a() + " expects only non-negative indices").toString());
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + a().hashCode();
    }

    public String toString() {
        return a() + '(' + this.a + ')';
    }

    private ic1(gn2 gn2Var) {
        this.a = gn2Var;
        this.b = 1;
    }
}
