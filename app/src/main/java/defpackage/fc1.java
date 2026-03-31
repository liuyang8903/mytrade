package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class fc1 {
    private static final dc1 a = c();
    private static final dc1 b = new ec1();

    static dc1 a() {
        return a;
    }

    static dc1 b() {
        return b;
    }

    private static dc1 c() {
        if (q72.d) {
            return null;
        }
        try {
            return (dc1) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
