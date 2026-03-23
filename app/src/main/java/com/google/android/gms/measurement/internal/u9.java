package com.google.android.gms.measurement.internal;

import defpackage.bk3;
import defpackage.kw1;
import defpackage.tj3;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class u9 {
    final String a;
    final int b;
    Boolean c;
    Boolean d;
    Long e;
    Long f;

    u9(String str, int i) {
        this.a = str;
        this.b = i;
    }

    private static Boolean d(String str, int i, boolean z, String str2, List list, String str3, j3 j3Var) {
        if (i == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && i != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i - 1) {
            case 1:
                if (str3 != null) {
                    try {
                        break;
                    } catch (PatternSyntaxException unused) {
                        if (j3Var != null) {
                            j3Var.w().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                        }
                        return null;
                    }
                }
                break;
            case 6:
                if (list != null) {
                    break;
                }
                break;
        }
        return null;
    }

    static Boolean e(BigDecimal bigDecimal, tj3 tj3Var, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        kw1.l(tj3Var);
        if (tj3Var.F()) {
            if (tj3Var.K() != 1) {
                if (tj3Var.K() == 5) {
                    if (!tj3Var.J() || !tj3Var.I()) {
                        return null;
                    }
                } else if (!tj3Var.G()) {
                    return null;
                }
                int K = tj3Var.K();
                if (tj3Var.K() == 5) {
                    if (g9.N(tj3Var.D()) && g9.N(tj3Var.C())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(tj3Var.D());
                            bigDecimal4 = new BigDecimal(tj3Var.C());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!g9.N(tj3Var.B())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(tj3Var.B());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (K == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i = K - 1;
                if (i == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i != 3) {
                    if (i == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    static Boolean f(String str, bk3 bk3Var, j3 j3Var) {
        List list;
        kw1.l(bk3Var);
        if (str == null || !bk3Var.H() || bk3Var.I() == 1) {
            return null;
        }
        if (bk3Var.I() == 7) {
            if (bk3Var.z() == 0) {
                return null;
            }
        } else if (!bk3Var.G()) {
            return null;
        }
        int I = bk3Var.I();
        boolean E = bk3Var.E();
        String C = (E || I == 2 || I == 7) ? bk3Var.C() : bk3Var.C().toUpperCase(Locale.ENGLISH);
        if (bk3Var.z() == 0) {
            list = null;
        } else {
            List D = bk3Var.D();
            if (!E) {
                ArrayList arrayList = new ArrayList(D.size());
                Iterator it = D.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                D = Collections.unmodifiableList(arrayList);
            }
            list = D;
        }
        return d(str, I, E, C, list, I == 2 ? C : null, j3Var);
    }

    static Boolean g(double d, tj3 tj3Var) {
        try {
            return e(new BigDecimal(d), tj3Var, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean h(long j, tj3 tj3Var) {
        try {
            return e(new BigDecimal(j), tj3Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean i(String str, tj3 tj3Var) {
        if (!g9.N(str)) {
            return null;
        }
        try {
            return e(new BigDecimal(str), tj3Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean j(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    abstract int a();

    abstract boolean b();

    abstract boolean c();
}
