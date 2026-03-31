package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class wk2 extends f30 {
    private final String f;
    private final af2 g;

    public wk2(String str, af2 af2Var) {
        k61.e(str, "keyword");
        k61.e(af2Var, "callback");
        this.f = str;
        this.g = af2Var;
    }

    public final af2 a() {
        return this.g;
    }

    public final String b() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk2)) {
            return false;
        }
        wk2 wk2Var = (wk2) obj;
        return k61.a(this.f, wk2Var.f) && k61.a(this.g, wk2Var.g);
    }

    public int hashCode() {
        return (this.f.hashCode() * 31) + this.g.hashCode();
    }

    public String toString() {
        return "SearchFriendsCommand(keyword=" + this.f + ", callback=" + this.g + ")";
    }
}
