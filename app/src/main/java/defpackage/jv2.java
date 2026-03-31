package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class jv2 extends hv2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements um2 {
        final /* synthetic */ CharSequence a;

        public a(CharSequence charSequence) {
            this.a = charSequence;
        }

        @Override // defpackage.um2
        public Iterator iterator() {
            return new yb1(this.a);
        }
    }

    public static final boolean J(CharSequence charSequence, char c, boolean z) {
        k61.e(charSequence, "<this>");
        return T(charSequence, c, 0, z, 2, null) >= 0;
    }

    public static final boolean K(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        k61.e(charSequence, "<this>");
        k61.e(charSequence2, "other");
        return charSequence2 instanceof String ? U(charSequence, (String) charSequence2, 0, z, 2, null) >= 0 : S(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0;
    }

    public static /* synthetic */ boolean L(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return J(charSequence, c, z);
    }

    public static /* synthetic */ boolean M(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return K(charSequence, charSequence2, z);
    }

    private static final i12 N(CharSequence charSequence, Collection collection, int i, boolean z, boolean z2) {
        CharSequence charSequence2;
        Object obj;
        boolean z3;
        Object obj2;
        if (!z && collection.size() == 1) {
            String str = (String) j20.l0(collection);
            int U = !z2 ? U(charSequence, str, i, false, 4, null) : a0(charSequence, str, i, false, 4, null);
            if (U < 0) {
                return null;
            }
            return f53.a(Integer.valueOf(U), str);
        }
        CharSequence charSequence3 = charSequence;
        c61 e61Var = !z2 ? new e61(jc2.a(i, 0), charSequence3.length()) : jc2.i(jc2.c(i, O(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int h = e61Var.h();
            int i2 = e61Var.i();
            int k = e61Var.k();
            if ((k > 0 && h <= i2) || (k < 0 && i2 <= h)) {
                int i3 = h;
                while (true) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z3 = z;
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        String str2 = (String) obj2;
                        z3 = z;
                        if (hv2.z(str2, 0, (String) charSequence3, i3, str2.length(), z3)) {
                            break;
                        }
                        z = z3;
                    }
                    String str3 = (String) obj2;
                    if (str3 == null) {
                        if (i3 == i2) {
                            break;
                        }
                        i3 += k;
                        z = z3;
                    } else {
                        return f53.a(Integer.valueOf(i3), str3);
                    }
                }
            }
        } else {
            boolean z4 = z;
            int h2 = e61Var.h();
            int i4 = e61Var.i();
            int k2 = e61Var.k();
            if ((k2 > 0 && h2 <= i4) || (k2 < 0 && i4 <= h2)) {
                int i5 = h2;
                while (true) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        String str4 = (String) obj;
                        boolean z5 = z4;
                        charSequence2 = charSequence3;
                        z4 = z5;
                        if (h0(str4, 0, charSequence2, i5, str4.length(), z5)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) obj;
                    if (str5 == null) {
                        if (i5 == i4) {
                            break;
                        }
                        i5 += k2;
                        charSequence3 = charSequence2;
                    } else {
                        return f53.a(Integer.valueOf(i5), str5);
                    }
                }
            }
        }
        return null;
    }

    public static final int O(CharSequence charSequence) {
        k61.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int P(CharSequence charSequence, char c, int i, boolean z) {
        k61.e(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? V(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static final int Q(CharSequence charSequence, String str, int i, boolean z) {
        k61.e(charSequence, "<this>");
        k61.e(str, "string");
        return (z || !(charSequence instanceof String)) ? S(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    private static final int R(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        c61 e61Var = !z2 ? new e61(jc2.a(i, 0), jc2.c(i2, charSequence.length())) : jc2.i(jc2.c(i, O(charSequence)), jc2.a(i2, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int h = e61Var.h();
            int i3 = e61Var.i();
            int k = e61Var.k();
            if ((k <= 0 || h > i3) && (k >= 0 || i3 > h)) {
                return -1;
            }
            int i4 = h;
            while (true) {
                String str = (String) charSequence2;
                boolean z3 = z;
                if (hv2.z(str, 0, (String) charSequence, i4, str.length(), z3)) {
                    return i4;
                }
                if (i4 == i3) {
                    return -1;
                }
                i4 += k;
                z = z3;
            }
        } else {
            boolean z4 = z;
            int h2 = e61Var.h();
            int i5 = e61Var.i();
            int k2 = e61Var.k();
            if ((k2 <= 0 || h2 > i5) && (k2 >= 0 || i5 > h2)) {
                return -1;
            }
            int i6 = h2;
            while (true) {
                boolean z5 = z4;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z4 = z5;
                if (h0(charSequence4, 0, charSequence3, i6, charSequence2.length(), z5)) {
                    return i6;
                }
                if (i6 == i5) {
                    return -1;
                }
                i6 += k2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    static /* synthetic */ int S(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        return R(charSequence, charSequence2, i, i2, z, z2);
    }

    public static /* synthetic */ int T(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return P(charSequence, c, i, z);
    }

    public static /* synthetic */ int U(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return Q(charSequence, str, i, z);
    }

    public static final int V(CharSequence charSequence, char[] cArr, int i, boolean z) {
        k61.e(charSequence, "<this>");
        k61.e(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(f8.b0(cArr), i);
        }
        int a2 = jc2.a(i, 0);
        int O = O(charSequence);
        if (a2 > O) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(a2);
            for (char c : cArr) {
                if (rl.d(c, charAt, z)) {
                    return a2;
                }
            }
            if (a2 == O) {
                return -1;
            }
            a2++;
        }
    }

    public static boolean W(CharSequence charSequence) {
        k61.e(charSequence, "<this>");
        for (int i = 0; i < charSequence.length(); i++) {
            if (!ql.c(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final int X(CharSequence charSequence, char c, int i, boolean z) {
        k61.e(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? b0(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static final int Y(CharSequence charSequence, String str, int i, boolean z) {
        k61.e(charSequence, "<this>");
        k61.e(str, "string");
        return (z || !(charSequence instanceof String)) ? R(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    public static /* synthetic */ int Z(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = O(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return X(charSequence, c, i, z);
    }

    public static /* synthetic */ int a0(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = O(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return Y(charSequence, str, i, z);
    }

    public static final int b0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        k61.e(charSequence, "<this>");
        k61.e(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(f8.b0(cArr), i);
        }
        for (int c = jc2.c(i, O(charSequence)); -1 < c; c--) {
            char charAt = charSequence.charAt(c);
            for (char c2 : cArr) {
                if (rl.d(c2, charAt, z)) {
                    return c;
                }
            }
        }
        return -1;
    }

    public static final um2 c0(CharSequence charSequence) {
        k61.e(charSequence, "<this>");
        return new a(charSequence);
    }

    public static List d0(CharSequence charSequence) {
        k61.e(charSequence, "<this>");
        return xm2.w(c0(charSequence));
    }

    private static final um2 e0(CharSequence charSequence, String[] strArr, int i, final boolean z, int i2) {
        j0(i2);
        final List e = f8.e(strArr);
        return new ge0(charSequence, i, i2, new bw0() { // from class: iv2
            @Override // defpackage.bw0
            public final Object invoke(Object obj, Object obj2) {
                i12 g0;
                g0 = jv2.g0(e, z, (CharSequence) obj, ((Integer) obj2).intValue());
                return g0;
            }
        });
    }

    static /* synthetic */ um2 f0(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return e0(charSequence, strArr, i, z, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i12 g0(List list, boolean z, CharSequence charSequence, int i) {
        k61.e(charSequence, "$this$DelimitedRangesSequence");
        i12 N = N(charSequence, list, i, z, false);
        if (N != null) {
            return f53.a(N.c(), Integer.valueOf(((String) N.d()).length()));
        }
        return null;
    }

    public static final boolean h0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        k61.e(charSequence, "<this>");
        k61.e(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!rl.d(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String i0(String str, CharSequence charSequence) {
        k61.e(str, "<this>");
        k61.e(charSequence, "prefix");
        if (!o0(str, charSequence, false, 2, null)) {
            return str;
        }
        String substring = str.substring(charSequence.length());
        k61.d(substring, "substring(...)");
        return substring;
    }

    public static final void j0(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
    }

    public static final List k0(CharSequence charSequence, String[] strArr, boolean z, int i) {
        k61.e(charSequence, "<this>");
        k61.e(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return l0(charSequence, str, z, i);
            }
        }
        Iterable i2 = xm2.i(f0(charSequence, strArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(j20.t(i2, 10));
        Iterator it = i2.iterator();
        while (it.hasNext()) {
            arrayList.add(p0(charSequence, (e61) it.next()));
        }
        return arrayList;
    }

    private static final List l0(CharSequence charSequence, String str, boolean z, int i) {
        j0(i);
        int i2 = 0;
        int Q = Q(charSequence, str, 0, z);
        if (Q == -1 || i == 1) {
            return j20.d(charSequence.toString());
        }
        boolean z2 = i > 0;
        ArrayList arrayList = new ArrayList(z2 ? jc2.c(i, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(i2, Q).toString());
            i2 = str.length() + Q;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            Q = Q(charSequence, str, i2, z);
        } while (Q != -1);
        arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List m0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return k0(charSequence, strArr, z, i);
    }

    public static final boolean n0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        k61.e(charSequence, "<this>");
        k61.e(charSequence2, "prefix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? hv2.H((String) charSequence, (String) charSequence2, false, 2, null) : h0(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean o0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return n0(charSequence, charSequence2, z);
    }

    public static final String p0(CharSequence charSequence, e61 e61Var) {
        k61.e(charSequence, "<this>");
        k61.e(e61Var, "range");
        return charSequence.subSequence(e61Var.a().intValue(), e61Var.f().intValue() + 1).toString();
    }

    public static final String q0(String str, char c, String str2) {
        k61.e(str, "<this>");
        k61.e(str2, "missingDelimiterValue");
        int T = T(str, c, 0, false, 6, null);
        if (T == -1) {
            return str2;
        }
        String substring = str.substring(T + 1, str.length());
        k61.d(substring, "substring(...)");
        return substring;
    }

    public static final String r0(String str, String str2, String str3) {
        k61.e(str, "<this>");
        k61.e(str2, "delimiter");
        k61.e(str3, "missingDelimiterValue");
        int U = U(str, str2, 0, false, 6, null);
        if (U == -1) {
            return str3;
        }
        String substring = str.substring(U + str2.length(), str.length());
        k61.d(substring, "substring(...)");
        return substring;
    }

    public static /* synthetic */ String s0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return q0(str, c, str2);
    }

    public static /* synthetic */ String t0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return r0(str, str2, str3);
    }

    public static String u0(String str, char c, String str2) {
        k61.e(str, "<this>");
        k61.e(str2, "missingDelimiterValue");
        int Z = Z(str, c, 0, false, 6, null);
        if (Z == -1) {
            return str2;
        }
        String substring = str.substring(Z + 1, str.length());
        k61.d(substring, "substring(...)");
        return substring;
    }

    public static CharSequence v0(CharSequence charSequence) {
        k61.e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean c = ql.c(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!c) {
                    break;
                }
                length--;
            } else if (c) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }
}
