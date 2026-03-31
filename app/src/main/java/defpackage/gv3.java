package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class gv3 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static rt3 a(String str, fs3 fs3Var, v14 v14Var, List list) {
        Double valueOf = Double.valueOf(-1.0d);
        String str2 = ",";
        double d = 0.0d;
        ws3 ws3Var = null;
        int i = 0;
        switch (str.hashCode()) {
            case -1776922004:
                if (str.equals("toString")) {
                    i34.h("toString", 0, list);
                    return new au3(fs3Var.s(","));
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    rt3 d2 = fs3Var.d();
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            rt3 b = v14Var.b((rt3) it.next());
                            if (b instanceof ns3) {
                                throw new IllegalStateException("Failed evaluation of arguments");
                            }
                            fs3 fs3Var2 = (fs3) d2;
                            int p = fs3Var2.p();
                            if (b instanceof fs3) {
                                fs3 fs3Var3 = (fs3) b;
                                Iterator t = fs3Var3.t();
                                while (t.hasNext()) {
                                    Integer num = (Integer) t.next();
                                    fs3Var2.B(num.intValue() + p, fs3Var3.r(num.intValue()));
                                }
                            } else {
                                fs3Var2.B(p, b);
                            }
                        }
                    }
                    return d2;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    i34.h("filter", 1, list);
                    rt3 b2 = v14Var.b((rt3) list.get(0));
                    if (!(b2 instanceof ot3)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (fs3Var.o() == 0) {
                        return new fs3();
                    }
                    rt3 d3 = fs3Var.d();
                    fs3 b3 = b(fs3Var, v14Var, (ot3) b2, null, Boolean.TRUE);
                    fs3 fs3Var4 = new fs3();
                    Iterator t2 = b3.t();
                    while (t2.hasNext()) {
                        fs3Var4.B(fs3Var4.p(), ((fs3) d3).r(((Integer) t2.next()).intValue()));
                    }
                    return fs3Var4;
                }
                break;
            case -934873754:
                if (str.equals("reduce")) {
                    return c(fs3Var, v14Var, list, true);
                }
                break;
            case -895859076:
                if (str.equals("splice")) {
                    if (list.isEmpty()) {
                        return new fs3();
                    }
                    int a = (int) i34.a(v14Var.b((rt3) list.get(0)).e().doubleValue());
                    if (a < 0) {
                        a = Math.max(0, a + fs3Var.p());
                    } else if (a > fs3Var.p()) {
                        a = fs3Var.p();
                    }
                    int p2 = fs3Var.p();
                    fs3 fs3Var5 = new fs3();
                    if (list.size() > 1) {
                        int max = Math.max(0, (int) i34.a(v14Var.b((rt3) list.get(1)).e().doubleValue()));
                        if (max > 0) {
                            for (int i2 = a; i2 < Math.min(p2, a + max); i2++) {
                                fs3Var5.B(fs3Var5.p(), fs3Var.r(a));
                                fs3Var.z(a);
                            }
                        }
                        if (list.size() > 2) {
                            for (int i3 = 2; i3 < list.size(); i3++) {
                                rt3 b4 = v14Var.b((rt3) list.get(i3));
                                if (b4 instanceof ns3) {
                                    throw new IllegalArgumentException("Failed to parse elements to add");
                                }
                                fs3Var.y((a + i3) - 2, b4);
                            }
                        }
                    } else {
                        while (a < p2) {
                            fs3Var5.B(fs3Var5.p(), fs3Var.r(a));
                            fs3Var.B(a, null);
                            a++;
                        }
                    }
                    return fs3Var5;
                }
                break;
            case -678635926:
                if (str.equals("forEach")) {
                    i34.h("forEach", 1, list);
                    rt3 b5 = v14Var.b((rt3) list.get(0));
                    if (!(b5 instanceof ot3)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (fs3Var.o() == 0) {
                        return rt3.e;
                    }
                    b(fs3Var, v14Var, (ot3) b5, null, null);
                    return rt3.e;
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    i34.j("lastIndexOf", 2, list);
                    rt3 rt3Var = rt3.e;
                    if (!list.isEmpty()) {
                        rt3Var = v14Var.b((rt3) list.get(0));
                    }
                    double p3 = fs3Var.p() - 1;
                    if (list.size() > 1) {
                        rt3 b6 = v14Var.b((rt3) list.get(1));
                        p3 = Double.isNaN(b6.e().doubleValue()) ? fs3Var.p() - 1 : i34.a(b6.e().doubleValue());
                        if (p3 < 0.0d) {
                            p3 += fs3Var.p();
                        }
                    }
                    if (p3 < 0.0d) {
                        return new ss3(valueOf);
                    }
                    for (int min = (int) Math.min(fs3Var.p(), p3); min >= 0; min--) {
                        if (fs3Var.C(min) && i34.l(fs3Var.r(min), rt3Var)) {
                            return new ss3(Double.valueOf(min));
                        }
                    }
                    return new ss3(valueOf);
                }
                break;
            case -277637751:
                if (str.equals("unshift")) {
                    if (!list.isEmpty()) {
                        fs3 fs3Var6 = new fs3();
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            rt3 b7 = v14Var.b((rt3) it2.next());
                            if (b7 instanceof ns3) {
                                throw new IllegalStateException("Argument evaluation failed");
                            }
                            fs3Var6.B(fs3Var6.p(), b7);
                        }
                        int p4 = fs3Var6.p();
                        Iterator t3 = fs3Var.t();
                        while (t3.hasNext()) {
                            Integer num2 = (Integer) t3.next();
                            fs3Var6.B(num2.intValue() + p4, fs3Var.r(num2.intValue()));
                        }
                        fs3Var.x();
                        Iterator t4 = fs3Var6.t();
                        while (t4.hasNext()) {
                            Integer num3 = (Integer) t4.next();
                            fs3Var.B(num3.intValue(), fs3Var6.r(num3.intValue()));
                        }
                    }
                    return new ss3(Double.valueOf(fs3Var.p()));
                }
                break;
            case 107868:
                if (str.equals("map")) {
                    i34.h("map", 1, list);
                    rt3 b8 = v14Var.b((rt3) list.get(0));
                    if (b8 instanceof ot3) {
                        return fs3Var.p() == 0 ? new fs3() : b(fs3Var, v14Var, (ot3) b8, null, null);
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                break;
            case 111185:
                if (str.equals("pop")) {
                    i34.h("pop", 0, list);
                    int p5 = fs3Var.p();
                    if (p5 == 0) {
                        return rt3.e;
                    }
                    int i4 = p5 - 1;
                    rt3 r = fs3Var.r(i4);
                    fs3Var.z(i4);
                    return r;
                }
                break;
            case 3267882:
                if (str.equals("join")) {
                    i34.j("join", 1, list);
                    if (fs3Var.p() == 0) {
                        return rt3.l;
                    }
                    if (!list.isEmpty()) {
                        rt3 b9 = v14Var.b((rt3) list.get(0));
                        str2 = ((b9 instanceof mt3) || (b9 instanceof cu3)) ? "" : b9.f();
                    }
                    return new au3(fs3Var.s(str2));
                }
                break;
            case 3452698:
                if (str.equals("push")) {
                    if (!list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            fs3Var.B(fs3Var.p(), v14Var.b((rt3) it3.next()));
                        }
                    }
                    return new ss3(Double.valueOf(fs3Var.p()));
                }
                break;
            case 3536116:
                if (str.equals("some")) {
                    i34.h("some", 1, list);
                    rt3 b10 = v14Var.b((rt3) list.get(0));
                    if (!(b10 instanceof ws3)) {
                        throw new IllegalArgumentException("Callback should be a method");
                    }
                    if (fs3Var.p() == 0) {
                        return rt3.k;
                    }
                    ws3 ws3Var2 = (ws3) b10;
                    Iterator t5 = fs3Var.t();
                    while (t5.hasNext()) {
                        int intValue = ((Integer) t5.next()).intValue();
                        if (fs3Var.C(intValue) && ws3Var2.b(v14Var, Arrays.asList(fs3Var.r(intValue), new ss3(Double.valueOf(intValue)), fs3Var)).h().booleanValue()) {
                            return rt3.j;
                        }
                    }
                    return rt3.k;
                }
                break;
            case 3536286:
                if (str.equals("sort")) {
                    i34.j("sort", 1, list);
                    if (fs3Var.p() >= 2) {
                        List w = fs3Var.w();
                        if (!list.isEmpty()) {
                            rt3 b11 = v14Var.b((rt3) list.get(0));
                            if (!(b11 instanceof ws3)) {
                                throw new IllegalArgumentException("Comparator should be a method");
                            }
                            ws3Var = (ws3) b11;
                        }
                        Collections.sort(w, new ev3(ws3Var, v14Var));
                        fs3Var.x();
                        Iterator it4 = w.iterator();
                        while (it4.hasNext()) {
                            fs3Var.B(i, (rt3) it4.next());
                            i++;
                        }
                    }
                    return fs3Var;
                }
                break;
            case 96891675:
                if (str.equals("every")) {
                    i34.h("every", 1, list);
                    rt3 b12 = v14Var.b((rt3) list.get(0));
                    if (b12 instanceof ot3) {
                        return fs3Var.p() == 0 ? rt3.j : b(fs3Var, v14Var, (ot3) b12, Boolean.FALSE, Boolean.TRUE).p() != fs3Var.p() ? rt3.k : rt3.j;
                    }
                    throw new IllegalArgumentException("Callback should be a method");
                }
                break;
            case 109407362:
                if (str.equals("shift")) {
                    i34.h("shift", 0, list);
                    if (fs3Var.p() == 0) {
                        return rt3.e;
                    }
                    rt3 r2 = fs3Var.r(0);
                    fs3Var.z(0);
                    return r2;
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    i34.j("slice", 2, list);
                    if (list.isEmpty()) {
                        return fs3Var.d();
                    }
                    double p6 = fs3Var.p();
                    double a2 = i34.a(v14Var.b((rt3) list.get(0)).e().doubleValue());
                    double max2 = a2 < 0.0d ? Math.max(a2 + p6, 0.0d) : Math.min(a2, p6);
                    if (list.size() == 2) {
                        double a3 = i34.a(v14Var.b((rt3) list.get(1)).e().doubleValue());
                        p6 = a3 < 0.0d ? Math.max(p6 + a3, 0.0d) : Math.min(p6, a3);
                    }
                    fs3 fs3Var7 = new fs3();
                    for (int i5 = (int) max2; i5 < p6; i5++) {
                        fs3Var7.B(fs3Var7.p(), fs3Var.r(i5));
                    }
                    return fs3Var7;
                }
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    return c(fs3Var, v14Var, list, false);
                }
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    i34.h("reverse", 0, list);
                    int p7 = fs3Var.p();
                    if (p7 != 0) {
                        while (i < p7 / 2) {
                            if (fs3Var.C(i)) {
                                rt3 r3 = fs3Var.r(i);
                                fs3Var.B(i, null);
                                int i6 = (p7 - 1) - i;
                                if (fs3Var.C(i6)) {
                                    fs3Var.B(i, fs3Var.r(i6));
                                }
                                fs3Var.B(i6, r3);
                            }
                            i++;
                        }
                    }
                    return fs3Var;
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    i34.j("indexOf", 2, list);
                    rt3 rt3Var2 = rt3.e;
                    if (!list.isEmpty()) {
                        rt3Var2 = v14Var.b((rt3) list.get(0));
                    }
                    if (list.size() > 1) {
                        double a4 = i34.a(v14Var.b((rt3) list.get(1)).e().doubleValue());
                        if (a4 >= fs3Var.p()) {
                            return new ss3(valueOf);
                        }
                        d = a4 < 0.0d ? fs3Var.p() + a4 : a4;
                    }
                    Iterator t6 = fs3Var.t();
                    while (t6.hasNext()) {
                        int intValue2 = ((Integer) t6.next()).intValue();
                        double d4 = intValue2;
                        if (d4 >= d && i34.l(fs3Var.r(intValue2), rt3Var2)) {
                            return new ss3(Double.valueOf(d4));
                        }
                    }
                    return new ss3(valueOf);
                }
                break;
        }
        throw new IllegalArgumentException("Command not supported");
    }

    private static fs3 b(fs3 fs3Var, v14 v14Var, ws3 ws3Var, Boolean bool, Boolean bool2) {
        fs3 fs3Var2 = new fs3();
        Iterator t = fs3Var.t();
        while (t.hasNext()) {
            int intValue = ((Integer) t.next()).intValue();
            if (fs3Var.C(intValue)) {
                rt3 b = ws3Var.b(v14Var, Arrays.asList(fs3Var.r(intValue), new ss3(Double.valueOf(intValue)), fs3Var));
                if (b.h().equals(bool)) {
                    break;
                }
                if (bool2 == null || b.h().equals(bool2)) {
                    fs3Var2.B(intValue, b);
                }
            }
        }
        return fs3Var2;
    }

    private static rt3 c(fs3 fs3Var, v14 v14Var, List list, boolean z) {
        rt3 rt3Var;
        i34.i("reduce", 1, list);
        i34.j("reduce", 2, list);
        rt3 b = v14Var.b((rt3) list.get(0));
        if (!(b instanceof ws3)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            rt3Var = v14Var.b((rt3) list.get(1));
            if (rt3Var instanceof ns3) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (fs3Var.p() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            rt3Var = null;
        }
        ws3 ws3Var = (ws3) b;
        int p = fs3Var.p();
        int i = z ? 0 : p - 1;
        int i2 = z ? p - 1 : 0;
        int i3 = true == z ? 1 : -1;
        if (rt3Var == null) {
            rt3Var = fs3Var.r(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (fs3Var.C(i)) {
                rt3Var = ws3Var.b(v14Var, Arrays.asList(rt3Var, fs3Var.r(i), new ss3(Double.valueOf(i)), fs3Var));
                if (rt3Var instanceof ns3) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return rt3Var;
    }
}
