package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class c62 implements gn2 {
    private final String a;
    private final b62 b;

    public c62(String str, b62 b62Var) {
        k61.e(str, "serialName");
        k61.e(b62Var, "kind");
        this.a = str;
        this.b = b62Var;
    }

    private final Void b() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.gn2
    public String a() {
        return this.a;
    }

    @Override // defpackage.gn2
    public int d() {
        return 0;
    }

    @Override // defpackage.gn2
    public String e(int i) {
        b();
        throw new r91();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c62)) {
            return false;
        }
        c62 c62Var = (c62) obj;
        return k61.a(a(), c62Var.a()) && k61.a(c(), c62Var.c());
    }

    @Override // defpackage.gn2
    public gn2 f(int i) {
        b();
        throw new r91();
    }

    @Override // defpackage.gn2
    public boolean g(int i) {
        b();
        throw new r91();
    }

    @Override // defpackage.gn2
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public b62 c() {
        return this.b;
    }

    public int hashCode() {
        return a().hashCode() + (c().hashCode() * 31);
    }

    public String toString() {
        return "PrimitiveDescriptor(" + a() + ')';
    }
}
