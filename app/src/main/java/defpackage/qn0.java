package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class qn0 {
    static final Class a = c();

    public static rn0 a() {
        rn0 b = b("getEmptyRegistry");
        return b != null ? b : rn0.c;
    }

    private static final rn0 b(String str) {
        Class cls = a;
        if (cls == null) {
            return null;
        }
        try {
            return (rn0) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    static Class c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
