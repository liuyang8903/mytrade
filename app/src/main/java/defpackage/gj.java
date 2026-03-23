package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class gj {
    public static String a(String str) {
        int indexOf = str.indexOf(":");
        if (indexOf <= 0) {
            return str.equalsIgnoreCase("Hosting Server") ? "Hosting Server" : "";
        }
        String trim = str.substring(0, indexOf).trim();
        return (xy1.d(trim) && "MQL5 Storage".equalsIgnoreCase(str.substring(indexOf + 1).trim())) ? "MQL5 Storage" : trim;
    }
}
