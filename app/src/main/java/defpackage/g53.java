package defpackage;

import android.text.TextUtils;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class g53 {
    private static String a(String str, String str2, int i) {
        if (i >= str.length()) {
            return str2;
        }
        char charAt = str.charAt(i);
        if (!Character.isHighSurrogate(charAt) || i + 1 >= str.length()) {
            return str2 + charAt;
        }
        return str2 + str.substring(i, i + 2);
    }

    public static String b(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "??";
        } else {
            str2 = a(str, "", 0);
            int indexOf = str.indexOf(32);
            if (indexOf > 0) {
                str2 = a(str, str2, indexOf + 1);
            }
        }
        return str2.toUpperCase(Locale.ROOT);
    }
}
