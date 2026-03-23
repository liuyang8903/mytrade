package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a11 {
    private static final String a;

    static {
        String i = e91.i("InputMerger");
        v11.d(i, "tagWithPrefix(\"InputMerger\")");
        a = i;
    }

    public static final y01 a(String str) {
        v11.e(str, "className");
        try {
            Object newInstance = Class.forName(str).getDeclaredConstructor(null).newInstance(null);
            v11.c(newInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (y01) newInstance;
        } catch (Exception e) {
            e91.e().d(a, "Trouble instantiating " + str, e);
            return null;
        }
    }
}
