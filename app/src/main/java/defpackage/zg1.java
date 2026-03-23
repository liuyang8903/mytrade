package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class zg1 {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        if (str.contains("uid=")) {
            String[] split = str.split("uid=");
            if (split.length == 2) {
                String trim = split[0].trim();
                if (ah1.a(trim)) {
                    return trim;
                }
            }
        }
        return str;
    }
}
