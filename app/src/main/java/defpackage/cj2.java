package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class cj2 extends zi2 {
    private static final lr0 d(final String str) {
        return str.length() == 0 ? new lr0() { // from class: aj2
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                String e;
                e = cj2.e((String) obj);
                return e;
            }
        } : new lr0() { // from class: bj2
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                String f;
                f = cj2.f(str, (String) obj);
                return f;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e(String str) {
        v11.e(str, "line");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(String str, String str2) {
        v11.e(str2, "line");
        return str + str2;
    }

    private static final int g(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (!yk.c(str.charAt(i))) {
                break;
            }
            i++;
        }
        return i == -1 ? str.length() : i;
    }

    public static final String h(String str, String str2) {
        Appendable U;
        String str3;
        v11.e(str, "<this>");
        v11.e(str2, "newIndent");
        List S = lj2.S(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : S) {
            if (!lj2.O((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j10.q(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(Integer.valueOf(g((String) obj2)));
        }
        Integer num = (Integer) j10.b0(arrayList2);
        int intValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * S.size());
        lr0 d = d(str2);
        int j = j10.j(S);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : S) {
            int i3 = i + 1;
            if (i < 0) {
                j10.p();
            }
            String str4 = (String) obj3;
            if ((i == 0 || i == j) && lj2.O(str4)) {
                str4 = null;
            } else {
                String h0 = nj2.h0(str4, intValue);
                if (h0 != null && (str3 = (String) d.g(h0)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList3.add(str4);
            }
            i = i3;
        }
        U = t10.U(arrayList3, new StringBuilder(length), (r14 & 2) != 0 ? ", " : "\n", (r14 & 4) != 0 ? "" : null, (r14 & 8) == 0 ? null : "", (r14 & 16) != 0 ? -1 : 0, (r14 & 32) != 0 ? "..." : null, (r14 & 64) != 0 ? null : null);
        return ((StringBuilder) U).toString();
    }

    public static final String i(String str, String str2, String str3) {
        Appendable U;
        String str4;
        String str5;
        v11.e(str, "<this>");
        v11.e(str2, "newIndent");
        v11.e(str3, "marginPrefix");
        if (lj2.O(str3)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List S = lj2.S(str);
        int length = str.length() + (str2.length() * S.size());
        lr0 d = d(str2);
        int j = j10.j(S);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : S) {
            int i2 = i + 1;
            if (i < 0) {
                j10.p();
            }
            String str6 = (String) obj;
            String str7 = null;
            if ((i == 0 || i == j) && lj2.O(str6)) {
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
                    if (!yk.c(str6.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 == -1) {
                    str4 = str3;
                } else {
                    int i4 = i3;
                    str4 = str3;
                    if (jj2.A(str6, str4, i4, false, 4, null)) {
                        int length3 = str4.length() + i4;
                        v11.c(str6, "null cannot be cast to non-null type java.lang.String");
                        str7 = str6.substring(length3);
                        v11.d(str7, "substring(...)");
                    }
                }
                if (str7 != null && (str5 = (String) d.g(str7)) != null) {
                    str6 = str5;
                }
            }
            if (str6 != null) {
                arrayList.add(str6);
            }
            i = i2;
            str3 = str4;
        }
        U = t10.U(arrayList, new StringBuilder(length), (r14 & 2) != 0 ? ", " : "\n", (r14 & 4) != 0 ? "" : null, (r14 & 8) == 0 ? null : "", (r14 & 16) != 0 ? -1 : 0, (r14 & 32) != 0 ? "..." : null, (r14 & 64) != 0 ? null : null);
        return ((StringBuilder) U).toString();
    }

    public static String j(String str) {
        v11.e(str, "<this>");
        return h(str, "");
    }

    public static final String k(String str, String str2) {
        v11.e(str, "<this>");
        v11.e(str2, "marginPrefix");
        return i(str, "", str2);
    }

    public static /* synthetic */ String l(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return k(str, str2);
    }
}
