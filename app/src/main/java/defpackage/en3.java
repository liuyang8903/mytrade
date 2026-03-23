package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class en3 {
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

    public static int c(rl3 rl3Var) {
        int b = b(rl3Var.d("runtime.counter").e().doubleValue() + 1.0d);
        if (b > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        rl3Var.g("runtime.counter", new oc3(Double.valueOf(b)));
        return b;
    }

    public static long d(double d) {
        return b(d) & 4294967295L;
    }

    public static yf3 e(String str) {
        yf3 yf3Var = null;
        if (str != null && !str.isEmpty()) {
            yf3Var = yf3.a(Integer.parseInt(str));
        }
        if (yf3Var != null) {
            return yf3Var;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    public static Object f(nd3 nd3Var) {
        if (nd3.f.equals(nd3Var)) {
            return null;
        }
        if (nd3.e.equals(nd3Var)) {
            return "";
        }
        if (nd3Var instanceof fd3) {
            return g((fd3) nd3Var);
        }
        if (!(nd3Var instanceof bc3)) {
            return !nd3Var.e().isNaN() ? nd3Var.e() : nd3Var.f();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((bc3) nd3Var).iterator();
        while (it.hasNext()) {
            Object f = f((nd3) it.next());
            if (f != null) {
                arrayList.add(f);
            }
        }
        return arrayList;
    }

    public static Map g(fd3 fd3Var) {
        HashMap hashMap = new HashMap();
        for (String str : fd3Var.a()) {
            Object f = f(fd3Var.o(str));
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

    public static boolean k(nd3 nd3Var) {
        if (nd3Var == null) {
            return false;
        }
        Double e = nd3Var.e();
        return !e.isNaN() && e.doubleValue() >= 0.0d && e.equals(Double.valueOf(Math.floor(e.doubleValue())));
    }

    public static boolean l(nd3 nd3Var, nd3 nd3Var2) {
        if (!nd3Var.getClass().equals(nd3Var2.getClass())) {
            return false;
        }
        if ((nd3Var instanceof yd3) || (nd3Var instanceof id3)) {
            return true;
        }
        if (!(nd3Var instanceof oc3)) {
            return nd3Var instanceof wd3 ? nd3Var.f().equals(nd3Var2.f()) : nd3Var instanceof gc3 ? nd3Var.h().equals(nd3Var2.h()) : nd3Var == nd3Var2;
        }
        if (Double.isNaN(nd3Var.e().doubleValue()) || Double.isNaN(nd3Var2.e().doubleValue())) {
            return false;
        }
        return nd3Var.e().equals(nd3Var2.e());
    }
}
