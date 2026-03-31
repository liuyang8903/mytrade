package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class i34 {
    public static double a(double d) {
        if (Double.isNaN(d)) {
            return 0.0d;
        }
        if (Double.isInfinite(d) || d == 0.0d || d == 0.0d) {
            return d;
        }
        return (d > 0.0d ? 1 : -1) * Math.floor(Math.abs(d));
    }

    public static int b(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d) || d == 0.0d) {
            return 0;
        }
        return (int) (((d > 0.0d ? 1 : -1) * Math.floor(Math.abs(d))) % 4.294967296E9d);
    }

    public static int c(v14 v14Var) {
        int b = b(v14Var.d("runtime.counter").e().doubleValue() + 1.0d);
        if (b > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        v14Var.g("runtime.counter", new ss3(Double.valueOf(b)));
        return b;
    }

    public static long d(double d) {
        return b(d) & 4294967295L;
    }

    public static cw3 e(String str) {
        cw3 cw3Var = null;
        if (str != null && !str.isEmpty()) {
            cw3Var = cw3.d(Integer.parseInt(str));
        }
        if (cw3Var != null) {
            return cw3Var;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    public static Object f(rt3 rt3Var) {
        if (rt3.f.equals(rt3Var)) {
            return null;
        }
        if (rt3.e.equals(rt3Var)) {
            return "";
        }
        if (rt3Var instanceof jt3) {
            return g((jt3) rt3Var);
        }
        if (!(rt3Var instanceof fs3)) {
            return !rt3Var.e().isNaN() ? rt3Var.e() : rt3Var.f();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((fs3) rt3Var).iterator();
        while (it.hasNext()) {
            Object f = f((rt3) it.next());
            if (f != null) {
                arrayList.add(f);
            }
        }
        return arrayList;
    }

    public static Map g(jt3 jt3Var) {
        HashMap hashMap = new HashMap();
        for (String str : jt3Var.b()) {
            Object f = f(jt3Var.n(str));
            if (f != null) {
                hashMap.put(str, f);
            }
        }
        return hashMap;
    }

    public static void h(String str, int i, List list) {
        if (list.size() != i) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static void i(String str, int i, List list) {
        if (list.size() < i) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static void j(String str, int i, List list) {
        if (list.size() > i) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static boolean k(rt3 rt3Var) {
        if (rt3Var == null) {
            return false;
        }
        Double e = rt3Var.e();
        return !e.isNaN() && e.doubleValue() >= 0.0d && e.equals(Double.valueOf(Math.floor(e.doubleValue())));
    }

    public static boolean l(rt3 rt3Var, rt3 rt3Var2) {
        if (!rt3Var.getClass().equals(rt3Var2.getClass())) {
            return false;
        }
        if ((rt3Var instanceof cu3) || (rt3Var instanceof mt3)) {
            return true;
        }
        if (!(rt3Var instanceof ss3)) {
            return rt3Var instanceof au3 ? rt3Var.f().equals(rt3Var2.f()) : rt3Var instanceof ks3 ? rt3Var.h().equals(rt3Var2.h()) : rt3Var == rt3Var2;
        }
        if (Double.isNaN(rt3Var.e().doubleValue()) || Double.isNaN(rt3Var2.e().doubleValue())) {
            return false;
        }
        return rt3Var.e().equals(rt3Var2.e());
    }
}
