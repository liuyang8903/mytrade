package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class s32 {
    private static final t32 a;
    private static final c41[] b;

    static {
        t32 t32Var = null;
        try {
            t32Var = (t32) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (t32Var == null) {
            t32Var = new t32();
        }
        a = t32Var;
        b = new c41[0];
    }

    public static e41 a(ls0 ls0Var) {
        return a.a(ls0Var);
    }

    public static c41 b(Class cls) {
        return a.b(cls);
    }

    public static d41 c(Class cls) {
        return a.c(cls, "");
    }

    public static j41 d(yx1 yx1Var) {
        return a.d(yx1Var);
    }

    public static k41 e(ay1 ay1Var) {
        return a.e(ay1Var);
    }

    public static String f(ks0 ks0Var) {
        return a.f(ks0Var);
    }

    public static String g(z41 z41Var) {
        return a.g(z41Var);
    }
}
