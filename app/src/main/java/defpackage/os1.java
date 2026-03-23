package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class os1 implements f00 {
    private final Class a;
    private final String b;

    public os1(Class cls, String str) {
        v11.e(cls, "jClass");
        v11.e(str, "moduleName");
        this.a = cls;
        this.b = str;
    }

    @Override // defpackage.f00
    public Class d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof os1) && v11.a(d(), ((os1) obj).d());
    }

    public int hashCode() {
        return d().hashCode();
    }

    public String toString() {
        return d() + " (Kotlin reflection is not available)";
    }
}
