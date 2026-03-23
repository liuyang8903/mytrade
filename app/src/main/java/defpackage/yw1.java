package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class yw1 implements fc2 {
    private final String a;
    private final xw1 b;

    public yw1(String str, xw1 xw1Var) {
        v11.e(str, "serialName");
        v11.e(xw1Var, "kind");
        this.a = str;
        this.b = xw1Var;
    }

    private final Void b() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.fc2
    public String a() {
        return this.a;
    }

    @Override // defpackage.fc2
    public int d() {
        return 0;
    }

    @Override // defpackage.fc2
    public String e(int i) {
        b();
        throw new u41();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yw1)) {
            return false;
        }
        yw1 yw1Var = (yw1) obj;
        return v11.a(a(), yw1Var.a()) && v11.a(c(), yw1Var.c());
    }

    @Override // defpackage.fc2
    public fc2 f(int i) {
        b();
        throw new u41();
    }

    @Override // defpackage.fc2
    public boolean g(int i) {
        b();
        throw new u41();
    }

    @Override // defpackage.fc2
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public xw1 c() {
        return this.b;
    }

    public int hashCode() {
        return a().hashCode() + (c().hashCode() * 31);
    }

    public String toString() {
        return "PrimitiveDescriptor(" + a() + ')';
    }
}
