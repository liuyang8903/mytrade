package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class dz extends f30 {
    private final String f;
    private final String g;
    private final af2 h;

    public dz(String str, String str2, af2 af2Var) {
        k61.e(str, "login");
        k61.e(str2, "email");
        k61.e(af2Var, "callback");
        this.f = str;
        this.g = str2;
        this.h = af2Var;
    }

    public final af2 a() {
        return this.h;
    }

    public final String b() {
        return this.g;
    }

    public final String c() {
        return this.f;
    }
}
