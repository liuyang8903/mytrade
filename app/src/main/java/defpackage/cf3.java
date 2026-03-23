package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class cf3 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static nd3 a(String str, bc3 bc3Var, rl3 rl3Var, List list) {
        Double valueOf = Double.valueOf(-1.0d);
        String str2 = ",";
        double d = 0.0d;
        sc3 sc3Var = null;
        int i = 0;
        switch (str.hashCode()) {
            case -1776922004:
                if (str.equals("toString")) {
                    en3.h("toString", 0, list);
                    return new wd3(bc3Var.t(","));
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    nd3 d2 = bc3Var.d();
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            nd3 b = rl3Var.b((nd3) it.next());
                            if (b instanceof jc3) {
                                throw new IllegalStateException("Failed evaluation of arguments");
                            }
                            bc3 bc3Var2 = (bc3) d2;
                            int r = bc3Var2.r();
                            if (b instanceof bc3) {
                                bc3 bc3Var3 = (bc3) b;
                                Iterator u = bc3Var3.u();
                                while (u.hasNext()) {
                                    Integer num = (Integer) u.next();
                                    bc3Var2.A(num.intValue() + r, bc3Var3.s(num.intValue()));
                                }
                            } else {
                                bc3Var2.A(r, b);
                            }
                        }
                    }
                    return d2;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    en3.h("filter", 1, list);
                    nd3 b2 = rl3Var.b((nd3) list.get(0));
                    if (!(b2 instanceof kd3)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (bc3Var.p() == 0) {
                        return new bc3();
                    }
                    nd3 d3 = bc3Var.d();
                    bc3 b3 = b(bc3Var, rl3Var, (kd3) b2, null, Boolean.TRUE);
                    bc3 bc3Var4 = new bc3();
                    Iterator u2 = b3.u();
                    while (u2.hasNext()) {
                        bc3Var4.A(bc3Var4.r(), ((bc3) d3).s(((Integer) u2.next()).intValue()));
                    }
                    return bc3Var4;
                }
                break;
            case -934873754:
                if (str.equals("reduce")) {
                    return c(bc3Var, rl3Var, list, true);
                }
                break;
            case -895859076:
                if (str.equals("splice")) {
                    if (list.isEmpty()) {
                        return new bc3();
                    }
                    int a = (int) en3.a(rl3Var.b((nd3) list.get(0)).e().doubleValue());
                    if (a < 0) {
                        a = Math.max(0, a + bc3Var.r());
                    } else if (a > bc3Var.r()) {
                        a = bc3Var.r();
                    }
                    int r2 = bc3Var.r();
                    bc3 bc3Var5 = new bc3();
                    if (list.size() > 1) {
                        int max = Math.max(0, (int) en3.a(rl3Var.b((nd3) list.get(1)).e().doubleValue()));
                        if (max > 0) {
                            for (int i2 = a; i2 < Math.min(r2, a + max); i2++) {
                                bc3Var5.A(bc3Var5.r(), bc3Var.s(a));
                                bc3Var.z(a);
                            }
                        }
                        if (list.size() > 2) {
                            for (int i3 = 2; i3 < list.size(); i3++) {
                                nd3 b4 = rl3Var.b((nd3) list.get(i3));
                                if (b4 instanceof jc3) {
                                    throw new IllegalArgumentException("Failed to parse elements to add");
                                }
                                bc3Var.y((a + i3) - 2, b4);
                            }
                        }
                    } else {
                        while (a < r2) {
                            bc3Var5.A(bc3Var5.r(), bc3Var.s(a));
                            bc3Var.A(a, null);
                            a++;
                        }
                    }
                    return bc3Var5;
                }
                break;
            case -678635926:
                if (str.equals("forEach")) {
                    en3.h("forEach", 1, list);
                    nd3 b5 = rl3Var.b((nd3) list.get(0));
                    if (!(b5 instanceof kd3)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (bc3Var.p() == 0) {
                        return nd3.e;
                    }
                    b(bc3Var, rl3Var, (kd3) b5, null, null);
                    return nd3.e;
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    en3.j("lastIndexOf", 2, list);
                    nd3 nd3Var = nd3.e;
                    if (!list.isEmpty()) {
                        nd3Var = rl3Var.b((nd3) list.get(0));
                    }
                    double r3 = bc3Var.r() - 1;
                    if (list.size() > 1) {
                        nd3 b6 = rl3Var.b((nd3) list.get(1));
                        r3 = Double.isNaN(b6.e().doubleValue()) ? bc3Var.r() - 1 : en3.a(b6.e().doubleValue());
                        if (r3 < 0.0d) {
                            r3 += bc3Var.r();
                        }
                    }
                    if (r3 < 0.0d) {
                        return new oc3(valueOf);
                    }
                    for (int min = (int) Math.min(bc3Var.r(), r3); min >= 0; min--) {
                        if (bc3Var.B(min) && en3.l(bc3Var.s(min), nd3Var)) {
                            return new oc3(Double.valueOf(min));
                        }
                    }
                    return new oc3(valueOf);
                }
                break;
            case -277637751:
                if (str.equals("unshift")) {
                    if (!list.isEmpty()) {
                        bc3 bc3Var6 = new bc3();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            nd3 b7 = rl3Var.b((nd3) it2.next());
                            if (b7 instanceof jc3) {
                                throw new IllegalStateException("Argument evaluation failed");
                            }
                            bc3Var6.A(bc3Var6.r(), b7);
                        }
                        int r4 = bc3Var6.r();
                        Iterator u3 = bc3Var.u();
                        while (u3.hasNext()) {
                            Integer num2 = (Integer) u3.next();
                            bc3Var6.A(num2.intValue() + r4, bc3Var.s(num2.intValue()));
                        }
                        bc3Var.w();
                        Iterator u4 = bc3Var6.u();
                        while (u4.hasNext()) {
                            Integer num3 = (Integer) u4.next();
                            bc3Var.A(num3.intValue(), bc3Var6.s(num3.intValue()));
                        }
                    }
                    return new oc3(Double.valueOf(bc3Var.r()));
                }
                break;
            case 107868:
                if (str.equals("map")) {
                    en3.h("map", 1, list);
                    nd3 b8 = rl3Var.b((nd3) list.get(0));
                    if (b8 instanceof kd3) {
                        return bc3Var.r() == 0 ? new bc3() : b(bc3Var, rl3Var, (kd3) b8, null, null);
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                break;
            case 111185:
                if (str.equals("pop")) {
                    en3.h("pop", 0, list);
                    int r5 = bc3Var.r();
                    if (r5 == 0) {
                        return nd3.e;
                    }
                    int i4 = r5 - 1;
                    nd3 s = bc3Var.s(i4);
                    bc3Var.z(i4);
                    return s;
                }
                break;
            case 3267882:
                if (str.equals("join")) {
                    en3.j("join", 1, list);
                    if (bc3Var.r() == 0) {
                        return nd3.l;
                    }
                    if (!list.isEmpty()) {
                        nd3 b9 = rl3Var.b((nd3) list.get(0));
                        str2 = ((b9 instanceof id3) || (b9 instanceof yd3)) ? "" : b9.f();
                    }
                    return new wd3(bc3Var.t(str2));
                }
                break;
            case 3452698:
                if (str.equals("push")) {
                    if (!list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            bc3Var.A(bc3Var.r(), rl3Var.b((nd3) it3.next()));
                        }
                    }
                    return new oc3(Double.valueOf(bc3Var.r()));
                }
                break;
            case 3536116:
                if (str.equals("some")) {
                    en3.h("some", 1, list);
                    nd3 b10 = rl3Var.b((nd3) list.get(0));
                    if (!(b10 instanceof sc3)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (bc3Var.r() == 0) {
                        return nd3.k;
                    }
                    sc3 sc3Var2 = (sc3) b10;
                    Iterator u5 = bc3Var.u();
                    while (u5.hasNext()) {
                        int intValue = ((Integer) u5.next()).intValue();
                        if (bc3Var.B(intValue) && sc3Var2.a(rl3Var, Arrays.asList(bc3Var.s(intValue), new oc3(Double.valueOf(intValue)), bc3Var)).h().booleanValue()) {
                            return nd3.j;
                        }
                    }
                    return nd3.k;
                }
                break;
            case 3536286:
                if (str.equals("sort")) {
                    en3.j("sort", 1, list);
                    if (bc3Var.r() >= 2) {
                        List v = bc3Var.v();
                        if (!list.isEmpty()) {
                            nd3 b11 = rl3Var.b((nd3) list.get(0));
                            if (!(b11 instanceof sc3)) {
                                throw new IllegalArgumentException("Comparator should be a method");
                            }
                            sc3Var = (sc3) b11;
                        }
                        Collections.sort(v, new af3(sc3Var, rl3Var));
                        bc3Var.w();
                        Iterator it4 = v.iterator();
                        while (it4.hasNext()) {
                            bc3Var.A(i, (nd3) it4.next());
                            i++;
                        }
                    }
                    return bc3Var;
                }
                break;
            case 96891675:
                if (str.equals("every")) {
                    en3.h("every", 1, list);
                    nd3 b12 = rl3Var.b((nd3) list.get(0));
                    if (b12 instanceof kd3) {
                        return bc3Var.r() == 0 ? nd3.j : b(bc3Var, rl3Var, (kd3) b12, Boolean.FALSE, Boolean.TRUE).r() != bc3Var.r() ? nd3.k : nd3.j;
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                break;
            case 109407362:
                if (str.equals("shift")) {
                    en3.h("shift", 0, list);
                    if (bc3Var.r() == 0) {
                        return nd3.e;
                    }
                    nd3 s2 = bc3Var.s(0);
                    bc3Var.z(0);
                    return s2;
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    en3.j("slice", 2, list);
                    if (list.isEmpty()) {
                        return bc3Var.d();
                    }
                    double r6 = bc3Var.r();
                    double a2 = en3.a(rl3Var.b((nd3) list.get(0)).e().doubleValue());
                    double max2 = a2 < 0.0d ? Math.max(a2 + r6, 0.0d) : Math.min(a2, r6);
                    if (list.size() == 2) {
                        double a3 = en3.a(rl3Var.b((nd3) list.get(1)).e().doubleValue());
                        r6 = a3 < 0.0d ? Math.max(r6 + a3, 0.0d) : Math.min(r6, a3);
                    }
                    bc3 bc3Var7 = new bc3();
                    for (int i5 = (int) max2; i5 < r6; i5++) {
                        bc3Var7.A(bc3Var7.r(), bc3Var.s(i5));
                    }
                    return bc3Var7;
                }
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    return c(bc3Var, rl3Var, list, false);
                }
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    en3.h("reverse", 0, list);
                    int r7 = bc3Var.r();
                    if (r7 != 0) {
                        while (i < r7 / 2) {
                            if (bc3Var.B(i)) {
                                nd3 s3 = bc3Var.s(i);
                                bc3Var.A(i, null);
                                int i6 = (r7 - 1) - i;
                                if (bc3Var.B(i6)) {
                                    bc3Var.A(i, bc3Var.s(i6));
                                }
                                bc3Var.A(i6, s3);
                            }
                            i++;
                        }
                    }
                    return bc3Var;
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    en3.j("indexOf", 2, list);
                    nd3 nd3Var2 = nd3.e;
                    if (!list.isEmpty()) {
                        nd3Var2 = rl3Var.b((nd3) list.get(0));
                    }
                    if (list.size() > 1) {
                        double a4 = en3.a(rl3Var.b((nd3) list.get(1)).e().doubleValue());
                        if (a4 >= bc3Var.r()) {
                            return new oc3(valueOf);
                        }
                        d = a4 < 0.0d ? bc3Var.r() + a4 : a4;
                    }
                    Iterator u6 = bc3Var.u();
                    while (u6.hasNext()) {
                        int intValue2 = ((Integer) u6.next()).intValue();
                        double d4 = intValue2;
                        if (d4 >= d && en3.l(bc3Var.s(intValue2), nd3Var2)) {
                            return new oc3(Double.valueOf(d4));
                        }
                    }
                    return new oc3(valueOf);
                }
                break;
        }
        throw new IllegalArgumentException("Command not supported");
    }

    private static bc3 b(bc3 bc3Var, rl3 rl3Var, sc3 sc3Var, Boolean bool, Boolean bool2) {
        bc3 bc3Var2 = new bc3();
        Iterator u = bc3Var.u();
        while (u.hasNext()) {
            int intValue = ((Integer) u.next()).intValue();
            if (bc3Var.B(intValue)) {
                nd3 a = sc3Var.a(rl3Var, Arrays.asList(bc3Var.s(intValue), new oc3(Double.valueOf(intValue)), bc3Var));
                if (a.h().equals(bool)) {
                    break;
                }
                if (bool2 == null || a.h().equals(bool2)) {
                    bc3Var2.A(intValue, a);
                }
            }
        }
        return bc3Var2;
    }

    private static nd3 c(bc3 bc3Var, rl3 rl3Var, List list, boolean z) {
        nd3 nd3Var;
        en3.i("reduce", 1, list);
        en3.j("reduce", 2, list);
        nd3 b = rl3Var.b((nd3) list.get(0));
        if (!(b instanceof sc3)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            nd3Var = rl3Var.b((nd3) list.get(1));
            if (nd3Var instanceof jc3) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (bc3Var.r() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            nd3Var = null;
        }
        sc3 sc3Var = (sc3) b;
        int r = bc3Var.r();
        int i = z ? 0 : r - 1;
        int i2 = z ? r - 1 : 0;
        int i3 = true == z ? 1 : -1;
        if (nd3Var == null) {
            nd3Var = bc3Var.s(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (bc3Var.B(i)) {
                nd3Var = sc3Var.a(rl3Var, Arrays.asList(nd3Var, bc3Var.s(i), new oc3(Double.valueOf(i)), bc3Var));
                if (nd3Var instanceof jc3) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return nd3Var;
    }
}
