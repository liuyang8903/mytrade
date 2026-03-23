package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class t32 {
    public c41 b(Class cls) {
        return new g00(cls);
    }

    public d41 c(Class cls, String str) {
        return new os1(cls, str);
    }

    public String f(ks0 ks0Var) {
        String obj = ks0Var.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    public String g(z41 z41Var) {
        return f(z41Var);
    }

    public e41 a(ls0 ls0Var) {
        return ls0Var;
    }

    public j41 d(yx1 yx1Var) {
        return yx1Var;
    }

    public k41 e(ay1 ay1Var) {
        return ay1Var;
    }
}
