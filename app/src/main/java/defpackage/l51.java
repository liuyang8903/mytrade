package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class l51 {
    private static final String a;

    static {
        String i = ge1.i("InputMerger");
        k61.d(i, "tagWithPrefix(...)");
        a = i;
    }

    public static final j51 a(String str) {
        k61.e(str, "className");
        try {
            Object newInstance = Class.forName(str).getDeclaredConstructor(null).newInstance(null);
            k61.c(newInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (j51) newInstance;
        } catch (Exception e) {
            ge1.e().d(a, "Trouble instantiating " + str, e);
            return null;
        }
    }
}
