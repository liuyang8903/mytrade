package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class un0 {
    private static final sn0 a = new tn0();
    private static final sn0 b = c();

    static sn0 a() {
        sn0 sn0Var = b;
        if (sn0Var != null) {
            return sn0Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static sn0 b() {
        return a;
    }

    private static sn0 c() {
        if (q72.d) {
            return null;
        }
        try {
            return (sn0) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
