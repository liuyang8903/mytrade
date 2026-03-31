package defpackage;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class lv2 extends kv2 {
    public static final String w0(String str, int i) {
        k61.e(str, "<this>");
        if (i >= 0) {
            String substring = str.substring(jc2.c(i, str.length()));
            k61.d(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    public static char x0(CharSequence charSequence) {
        k61.e(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(jv2.O(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static String y0(String str, int i) {
        k61.e(str, "<this>");
        if (i >= 0) {
            String substring = str.substring(0, jc2.c(i, str.length()));
            k61.d(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }
}
