package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class yj {
    public static String a(String str) {
        int indexOf = str.indexOf(":");
        if (indexOf <= 0) {
            return str.equalsIgnoreCase("Hosting Server") ? "Hosting Server" : "";
        }
        String trim = str.substring(0, indexOf).trim();
        return (i82.d(trim) && "MQL5 Storage".equalsIgnoreCase(str.substring(indexOf + 1).trim())) ? "MQL5 Storage" : trim;
    }
}
