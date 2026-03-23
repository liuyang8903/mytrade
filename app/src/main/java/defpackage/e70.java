package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class e70 implements fc2 {
    private final fc2 a;
    public final c41 b;
    private final String c;

    public e70(fc2 fc2Var, c41 c41Var) {
        v11.e(fc2Var, "original");
        v11.e(c41Var, "kClass");
        this.a = fc2Var;
        this.b = c41Var;
        this.c = fc2Var.a() + '<' + c41Var.b() + '>';
    }

    @Override // defpackage.fc2
    public String a() {
        return this.c;
    }

    @Override // defpackage.fc2
    public oc2 c() {
        return this.a.c();
    }

    @Override // defpackage.fc2
    public int d() {
        return this.a.d();
    }

    @Override // defpackage.fc2
    public String e(int i) {
        return this.a.e(i);
    }

    public boolean equals(Object obj) {
        e70 e70Var = obj instanceof e70 ? (e70) obj : null;
        return e70Var != null && v11.a(this.a, e70Var.a) && v11.a(e70Var.b, this.b);
    }

    @Override // defpackage.fc2
    public fc2 f(int i) {
        return this.a.f(i);
    }

    @Override // defpackage.fc2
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
