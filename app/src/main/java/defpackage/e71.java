package defpackage;

import defpackage.oj2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class e71 implements fc2 {
    private final fc2 a;
    private final int b;

    public /* synthetic */ e71(fc2 fc2Var, sa0 sa0Var) {
        this(fc2Var);
    }

    @Override // defpackage.fc2
    public oc2 c() {
        return oj2.b.a;
    }

    @Override // defpackage.fc2
    public int d() {
        return this.b;
    }

    @Override // defpackage.fc2
    public String e(int i) {
        return String.valueOf(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e71)) {
            return false;
        }
        e71 e71Var = (e71) obj;
        return v11.a(this.a, e71Var.a) && v11.a(a(), e71Var.a());
    }

    @Override // defpackage.fc2
    public fc2 f(int i) {
        if (i >= 0) {
            return this.a;
        }
        throw new IllegalArgumentException(("Illegal index " + i + ", " + a() + " expects only non-negative indices").toString());
    }

    @Override // defpackage.fc2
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

    private e71(fc2 fc2Var) {
        this.a = fc2Var;
        this.b = 1;
    }
}
