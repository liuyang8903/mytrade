package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ru extends f30 {
    private final String f;
    private final String g;
    private final af2 h;

    public ru(String str, String str2, af2 af2Var) {
        k61.e(str, "login");
        k61.e(str2, "password");
        k61.e(af2Var, "callback");
        this.f = str;
        this.g = str2;
        this.h = af2Var;
    }

    public final af2 a() {
        return this.h;
    }

    public final String b() {
        return this.f;
    }

    public final String c() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ru)) {
            return false;
        }
        ru ruVar = (ru) obj;
        return k61.a(this.f, ruVar.f) && k61.a(this.g, ruVar.g) && k61.a(this.h, ruVar.h);
    }

    public int hashCode() {
        return (((this.f.hashCode() * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "ChatLoginCommand(login=" + this.f + ", password=" + this.g + ", callback=" + this.h + ")";
    }
}
