package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ab extends d22 {
    private final long a;
    private final p43 b;
    private final xl0 c;

    ab(long j, p43 p43Var, xl0 xl0Var) {
        this.a = j;
        if (p43Var == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.b = p43Var;
        if (xl0Var == null) {
            throw new NullPointerException("Null event");
        }
        this.c = xl0Var;
    }

    @Override // defpackage.d22
    public xl0 b() {
        return this.c;
    }

    @Override // defpackage.d22
    public long c() {
        return this.a;
    }

    @Override // defpackage.d22
    public p43 d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d22) {
            d22 d22Var = (d22) obj;
            if (this.a == d22Var.c() && this.b.equals(d22Var.d()) && this.c.equals(d22Var.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        return ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
