package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class o02 implements y00 {
    private final Class a;
    private final String b;

    public o02(Class cls, String str) {
        k61.e(cls, "jClass");
        k61.e(str, "moduleName");
        this.a = cls;
        this.b = str;
    }

    @Override // defpackage.y00
    public Class d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof o02) && k61.a(d(), ((o02) obj).d());
    }

    public int hashCode() {
        return d().hashCode();
    }

    public String toString() {
        return d().toString() + " (Kotlin reflection is not available)";
    }
}
