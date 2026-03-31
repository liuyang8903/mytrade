package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class t64 {
    private static final r64 a = new s64();
    private static final r64 b;

    static {
        r64 r64Var = null;
        try {
            r64Var = (r64) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = r64Var;
    }

    static r64 a() {
        r64 r64Var = b;
        if (r64Var != null) {
            return r64Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static r64 b() {
        return a;
    }
}
