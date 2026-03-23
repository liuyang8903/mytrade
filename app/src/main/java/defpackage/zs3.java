package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class zs3 {
    private static final Class a;
    private static final gt3 b;
    private static final gt3 c;
    private static final gt3 d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = C(false);
        c = C(true);
        d = new it3();
    }

    static int A(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (jq3.a(i << 3) + 1);
    }

    static void B(hs3 hs3Var, Object obj, Object obj2, long j) {
        qt3.x(obj, j, hs3.b(qt3.k(obj, j), qt3.k(obj2, j)));
    }

    private static gt3 C(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (gt3) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    static int D(List list) {
        return list.size();
    }

    static int E(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int C = size * jq3.C(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            C += jq3.x((bq3) list.get(i2));
        }
        return C;
    }

    static int F(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return G(list) + (size * jq3.C(i));
    }

    static int G(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cr3)) {
            int i2 = 0;
            while (i < size) {
                i2 += jq3.z(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        cr3 cr3Var = (cr3) list;
        int i3 = 0;
        while (i < size) {
            i3 += jq3.z(cr3Var.f(i));
            i++;
        }
        return i3;
    }

    static int H(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (jq3.a(i << 3) + 4);
    }

    static int I(List list) {
        return list.size() * 4;
    }

    static int J(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (jq3.a(i << 3) + 8);
    }

    static int K(List list) {
        return list.size() * 8;
    }

    static int L(int i, List list, xs3 xs3Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += jq3.y(i, (ms3) list.get(i3), xs3Var);
        }
        return i2;
    }

    static int M(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return N(list) + (size * jq3.C(i));
    }

    static int N(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cr3)) {
            int i2 = 0;
            while (i < size) {
                i2 += jq3.z(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        cr3 cr3Var = (cr3) list;
        int i3 = 0;
        while (i < size) {
            i3 += jq3.z(cr3Var.f(i));
            i++;
        }
        return i3;
    }

    static int O(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return P(list) + (list.size() * jq3.C(i));
    }

    static int P(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof bs3)) {
            int i2 = 0;
            while (i < size) {
                i2 += jq3.b(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        bs3 bs3Var = (bs3) list;
        int i3 = 0;
        while (i < size) {
            i3 += jq3.b(bs3Var.a(i));
            i++;
        }
        return i3;
    }

    static int Q(int i, Object obj, xs3 xs3Var) {
        return jq3.a(i << 3) + jq3.A((ms3) obj, xs3Var);
    }

    static int R(int i, List list, xs3 xs3Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int C = jq3.C(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            C += jq3.A((ms3) list.get(i2), xs3Var);
        }
        return C;
    }

    static int S(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return T(list) + (size * jq3.C(i));
    }

    static int T(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cr3)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += jq3.a((intValue >> 31) ^ (intValue + intValue));
                i++;
            }
            return i2;
        }
        cr3 cr3Var = (cr3) list;
        int i3 = 0;
        while (i < size) {
            int f = cr3Var.f(i);
            i3 += jq3.a((f >> 31) ^ (f + f));
            i++;
        }
        return i3;
    }

    static int U(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return V(list) + (size * jq3.C(i));
    }

    static int V(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof bs3)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += jq3.b((longValue >> 63) ^ (longValue + longValue));
                i++;
            }
            return i2;
        }
        bs3 bs3Var = (bs3) list;
        int i3 = 0;
        while (i < size) {
            long a2 = bs3Var.a(i);
            i3 += jq3.b((a2 >> 63) ^ (a2 + a2));
            i++;
        }
        return i3;
    }

    static int W(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int C = jq3.C(i) * size;
        if (!(list instanceof nr3)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                C += obj instanceof bq3 ? jq3.x((bq3) obj) : jq3.B((String) obj);
                i2++;
            }
            return C;
        }
        nr3 nr3Var = (nr3) list;
        while (i2 < size) {
            Object x = nr3Var.x(i2);
            C += x instanceof bq3 ? jq3.x((bq3) x) : jq3.B((String) x);
            i2++;
        }
        return C;
    }

    static int X(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return Y(list) + (size * jq3.C(i));
    }

    static int Y(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof cr3)) {
            int i2 = 0;
            while (i < size) {
                i2 += jq3.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        cr3 cr3Var = (cr3) list;
        int i3 = 0;
        while (i < size) {
            i3 += jq3.a(cr3Var.f(i));
            i++;
        }
        return i3;
    }

    static int Z(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return a0(list) + (size * jq3.C(i));
    }

    public static gt3 a() {
        return c;
    }

    static int a0(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof bs3)) {
            int i2 = 0;
            while (i < size) {
                i2 += jq3.b(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        bs3 bs3Var = (bs3) list;
        int i3 = 0;
        while (i < size) {
            i3 += jq3.b(bs3Var.a(i));
            i++;
        }
        return i3;
    }

    public static gt3 b() {
        return d;
    }

    public static gt3 b0() {
        return b;
    }

    static Object c(int i, List list, er3 er3Var, Object obj, gt3 gt3Var) {
        if (er3Var == null) {
            return obj;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!er3Var.a(intValue)) {
                    obj = d(i, intValue, obj, gt3Var);
                    it.remove();
                }
            }
            return obj;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int intValue2 = num.intValue();
            if (er3Var.a(intValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj = d(i, intValue2, obj, gt3Var);
            }
        }
        if (i2 == size) {
            return obj;
        }
        list.subList(i2, size).clear();
        return obj;
    }

    static Object d(int i, int i2, Object obj, gt3 gt3Var) {
        if (obj == null) {
            obj = gt3Var.e();
        }
        gt3Var.f(obj, i, i2);
        return obj;
    }

    static void e(oq3 oq3Var, Object obj, Object obj2) {
        oq3Var.a(obj2);
        throw null;
    }

    static void f(gt3 gt3Var, Object obj, Object obj2) {
        gt3Var.h(obj, gt3Var.d(gt3Var.c(obj), gt3Var.c(obj2)));
    }

    public static void g(Class cls) {
        Class cls2;
        if (!br3.class.isAssignableFrom(cls) && (cls2 = a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void h(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.j(i, list, z);
    }

    public static void i(int i, List list, zt3 zt3Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.d(i, list);
    }

    public static void j(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.B(i, list, z);
    }

    public static void k(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.p(i, list, z);
    }

    public static void l(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.m(i, list, z);
    }

    public static void m(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.u(i, list, z);
    }

    public static void n(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.E(i, list, z);
    }

    public static void o(int i, List list, zt3 zt3Var, xs3 xs3Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((kq3) zt3Var).a(i, list.get(i2), xs3Var);
        }
    }

    public static void p(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.n(i, list, z);
    }

    public static void q(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.y(i, list, z);
    }

    public static void r(int i, List list, zt3 zt3Var, xs3 xs3Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((kq3) zt3Var).q(i, list.get(i2), xs3Var);
        }
    }

    public static void s(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.A(i, list, z);
    }

    public static void t(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.c(i, list, z);
    }

    public static void u(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.x(i, list, z);
    }

    public static void v(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.H(i, list, z);
    }

    public static void w(int i, List list, zt3 zt3Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.s(i, list);
    }

    public static void x(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.l(i, list, z);
    }

    public static void y(int i, List list, zt3 zt3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zt3Var.z(i, list, z);
    }

    static boolean z(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
