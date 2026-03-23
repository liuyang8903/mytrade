package defpackage;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class nj2 extends mj2 {
    public static final String h0(String str, int i) {
        v11.e(str, "<this>");
        if (i >= 0) {
            String substring = str.substring(z22.c(i, str.length()));
            v11.d(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    public static char i0(CharSequence charSequence) {
        v11.e(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(lj2.G(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static String j0(String str, int i) {
        v11.e(str, "<this>");
        if (i >= 0) {
            String substring = str.substring(0, z22.c(i, str.length()));
            v11.d(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }
}
