package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ld2 {
    public w81 b(Class cls) {
        return new z00(cls);
    }

    public z81 c(Class cls, String str) {
        return new o02(cls, str);
    }

    public String g(mw0 mw0Var) {
        String obj = mw0Var.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    public String h(x91 x91Var) {
        return g(x91Var);
    }

    public a91 a(nw0 nw0Var) {
        return nw0Var;
    }

    public f91 d(d72 d72Var) {
        return d72Var;
    }

    public g91 e(f72 f72Var) {
        return f72Var;
    }

    public h91 f(h72 h72Var) {
        return h72Var;
    }
}
