package defpackage;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class bn1 {
    private static final Pattern a = Pattern.compile("^[0-9a-fA-F]{8}$");

    public static boolean a(String str) {
        if (str == null) {
            return false;
        }
        return a.matcher(str).find();
    }
}
