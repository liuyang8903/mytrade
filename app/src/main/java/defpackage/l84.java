package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class l84 {
    private static final k84 a;
    private static final k84 b;

    static {
        k84 k84Var = null;
        try {
            k84Var = (k84) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = k84Var;
        b = new k84();
    }

    static k84 a() {
        return a;
    }

    static k84 b() {
        return b;
    }
}
