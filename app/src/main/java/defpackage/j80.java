package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class j80 implements gn2 {
    private final gn2 a;
    public final w81 b;
    private final String c;

    public j80(gn2 gn2Var, w81 w81Var) {
        k61.e(gn2Var, "original");
        k61.e(w81Var, "kClass");
        this.a = gn2Var;
        this.b = w81Var;
        this.c = gn2Var.a() + '<' + w81Var.b() + '>';
    }

    @Override // defpackage.gn2
    public String a() {
        return this.c;
    }

    @Override // defpackage.gn2
    public pn2 c() {
        return this.a.c();
    }

    @Override // defpackage.gn2
    public int d() {
        return this.a.d();
    }

    @Override // defpackage.gn2
    public String e(int i) {
        return this.a.e(i);
    }

    public boolean equals(Object obj) {
        j80 j80Var = obj instanceof j80 ? (j80) obj : null;
        return j80Var != null && k61.a(this.a, j80Var.a) && k61.a(j80Var.b, this.b);
    }

    @Override // defpackage.gn2
    public gn2 f(int i) {
        return this.a.f(i);
    }

    @Override // defpackage.gn2
    public boolean g(int i) {
        return this.a.g(i);
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + a().hashCode();
    }

    public String toString() {
        return "ContextDescriptor(kClass: " + this.b + ", original: " + this.a + ')';
    }
}
