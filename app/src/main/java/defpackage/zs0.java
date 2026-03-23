package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zs0 {
    private final int a;
    private final lz2 b;

    public zs0(int i, lz2 lz2Var) {
        v11.e(lz2Var, "hint");
        this.a = i;
        this.b = lz2Var;
    }

    public final int a() {
        return this.a;
    }

    public final lz2 b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zs0)) {
            return false;
        }
        zs0 zs0Var = (zs0) obj;
        return this.a == zs0Var.a && v11.a(this.b, zs0Var.b);
    }

    public int hashCode() {
        return (this.a * 31) + this.b.hashCode();
    }

    public String toString() {
        return "GenerationalViewportHint(generationId=" + this.a + ", hint=" + this.b + ')';
    }
}
