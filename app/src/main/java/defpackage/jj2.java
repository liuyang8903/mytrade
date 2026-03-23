package defpackage;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class jj2 extends ij2 {
    public static /* synthetic */ boolean A(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return y(str, str2, i, z);
    }

    public static /* synthetic */ boolean B(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return z(str, str2, z);
    }

    public static String o(byte[] bArr) {
        v11.e(bArr, "<this>");
        return new String(bArr, al.b);
    }

    public static final boolean p(String str, String str2, boolean z) {
        v11.e(str, "<this>");
        v11.e(str2, "suffix");
        return !z ? str.endsWith(str2) : t(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean q(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return p(str, str2, z);
    }

    public static boolean r(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean s(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return r(str, str2, z);
    }

    public static final boolean t(String str, int i, String str2, int i2, int i3, boolean z) {
        v11.e(str, "<this>");
        v11.e(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static final String u(String str, char c, char c2, boolean z) {
        v11.e(str, "<this>");
        if (!z) {
            String replace = str.replace(c, c2);
            v11.d(replace, "replace(...)");
            return replace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (zk.d(charAt, c, z)) {
                charAt = c2;
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static final String v(String str, String str2, String str3, boolean z) {
        v11.e(str, "<this>");
        v11.e(str2, "oldValue");
        v11.e(str3, "newValue");
        int i = 0;
        int I = lj2.I(str, str2, 0, z);
        if (I < 0) {
            return str;
        }
        int length = str2.length();
        int a = z22.a(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, I);
            sb.append(str3);
            i = I + length;
            if (I >= str.length()) {
                break;
            }
            I = lj2.I(str, str2, I + a, z);
        } while (I > 0);
        sb.append((CharSequence) str, i, str.length());
        String sb2 = sb.toString();
        v11.d(sb2, "toString(...)");
        return sb2;
    }

    public static /* synthetic */ String w(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return u(str, c, c2, z);
    }

    public static /* synthetic */ String x(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return v(str, str2, str3, z);
    }

    public static final boolean y(String str, String str2, int i, boolean z) {
        v11.e(str, "<this>");
        v11.e(str2, "prefix");
        return !z ? str.startsWith(str2, i) : t(str, i, str2, 0, str2.length(), z);
    }

    public static final boolean z(String str, String str2, boolean z) {
        v11.e(str, "<this>");
        v11.e(str2, "prefix");
        return !z ? str.startsWith(str2) : t(str, 0, str2, 0, str2.length(), z);
    }
}
