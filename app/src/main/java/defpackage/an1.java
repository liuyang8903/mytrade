package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class an1 {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        if (str.contains("uid=")) {
            String[] split = str.split("uid=");
            if (split.length == 2) {
                String trim = split[0].trim();
                if (bn1.a(trim)) {
                    return trim;
                }
            }
        }
        return str;
    }
}
