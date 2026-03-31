package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class v84 {
    private static final u84 a;
    private static final u84 b;

    static {
        u84 u84Var = null;
        try {
            u84Var = (u84) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = u84Var;
        b = new u84();
    }

    static u84 a() {
        return a;
    }

    static u84 b() {
        return b;
    }
}
