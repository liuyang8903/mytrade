package com.google.android.gms.measurement.internal;

import defpackage.f04;
import defpackage.x42;
import defpackage.xz3;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    static Boolean e(BigDecimal bigDecimal, xz3 xz3Var, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        x42.l(xz3Var);
        if (xz3Var.F()) {
            if (xz3Var.K() != 1) {
                if (xz3Var.K() == 5) {
                    if (!xz3Var.J() || !xz3Var.I()) {
                        return null;
                    }
                } else if (!xz3Var.G()) {
                    return null;
                }
                int K = xz3Var.K();
                if (xz3Var.K() == 5) {
                    if (g9.N(xz3Var.D()) && g9.N(xz3Var.C())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(xz3Var.D());
                            bigDecimal4 = new BigDecimal(xz3Var.C());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!g9.N(xz3Var.B())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(xz3Var.B());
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

    static Boolean f(String str, f04 f04Var, j3 j3Var) {
        List list;
        x42.l(f04Var);
        if (str == null || !f04Var.H() || f04Var.I() == 1) {
            return null;
        }
        if (f04Var.I() == 7) {
            if (f04Var.z() == 0) {
                return null;
            }
        } else if (!f04Var.G()) {
            return null;
        }
        int I = f04Var.I();
        boolean E = f04Var.E();
        String C = (E || I == 2 || I == 7) ? f04Var.C() : f04Var.C().toUpperCase(Locale.ENGLISH);
        if (f04Var.z() == 0) {
            list = null;
        } else {
            List D = f04Var.D();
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

    static Boolean g(double d, xz3 xz3Var) {
        try {
            return e(new BigDecimal(d), xz3Var, Math.ulp(d));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean h(long j, xz3 xz3Var) {
        try {
            return e(new BigDecimal(j), xz3Var, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean i(String str, xz3 xz3Var) {
        if (!g9.N(str)) {
            return null;
        }
        try {
            return e(new BigDecimal(str), xz3Var, 0.0d);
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
