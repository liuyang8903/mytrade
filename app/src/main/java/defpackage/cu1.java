package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class cu1 {
    private static final au1 a = c();
    private static final au1 b = new bu1();

    static au1 a() {
        return a;
    }

    static au1 b() {
        return b;
    }

    private static au1 c() {
        if (q72.d) {
            return null;
        }
        try {
            return (au1) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
