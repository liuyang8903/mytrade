package defpackage;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class hv2 extends gv2 {
    public static final String A(String str, char c, char c2, boolean z) {
        k61.e(str, "<this>");
        if (!z) {
            String replace = str.replace(c, c2);
            k61.d(replace, "replace(...)");
            return replace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (rl.d(charAt, c, z)) {
                charAt = c2;
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static final String B(String str, String str2, String str3, boolean z) {
        k61.e(str, "<this>");
        k61.e(str2, "oldValue");
        k61.e(str3, "newValue");
        int i = 0;
        int Q = jv2.Q(str, str2, 0, z);
        if (Q < 0) {
            return str;
        }
        int length = str2.length();
        int a = jc2.a(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, Q);
            sb.append(str3);
            i = Q + length;
            if (Q >= str.length()) {
                break;
            }
            Q = jv2.Q(str, str2, Q + a, z);
        } while (Q > 0);
        sb.append((CharSequence) str, i, str.length());
        String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        return sb2;
    }

    public static /* synthetic */ String C(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return A(str, c, c2, z);
    }

    public static /* synthetic */ String D(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return B(str, str2, str3, z);
    }

    public static final boolean E(String str, String str2, int i, boolean z) {
        k61.e(str, "<this>");
        k61.e(str2, "prefix");
        return !z ? str.startsWith(str2, i) : z(str, i, str2, 0, str2.length(), z);
    }

    public static final boolean F(String str, String str2, boolean z) {
        k61.e(str, "<this>");
        k61.e(str2, "prefix");
        return !z ? str.startsWith(str2) : z(str, 0, str2, 0, str2.length(), z);
    }

    public static /* synthetic */ boolean G(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return E(str, str2, i, z);
    }

    public static /* synthetic */ boolean H(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return F(str, str2, z);
    }

    public static String s(char[] cArr) {
        k61.e(cArr, "<this>");
        return new String(cArr);
    }

    public static String t(char[] cArr, int i, int i2) {
        k61.e(cArr, "<this>");
        l.Companion.a(i, i2, cArr.length);
        return new String(cArr, i, i2 - i);
    }

    public static String u(byte[] bArr) {
        k61.e(bArr, "<this>");
        return new String(bArr, sl.b);
    }

    public static boolean v(String str, String str2, boolean z) {
        k61.e(str, "<this>");
        k61.e(str2, "suffix");
        return !z ? str.endsWith(str2) : z(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean w(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return v(str, str2, z);
    }

    public static boolean x(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean y(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return x(str, str2, z);
    }

    public static final boolean z(String str, int i, String str2, int i2, int i3, boolean z) {
        k61.e(str, "<this>");
        k61.e(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }
}
