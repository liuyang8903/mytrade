package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class lj2 extends jj2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements vb2 {
        final /* synthetic */ CharSequence a;

        public a(CharSequence charSequence) {
            this.a = charSequence;
        }

        @Override // defpackage.vb2
        public Iterator iterator() {
            return new z61(this.a);
        }
    }

    public static final boolean D(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        v11.e(charSequence, "<this>");
        v11.e(charSequence2, "other");
        return charSequence2 instanceof String ? M(charSequence, (String) charSequence2, 0, z, 2, null) >= 0 : K(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0;
    }

    public static /* synthetic */ boolean E(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return D(charSequence, charSequence2, z);
    }

    private static final it1 F(CharSequence charSequence, Collection collection, int i, boolean z, boolean z2) {
        CharSequence charSequence2;
        Object obj;
        boolean z3;
        Object obj2;
        if (!z && collection.size() == 1) {
            String str = (String) j10.f0(collection);
            int M = !z2 ? M(charSequence, str, i, false, 4, null) : Q(charSequence, str, i, false, 4, null);
            if (M < 0) {
                return null;
            }
            return ms2.a(Integer.valueOf(M), str);
        }
        CharSequence charSequence3 = charSequence;
        r11 t11Var = !z2 ? new t11(z22.a(i, 0), charSequence3.length()) : z22.h(z22.c(i, G(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int i2 = t11Var.i();
            int k = t11Var.k();
            int l = t11Var.l();
            if ((l > 0 && i2 <= k) || (l < 0 && k <= i2)) {
                int i3 = i2;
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
                        if (jj2.t(str2, 0, (String) charSequence3, i3, str2.length(), z3)) {
                            break;
                        }
                        z = z3;
                    }
                    String str3 = (String) obj2;
                    if (str3 == null) {
                        if (i3 == k) {
                            break;
                        }
                        i3 += l;
                        z = z3;
                    } else {
                        return ms2.a(Integer.valueOf(i3), str3);
                    }
                }
            }
        } else {
            boolean z4 = z;
            int i4 = t11Var.i();
            int k2 = t11Var.k();
            int l2 = t11Var.l();
            if ((l2 > 0 && i4 <= k2) || (l2 < 0 && k2 <= i4)) {
                int i5 = i4;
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
                        if (W(str4, 0, charSequence2, i5, str4.length(), z5)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) obj;
                    if (str5 == null) {
                        if (i5 == k2) {
                            break;
                        }
                        i5 += l2;
                        charSequence3 = charSequence2;
                    } else {
                        return ms2.a(Integer.valueOf(i5), str5);
                    }
                }
            }
        }
        return null;
    }

    public static final int G(CharSequence charSequence) {
        v11.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int H(CharSequence charSequence, char c, int i, boolean z) {
        v11.e(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? N(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static final int I(CharSequence charSequence, String str, int i, boolean z) {
        v11.e(charSequence, "<this>");
        v11.e(str, "string");
        return (z || !(charSequence instanceof String)) ? K(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    private static final int J(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        r11 t11Var = !z2 ? new t11(z22.a(i, 0), z22.c(i2, charSequence.length())) : z22.h(z22.c(i, G(charSequence)), z22.a(i2, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int i3 = t11Var.i();
            int k = t11Var.k();
            int l = t11Var.l();
            if ((l <= 0 || i3 > k) && (l >= 0 || k > i3)) {
                return -1;
            }
            int i4 = i3;
            while (true) {
                String str = (String) charSequence2;
                boolean z3 = z;
                if (jj2.t(str, 0, (String) charSequence, i4, str.length(), z3)) {
                    return i4;
                }
                if (i4 == k) {
                    return -1;
                }
                i4 += l;
                z = z3;
            }
        } else {
            boolean z4 = z;
            int i5 = t11Var.i();
            int k2 = t11Var.k();
            int l2 = t11Var.l();
            if ((l2 <= 0 || i5 > k2) && (l2 >= 0 || k2 > i5)) {
                return -1;
            }
            int i6 = i5;
            while (true) {
                boolean z5 = z4;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z4 = z5;
                if (W(charSequence4, 0, charSequence3, i6, charSequence2.length(), z5)) {
                    return i6;
                }
                if (i6 == k2) {
                    return -1;
                }
                i6 += l2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    static /* synthetic */ int K(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return J(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ int L(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return H(charSequence, c, i, z);
    }

    public static /* synthetic */ int M(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return I(charSequence, str, i, z);
    }

    public static final int N(CharSequence charSequence, char[] cArr, int i, boolean z) {
        v11.e(charSequence, "<this>");
        v11.e(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(i8.R(cArr), i);
        }
        int a2 = z22.a(i, 0);
        int G = G(charSequence);
        if (a2 > G) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(a2);
            for (char c : cArr) {
                if (zk.d(c, charAt, z)) {
                    return a2;
                }
            }
            if (a2 == G) {
                return -1;
            }
            a2++;
        }
    }

    public static boolean O(CharSequence charSequence) {
        v11.e(charSequence, "<this>");
        for (int i = 0; i < charSequence.length(); i++) {
            if (!yk.c(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final int P(CharSequence charSequence, String str, int i, boolean z) {
        v11.e(charSequence, "<this>");
        v11.e(str, "string");
        return (z || !(charSequence instanceof String)) ? J(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    public static /* synthetic */ int Q(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = G(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return P(charSequence, str, i, z);
    }

    public static final vb2 R(CharSequence charSequence) {
        v11.e(charSequence, "<this>");
        return new a(charSequence);
    }

    public static final List S(CharSequence charSequence) {
        v11.e(charSequence, "<this>");
        return wb2.r(R(charSequence));
    }

    private static final vb2 T(CharSequence charSequence, String[] strArr, int i, final boolean z, int i2) {
        X(i2);
        final List e = i8.e(strArr);
        return new kc0(charSequence, i, i2, new zr0() { // from class: kj2
            @Override // defpackage.zr0
            public final Object r(Object obj, Object obj2) {
                it1 V;
                V = lj2.V(e, z, (CharSequence) obj, ((Integer) obj2).intValue());
                return V;
            }
        });
    }

    static /* synthetic */ vb2 U(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return T(charSequence, strArr, i, z, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final it1 V(List list, boolean z, CharSequence charSequence, int i) {
        v11.e(charSequence, "$this$DelimitedRangesSequence");
        it1 F = F(charSequence, list, i, z, false);
        if (F != null) {
            return ms2.a(F.c(), Integer.valueOf(((String) F.d()).length()));
        }
        return null;
    }

    public static final boolean W(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        v11.e(charSequence, "<this>");
        v11.e(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!zk.d(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static final void X(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
    }

    public static final List Y(CharSequence charSequence, String[] strArr, boolean z, int i) {
        v11.e(charSequence, "<this>");
        v11.e(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return Z(charSequence, str, z, i);
            }
        }
        Iterable g = wb2.g(U(charSequence, strArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(j10.q(g, 10));
        Iterator it = g.iterator();
        while (it.hasNext()) {
            arrayList.add(b0(charSequence, (t11) it.next()));
        }
        return arrayList;
    }

    private static final List Z(CharSequence charSequence, String str, boolean z, int i) {
        X(i);
        int i2 = 0;
        int I = I(charSequence, str, 0, z);
        if (I == -1 || i == 1) {
            return j10.d(charSequence.toString());
        }
        boolean z2 = i > 0;
        ArrayList arrayList = new ArrayList(z2 ? z22.c(i, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(i2, I).toString());
            i2 = str.length() + I;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            I = I(charSequence, str, i2, z);
        } while (I != -1);
        arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List a0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return Y(charSequence, strArr, z, i);
    }

    public static final String b0(CharSequence charSequence, t11 t11Var) {
        v11.e(charSequence, "<this>");
        v11.e(t11Var, "range");
        return charSequence.subSequence(t11Var.f().intValue(), t11Var.h().intValue() + 1).toString();
    }

    public static final String c0(String str, char c, String str2) {
        v11.e(str, "<this>");
        v11.e(str2, "missingDelimiterValue");
        int L = L(str, c, 0, false, 6, null);
        if (L == -1) {
            return str2;
        }
        String substring = str.substring(L + 1, str.length());
        v11.d(substring, "substring(...)");
        return substring;
    }

    public static final String d0(String str, String str2, String str3) {
        v11.e(str, "<this>");
        v11.e(str2, "delimiter");
        v11.e(str3, "missingDelimiterValue");
        int M = M(str, str2, 0, false, 6, null);
        if (M == -1) {
            return str3;
        }
        String substring = str.substring(M + str2.length(), str.length());
        v11.d(substring, "substring(...)");
        return substring;
    }

    public static /* synthetic */ String e0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return c0(str, c, str2);
    }

    public static /* synthetic */ String f0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return d0(str, str2, str3);
    }

    public static CharSequence g0(CharSequence charSequence) {
        v11.e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean c = yk.c(charSequence.charAt(!z ? i : length));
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
