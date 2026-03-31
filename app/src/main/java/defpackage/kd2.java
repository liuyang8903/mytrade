package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class kd2 {
    private static final ld2 a;
    private static final w81[] b;

    static {
        ld2 ld2Var = null;
        try {
            ld2Var = (ld2) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (ld2Var == null) {
            ld2Var = new ld2();
        }
        a = ld2Var;
        b = new w81[0];
    }

    public static a91 a(nw0 nw0Var) {
        return a.a(nw0Var);
    }

    public static w81 b(Class cls) {
        return a.b(cls);
    }

    public static z81 c(Class cls) {
        return a.c(cls, "");
    }

    public static f91 d(d72 d72Var) {
        return a.d(d72Var);
    }

    public static g91 e(f72 f72Var) {
        return a.e(f72Var);
    }

    public static h91 f(h72 h72Var) {
        return a.f(h72Var);
    }

    public static String g(mw0 mw0Var) {
        return a.g(mw0Var);
    }

    public static String h(x91 x91Var) {
        return a.h(x91Var);
    }
}
