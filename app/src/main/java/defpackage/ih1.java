package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class ih1 {
    private static final gh1 a = c();
    private static final gh1 b = new hh1();

    static gh1 a() {
        return a;
    }

    static gh1 b() {
        return b;
    }

    private static gh1 c() {
        if (q72.d) {
            return null;
        }
        try {
            return (gh1) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
