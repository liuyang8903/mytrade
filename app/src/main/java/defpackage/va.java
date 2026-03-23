package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class va extends xt1 {
    private final long a;
    private final zr2 b;
    private final kj0 c;

    va(long j, zr2 zr2Var, kj0 kj0Var) {
        this.a = j;
        if (zr2Var == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.b = zr2Var;
        if (kj0Var == null) {
            throw new NullPointerException("Null event");
        }
        this.c = kj0Var;
    }

    @Override // defpackage.xt1
    public kj0 b() {
        return this.c;
    }

    @Override // defpackage.xt1
    public long c() {
        return this.a;
    }

    @Override // defpackage.xt1
    public zr2 d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xt1) {
            xt1 xt1Var = (xt1) obj;
            if (this.a == xt1Var.c() && this.b.equals(xt1Var.d()) && this.c.equals(xt1Var.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        return this.c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
