package defpackage;

import defpackage.j61;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class mk2 {
    private static final Class a = A();
    private static final d83 b = B();
    private static final d83 c = new f83();

    private static Class A() {
        if (q72.d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static d83 B() {
        try {
            Class C = C();
            if (C == null) {
                return null;
            }
            return (d83) C.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class C() {
        if (q72.d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static void D(sn0 sn0Var, Object obj, Object obj2) {
        vo0 c2 = sn0Var.c(obj2);
        if (c2.j()) {
            return;
        }
        sn0Var.d(obj).p(c2);
    }

    static void E(gh1 gh1Var, Object obj, Object obj2, long j) {
        n83.O(obj, j, gh1Var.a(n83.z(obj, j), n83.z(obj2, j)));
    }

    static void F(d83 d83Var, Object obj, Object obj2) {
        d83Var.p(obj, d83Var.k(d83Var.g(obj), d83Var.g(obj2)));
    }

    public static void G(Class cls) {
        Class cls2;
        if (!bx0.class.isAssignableFrom(cls) && !q72.d && (cls2 = a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean H(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static Object I(Object obj, int i, int i2, Object obj2, d83 d83Var) {
        if (obj2 == null) {
            obj2 = d83Var.f(obj);
        }
        d83Var.e(obj2, i, i2);
        return obj2;
    }

    public static d83 J() {
        return b;
    }

    public static d83 K() {
        return c;
    }

    public static void L(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.B(i, list, z);
    }

    public static void M(int i, List list, kl3 kl3Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.O(i, list);
    }

    public static void N(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.M(i, list, z);
    }

    public static void O(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.L(i, list, z);
    }

    public static void P(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.z(i, list, z);
    }

    public static void Q(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.w(i, list, z);
    }

    public static void R(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.b(i, list, z);
    }

    public static void S(int i, List list, kl3 kl3Var, ck2 ck2Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.C(i, list, ck2Var);
    }

    public static void T(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.p(i, list, z);
    }

    public static void U(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.K(i, list, z);
    }

    public static void V(int i, List list, kl3 kl3Var, ck2 ck2Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.A(i, list, ck2Var);
    }

    public static void W(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.x(i, list, z);
    }

    public static void X(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.h(i, list, z);
    }

    public static void Y(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.I(i, list, z);
    }

    public static void Z(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.E(i, list, z);
    }

    static int a(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? w10.O(i) + w10.y(size) : size * w10.c(i, true);
    }

    public static void a0(int i, List list, kl3 kl3Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.l(i, list);
    }

    static int b(List list) {
        return list.size();
    }

    public static void b0(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.D(i, list, z);
    }

    static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int O = size * w10.O(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            O += w10.g((ni) list.get(i2));
        }
        return O;
    }

    public static void c0(int i, List list, kl3 kl3Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kl3Var.i(i, list, z);
    }

    static int d(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e = e(list);
        return z ? w10.O(i) + w10.y(e) : e + (size * w10.O(i));
    }

    static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += w10.k(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    static int f(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? w10.O(i) + w10.y(size * 4) : size * w10.l(i, 0);
    }

    static int g(List list) {
        return list.size() * 4;
    }

    static int h(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? w10.O(i) + w10.y(size * 8) : size * w10.n(i, 0L);
    }

    static int i(List list) {
        return list.size() * 8;
    }

    static int j(int i, List list, ck2 ck2Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += w10.r(i, (dk1) list.get(i3), ck2Var);
        }
        return i2;
    }

    static int k(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int l = l(list);
        return z ? w10.O(i) + w10.y(l) : l + (size * w10.O(i));
    }

    static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += w10.v(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    static int m(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        int n = n(list);
        return z ? w10.O(i) + w10.y(n) : n + (list.size() * w10.O(i));
    }

    static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += w10.x(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    static int o(int i, Object obj, ck2 ck2Var) {
        return w10.z(i, (dk1) obj, ck2Var);
    }

    static int p(int i, List list, ck2 ck2Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int O = w10.O(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            O += w10.B((dk1) list.get(i2), ck2Var);
        }
        return O;
    }

    static int q(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int r = r(list);
        return z ? w10.O(i) + w10.y(r) : r + (size * w10.O(i));
    }

    static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += w10.J(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    static int s(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int t = t(list);
        return z ? w10.O(i) + w10.y(t) : t + (size * w10.O(i));
    }

    static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += w10.L(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    static int u(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int O = w10.O(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            O += obj instanceof ni ? w10.g((ni) obj) : w10.N((String) obj);
        }
        return O;
    }

    static int v(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int w = w(list);
        return z ? w10.O(i) + w10.y(w) : w + (size * w10.O(i));
    }

    static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += w10.Q(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    static int x(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int y = y(list);
        return z ? w10.O(i) + w10.y(y) : y + (size * w10.O(i));
    }

    static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += w10.S(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    static Object z(Object obj, int i, List list, j61.a aVar, Object obj2, d83 d83Var) {
        if (aVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!aVar.a(intValue)) {
                    obj2 = I(obj, i, intValue, obj2, d83Var);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int intValue2 = num.intValue();
            if (aVar.a(intValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = I(obj, i, intValue2, obj2, d83Var);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }
}
