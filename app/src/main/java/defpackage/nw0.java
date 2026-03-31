package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class nw0 extends vi implements mw0, a91 {
    private final int t;
    private final int u;

    public nw0(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.t = i;
        this.u = i2 >> 1;
    }

    @Override // defpackage.vi
    protected v81 c() {
        return kd2.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nw0) {
            nw0 nw0Var = (nw0) obj;
            return f().equals(nw0Var.f()) && j().equals(nw0Var.j()) && this.u == nw0Var.u && this.t == nw0Var.t && k61.a(e(), nw0Var.e()) && k61.a(g(), nw0Var.g());
        }
        if (obj instanceof a91) {
            return obj.equals(a());
        }
        return false;
    }

    @Override // defpackage.mw0
    public int getArity() {
        return this.t;
    }

    public int hashCode() {
        return (((g() == null ? 0 : g().hashCode() * 31) + f().hashCode()) * 31) + j().hashCode();
    }

    public String toString() {
        v81 a = a();
        if (a != this) {
            return a.toString();
        }
        if ("<init>".equals(f())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + f() + " (Kotlin reflection is not available)";
    }
}
