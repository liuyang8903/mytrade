package defpackage;

import android.text.TextUtils;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class o9 {
    public static String a(String str, String str2, String str3) {
        String a = yj.a(str);
        String b = b(str);
        if (!i82.b(a)) {
            str2 = b;
        } else if (TextUtils.isEmpty(str2)) {
            str2 = !TextUtils.isEmpty(str3) ? str3 : "Chat";
        }
        if (str2 == null) {
            return "Unknown";
        }
        if (str2.length() < 32) {
            return str2;
        }
        return str2.substring(0, 29) + "...";
    }

    private static String b(String str) {
        if (str != null) {
            return str.substring(str.indexOf(":") + 1).trim();
        }
        return null;
    }
}
