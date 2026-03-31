package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class p4 {
    private static boolean a;
    private static final Class b = a("libcore.io.Memory");
    private static final boolean c;

    static {
        c = (a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class b() {
        return b;
    }

    static boolean c() {
        if (a) {
            return true;
        }
        return (b == null || c) ? false : true;
    }
}
