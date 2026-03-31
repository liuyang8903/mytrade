package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class to1 {
    private static final sw2 a = new sw2("NO_OWNER");
    private static final sw2 b = new sw2("ALREADY_LOCKED_BY_OWNER");

    public static final no1 a(boolean z) {
        return new so1(z);
    }

    public static /* synthetic */ no1 b(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return a(z);
    }
}
