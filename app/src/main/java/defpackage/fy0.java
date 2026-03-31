package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fy0 extends f30 {
    private final String f;
    private final String g;
    private final String h;
    private final af2 i;

    public fy0(String str, String str2, String str3, af2 af2Var) {
        k61.e(str, "login");
        k61.e(str2, "email");
        k61.e(str3, "accessToken");
        k61.e(af2Var, "callback");
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = af2Var;
    }

    public final String a() {
        return this.h;
    }

    public final af2 b() {
        return this.i;
    }

    public final String c() {
        return this.g;
    }

    public final String d() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fy0)) {
            return false;
        }
        fy0 fy0Var = (fy0) obj;
        return k61.a(this.f, fy0Var.f) && k61.a(this.g, fy0Var.g) && k61.a(this.h, fy0Var.h) && k61.a(this.i, fy0Var.i);
    }

    public int hashCode() {
        return (((((this.f.hashCode() * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode();
    }

    public String toString() {
        return "GoogleRegisterCommand(login=" + this.f + ", email=" + this.g + ", accessToken=" + this.h + ", callback=" + this.i + ")";
    }
}
