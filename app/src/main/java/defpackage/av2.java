package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class av2 extends wu2 {
    private static final nv0 e(final String str) {
        return str.length() == 0 ? new nv0() { // from class: xu2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                String f;
                f = av2.f((String) obj);
                return f;
            }
        } : new nv0() { // from class: yu2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                String g;
                g = av2.g(str, (String) obj);
                return g;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(String str) {
        k61.e(str, "line");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(String str, String str2) {
        k61.e(str2, "line");
        return str + str2;
    }

    private static final int h(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (!ql.c(str.charAt(i))) {
                break;
            }
            i++;
        }
        return i == -1 ? str.length() : i;
    }

    public static final String i(String str, final String str2) {
        k61.e(str, "<this>");
        k61.e(str2, "indent");
        return xm2.r(xm2.t(jv2.c0(str), new nv0() { // from class: zu2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                String k;
                k = av2.k(str2, (String) obj);
                return k;
            }
        }), "\n", null, null, 0, null, null, 62, null);
    }

    public static /* synthetic */ String j(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "    ";
        }
        return i(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String k(String str, String str2) {
        k61.e(str2, "it");
        if (jv2.W(str2)) {
            return str2.length() < str.length() ? str : str2;
        }
        return str + str2;
    }

    public static final String l(String str, String str2) {
        Appendable Z;
        String str3;
        k61.e(str, "<this>");
        k61.e(str2, "newIndent");
        List d0 = jv2.d0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (!jv2.W((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j20.t(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(Integer.valueOf(h((String) obj2)));
        }
        Integer num = (Integer) j20.h0(arrayList2);
        int intValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * d0.size());
        nv0 e = e(str2);
        int l = j20.l(d0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : d0) {
            int i3 = i + 1;
            if (i < 0) {
                j20.s();
            }
            String str4 = (String) obj3;
            if ((i == 0 || i == l) && jv2.W(str4)) {
                str4 = null;
            } else {
                String w0 = lv2.w0(str4, intValue);
                if (w0 != null && (str3 = (String) e.invoke(w0)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList3.add(str4);
            }
            i = i3;
        }
        Z = t20.Z(arrayList3, new StringBuilder(length), (r14 & 2) != 0 ? ", " : "\n", (r14 & 4) != 0 ? "" : null, (r14 & 8) == 0 ? null : "", (r14 & 16) != 0 ? -1 : 0, (r14 & 32) != 0 ? "..." : null, (r14 & 64) != 0 ? null : null);
        return ((StringBuilder) Z).toString();
    }

    public static final String m(String str, String str2, String str3) {
        Appendable Z;
        String str4;
        String str5;
        k61.e(str, "<this>");
        k61.e(str2, "newIndent");
        k61.e(str3, "marginPrefix");
        if (jv2.W(str3)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List d0 = jv2.d0(str);
        int length = str.length() + (str2.length() * d0.size());
        nv0 e = e(str2);
        int l = j20.l(d0);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : d0) {
            int i2 = i + 1;
            if (i < 0) {
                j20.s();
            }
            String str6 = (String) obj;
            String str7 = null;
            if ((i == 0 || i == l) && jv2.W(str6)) {
                str4 = str3;
                str6 = null;
            } else {
                int length2 = str6.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!ql.c(str6.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 == -1) {
                    str4 = str3;
                } else {
                    int i4 = i3;
                    str4 = str3;
                    if (hv2.G(str6, str4, i4, false, 4, null)) {
                        int length3 = str4.length() + i4;
                        k61.c(str6, "null cannot be cast to non-null type java.lang.String");
                        str7 = str6.substring(length3);
                        k61.d(str7, "substring(...)");
                    }
                }
                if (str7 != null && (str5 = (String) e.invoke(str7)) != null) {
                    str6 = str5;
                }
            }
            if (str6 != null) {
                arrayList.add(str6);
            }
            i = i2;
            str3 = str4;
        }
        Z = t20.Z(arrayList, new StringBuilder(length), (r14 & 2) != 0 ? ", " : "\n", (r14 & 4) != 0 ? "" : null, (r14 & 8) == 0 ? null : "", (r14 & 16) != 0 ? -1 : 0, (r14 & 32) != 0 ? "..." : null, (r14 & 64) != 0 ? null : null);
        return ((StringBuilder) Z).toString();
    }

    public static String n(String str) {
        k61.e(str, "<this>");
        return l(str, "");
    }

    public static final String o(String str, String str2) {
        k61.e(str, "<this>");
        k61.e(str2, "marginPrefix");
        return m(str, "", str2);
    }

    public static /* synthetic */ String p(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return o(str, str2);
    }
}
