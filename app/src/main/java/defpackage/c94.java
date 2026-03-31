package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class c94 {
    private static final Class a;
    private static final j94 b;
    private static final j94 c;
    private static final j94 d;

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
        d = new l94();
    }

    static int A(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (m64.a(i << 3) + 1);
    }

    static void B(k84 k84Var, Object obj, Object obj2, long j) {
        t94.x(obj, j, k84.b(t94.k(obj, j), t94.k(obj2, j)));
    }

    private static j94 C(boolean z) {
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
            return (j94) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
        int C = size * m64.C(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            C += m64.x((e64) list.get(i2));
        }
        return C;
    }

    static int F(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return G(list) + (size * m64.C(i));
    }

    static int G(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof f74)) {
            int i2 = 0;
            while (i < size) {
                i2 += m64.z(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        f74 f74Var = (f74) list;
        int i3 = 0;
        while (i < size) {
            i3 += m64.z(f74Var.d(i));
            i++;
        }
        return i3;
    }

    static int H(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (m64.a(i << 3) + 4);
    }

    static int I(List list) {
        return list.size() * 4;
    }

    static int J(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (m64.a(i << 3) + 8);
    }

    static int K(List list) {
        return list.size() * 8;
    }

    static int L(int i, List list, a94 a94Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += m64.y(i, (p84) list.get(i3), a94Var);
        }
        return i2;
    }

    static int M(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return N(list) + (size * m64.C(i));
    }

    static int N(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof f74)) {
            int i2 = 0;
            while (i < size) {
                i2 += m64.z(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        f74 f74Var = (f74) list;
        int i3 = 0;
        while (i < size) {
            i3 += m64.z(f74Var.d(i));
            i++;
        }
        return i3;
    }

    static int O(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return P(list) + (list.size() * m64.C(i));
    }

    static int P(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof e84)) {
            int i2 = 0;
            while (i < size) {
                i2 += m64.b(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        e84 e84Var = (e84) list;
        int i3 = 0;
        while (i < size) {
            i3 += m64.b(e84Var.j(i));
            i++;
        }
        return i3;
    }

    static int Q(int i, Object obj, a94 a94Var) {
        return m64.a(i << 3) + m64.A((p84) obj, a94Var);
    }

    static int R(int i, List list, a94 a94Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int C = m64.C(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            C += m64.A((p84) list.get(i2), a94Var);
        }
        return C;
    }

    static int S(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return T(list) + (size * m64.C(i));
    }

    static int T(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof f74)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += m64.a((intValue >> 31) ^ (intValue + intValue));
                i++;
            }
            return i2;
        }
        f74 f74Var = (f74) list;
        int i3 = 0;
        while (i < size) {
            int d2 = f74Var.d(i);
            i3 += m64.a((d2 >> 31) ^ (d2 + d2));
            i++;
        }
        return i3;
    }

    static int U(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return V(list) + (size * m64.C(i));
    }

    static int V(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof e84)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += m64.b((longValue >> 63) ^ (longValue + longValue));
                i++;
            }
            return i2;
        }
        e84 e84Var = (e84) list;
        int i3 = 0;
        while (i < size) {
            long j = e84Var.j(i);
            i3 += m64.b((j >> 63) ^ (j + j));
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
        int C = m64.C(i) * size;
        if (!(list instanceof q74)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                C += obj instanceof e64 ? m64.x((e64) obj) : m64.B((String) obj);
                i2++;
            }
            return C;
        }
        q74 q74Var = (q74) list;
        while (i2 < size) {
            Object E = q74Var.E(i2);
            C += E instanceof e64 ? m64.x((e64) E) : m64.B((String) E);
            i2++;
        }
        return C;
    }

    static int X(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return Y(list) + (size * m64.C(i));
    }

    static int Y(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof f74)) {
            int i2 = 0;
            while (i < size) {
                i2 += m64.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        f74 f74Var = (f74) list;
        int i3 = 0;
        while (i < size) {
            i3 += m64.a(f74Var.d(i));
            i++;
        }
        return i3;
    }

    static int Z(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return a0(list) + (size * m64.C(i));
    }

    public static j94 a() {
        return c;
    }

    static int a0(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof e84)) {
            int i2 = 0;
            while (i < size) {
                i2 += m64.b(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        e84 e84Var = (e84) list;
        int i3 = 0;
        while (i < size) {
            i3 += m64.b(e84Var.j(i));
            i++;
        }
        return i3;
    }

    public static j94 b() {
        return d;
    }

    public static j94 b0() {
        return b;
    }

    static Object c(int i, List list, h74 h74Var, Object obj, j94 j94Var) {
        if (h74Var == null) {
            return obj;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!h74Var.j(intValue)) {
                    obj = d(i, intValue, obj, j94Var);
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
            if (h74Var.j(intValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj = d(i, intValue2, obj, j94Var);
            }
        }
        if (i2 == size) {
            return obj;
        }
        list.subList(i2, size).clear();
        return obj;
    }

    static Object d(int i, int i2, Object obj, j94 j94Var) {
        if (obj == null) {
            obj = j94Var.e();
        }
        j94Var.f(obj, i, i2);
        return obj;
    }

    static void e(r64 r64Var, Object obj, Object obj2) {
        r64Var.a(obj2);
        throw null;
    }

    static void f(j94 j94Var, Object obj, Object obj2) {
        j94Var.h(obj, j94Var.d(j94Var.c(obj), j94Var.c(obj2)));
    }

    public static void g(Class cls) {
        Class cls2;
        if (!e74.class.isAssignableFrom(cls) && (cls2 = a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void h(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.j(i, list, z);
    }

    public static void i(int i, List list, ca4 ca4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.d(i, list);
    }

    public static void j(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.B(i, list, z);
    }

    public static void k(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.p(i, list, z);
    }

    public static void l(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.m(i, list, z);
    }

    public static void m(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.u(i, list, z);
    }

    public static void n(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.E(i, list, z);
    }

    public static void o(int i, List list, ca4 ca4Var, a94 a94Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((n64) ca4Var).a(i, list.get(i2), a94Var);
        }
    }

    public static void p(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.n(i, list, z);
    }

    public static void q(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.y(i, list, z);
    }

    public static void r(int i, List list, ca4 ca4Var, a94 a94Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((n64) ca4Var).q(i, list.get(i2), a94Var);
        }
    }

    public static void s(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.A(i, list, z);
    }

    public static void t(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.c(i, list, z);
    }

    public static void u(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.x(i, list, z);
    }

    public static void v(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.H(i, list, z);
    }

    public static void w(int i, List list, ca4 ca4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.s(i, list);
    }

    public static void x(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.l(i, list, z);
    }

    public static void y(int i, List list, ca4 ca4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ca4Var.z(i, list, z);
    }

    static boolean z(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
