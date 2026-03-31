package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ay0 extends f30 {
    private final String f;
    private final String g;
    private final af2 h;

    public ay0(String str, String str2, af2 af2Var) {
        k61.e(str, "email");
        k61.e(str2, "accessToken");
        k61.e(af2Var, "callback");
        this.f = str;
        this.g = str2;
        this.h = af2Var;
    }

    public final String a() {
        return this.g;
    }

    public final af2 b() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay0)) {
            return false;
        }
        ay0 ay0Var = (ay0) obj;
        return k61.a(this.f, ay0Var.f) && k61.a(this.g, ay0Var.g) && k61.a(this.h, ay0Var.h);
    }

    public int hashCode() {
        return (((this.f.hashCode() * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "GoogleLoginCommand(email=" + this.f + ", accessToken=" + this.g + ", callback=" + this.h + ")";
    }
}
