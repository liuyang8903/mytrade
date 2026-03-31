package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ut1 {
    private final boolean a;
    private final boolean b;
    private final boolean c;
    private final boolean d;

    public ut1(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.d;
    }

    public final boolean d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut1)) {
            return false;
        }
        ut1 ut1Var = (ut1) obj;
        return this.a == ut1Var.a && this.b == ut1Var.b && this.c == ut1Var.c && this.d == ut1Var.d;
    }

    public int hashCode() {
        return (((((zc1.a(this.a) * 31) + zc1.a(this.b)) * 31) + zc1.a(this.c)) * 31) + zc1.a(this.d);
    }

    public String toString() {
        return "NetworkState(isConnected=" + this.a + ", isValidated=" + this.b + ", isMetered=" + this.c + ", isNotRoaming=" + this.d + ')';
    }
}
