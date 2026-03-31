package defpackage;

import defpackage.j61;
import defpackage.kl3;
import defpackage.pg3;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class kk1 implements ck2 {
    private static final int[] r = new int[0];
    private static final Unsafe s = n83.A();
    private final int[] a;
    private final Object[] b;
    private final int c;
    private final int d;
    private final dk1 e;
    private final boolean f;
    private final boolean g;
    private final o72 h;
    private final boolean i;
    private final int[] j;
    private final int k;
    private final int l;
    private final au1 m;
    private final dc1 n;
    private final d83 o;
    private final sn0 p;
    private final gh1 q;

    private kk1(int[] iArr, Object[] objArr, int i, int i2, dk1 dk1Var, o72 o72Var, boolean z, int[] iArr2, int i3, int i4, au1 au1Var, dc1 dc1Var, d83 d83Var, sn0 sn0Var, gh1 gh1Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = dk1Var instanceof bx0;
        this.h = o72Var;
        this.f = sn0Var != null && sn0Var.e(dk1Var);
        this.i = z;
        this.j = iArr2;
        this.k = i3;
        this.l = i4;
        this.m = au1Var;
        this.n = dc1Var;
        this.o = d83Var;
        this.p = sn0Var;
        this.e = dk1Var;
        this.q = gh1Var;
    }

    private boolean A(Object obj, int i, int i2) {
        Map h = this.q.h(n83.z(obj, R(i)));
        if (h.isEmpty()) {
            return true;
        }
        if (this.q.c(r(i2)).c.d() != pg3.c.MESSAGE) {
            return true;
        }
        ck2 ck2Var = null;
        for (Object obj2 : h.values()) {
            if (ck2Var == null) {
                ck2Var = q72.a().c(obj2.getClass());
            }
            if (!ck2Var.c(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean B(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof bx0) {
            return ((bx0) obj).C();
        }
        return true;
    }

    private boolean C(Object obj, Object obj2, int i) {
        long Y = Y(i) & 1048575;
        return n83.w(obj, Y) == n83.w(obj2, Y);
    }

    private boolean D(Object obj, int i, int i2) {
        return n83.w(obj, (long) (Y(i2) & 1048575)) == i;
    }

    private static boolean E(int i) {
        return (i & 268435456) != 0;
    }

    private static long F(Object obj, long j) {
        return n83.x(obj, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:271:0x00a8, code lost:
    
        r0 = r10.k;
        r4 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x00ad, code lost:
    
        if (r0 >= r10.l) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x00af, code lost:
    
        r4 = r10.o(r2, r10.j[r0], r4, r5, r20);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x00c0, code lost:
    
        if (r4 == null) goto L327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x00c2, code lost:
    
        r5.o(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x06d2 A[Catch: all -> 0x06f3, TRY_LEAVE, TryCatch #8 {all -> 0x06f3, blocks: (B:43:0x06cc, B:45:0x06d2, B:58:0x06f7, B:59:0x06fc), top: B:42:0x06cc }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x072d A[LOOP:4: B:72:0x0729->B:74:0x072d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0740  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void G(defpackage.d83 r18, defpackage.sn0 r19, java.lang.Object r20, defpackage.wc2 r21, defpackage.rn0 r22) {
        /*
            Method dump skipped, instructions count: 2002
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk1.G(d83, sn0, java.lang.Object, wc2, rn0):void");
    }

    private final void H(Object obj, int i, Object obj2, rn0 rn0Var, wc2 wc2Var) {
        long R = R(k0(i));
        Object z = n83.z(obj, R);
        if (z == null) {
            z = this.q.e(obj2);
            n83.O(obj, R, z);
        } else if (this.q.g(z)) {
            Object e = this.q.e(obj2);
            this.q.a(e, z);
            n83.O(obj, R, e);
            z = e;
        }
        wc2Var.v(this.q.d(z), this.q.c(obj2), rn0Var);
    }

    private void I(Object obj, Object obj2, int i) {
        if (w(obj2, i)) {
            long R = R(k0(i));
            Unsafe unsafe = s;
            Object object = unsafe.getObject(obj2, R);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + Q(i) + " is present but null: " + obj2);
            }
            ck2 s2 = s(i);
            if (!w(obj, i)) {
                if (B(object)) {
                    Object h = s2.h();
                    s2.a(h, object);
                    unsafe.putObject(obj, R, h);
                } else {
                    unsafe.putObject(obj, R, object);
                }
                e0(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, R);
            if (!B(object2)) {
                Object h2 = s2.h();
                s2.a(h2, object2);
                unsafe.putObject(obj, R, h2);
                object2 = h2;
            }
            s2.a(object2, object);
        }
    }

    private void J(Object obj, Object obj2, int i) {
        int Q = Q(i);
        if (D(obj2, Q, i)) {
            long R = R(k0(i));
            Unsafe unsafe = s;
            Object object = unsafe.getObject(obj2, R);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + Q(i) + " is present but null: " + obj2);
            }
            ck2 s2 = s(i);
            if (!D(obj, Q, i)) {
                if (B(object)) {
                    Object h = s2.h();
                    s2.a(h, object);
                    unsafe.putObject(obj, R, h);
                } else {
                    unsafe.putObject(obj, R, object);
                }
                f0(obj, Q, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, R);
            if (!B(object2)) {
                Object h2 = s2.h();
                s2.a(h2, object2);
                unsafe.putObject(obj, R, h2);
                object2 = h2;
            }
            s2.a(object2, object);
        }
    }

    private void K(Object obj, Object obj2, int i) {
        int k0 = k0(i);
        long R = R(k0);
        int Q = Q(i);
        switch (j0(k0)) {
            case 0:
                if (w(obj2, i)) {
                    n83.K(obj, R, n83.u(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 1:
                if (w(obj2, i)) {
                    n83.L(obj, R, n83.v(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 2:
                if (w(obj2, i)) {
                    n83.N(obj, R, n83.x(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 3:
                if (w(obj2, i)) {
                    n83.N(obj, R, n83.x(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 4:
                if (w(obj2, i)) {
                    n83.M(obj, R, n83.w(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 5:
                if (w(obj2, i)) {
                    n83.N(obj, R, n83.x(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 6:
                if (w(obj2, i)) {
                    n83.M(obj, R, n83.w(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 7:
                if (w(obj2, i)) {
                    n83.E(obj, R, n83.p(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 8:
                if (w(obj2, i)) {
                    n83.O(obj, R, n83.z(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 9:
                I(obj, obj2, i);
                break;
            case 10:
                if (w(obj2, i)) {
                    n83.O(obj, R, n83.z(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 11:
                if (w(obj2, i)) {
                    n83.M(obj, R, n83.w(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 12:
                if (w(obj2, i)) {
                    n83.M(obj, R, n83.w(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 13:
                if (w(obj2, i)) {
                    n83.M(obj, R, n83.w(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 14:
                if (w(obj2, i)) {
                    n83.N(obj, R, n83.x(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 15:
                if (w(obj2, i)) {
                    n83.M(obj, R, n83.w(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 16:
                if (w(obj2, i)) {
                    n83.N(obj, R, n83.x(obj2, R));
                    e0(obj, i);
                    break;
                }
                break;
            case 17:
                I(obj, obj2, i);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.n.a(obj, obj2, R);
                break;
            case 50:
                mk2.E(this.q, obj, obj2, R);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (D(obj2, Q, i)) {
                    n83.O(obj, R, n83.z(obj2, R));
                    f0(obj, Q, i);
                    break;
                }
                break;
            case 60:
                J(obj, obj2, i);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (D(obj2, Q, i)) {
                    n83.O(obj, R, n83.z(obj2, R));
                    f0(obj, Q, i);
                    break;
                }
                break;
            case 68:
                J(obj, obj2, i);
                break;
        }
    }

    private Object L(Object obj, int i) {
        ck2 s2 = s(i);
        long R = R(k0(i));
        if (!w(obj, i)) {
            return s2.h();
        }
        Object object = s.getObject(obj, R);
        if (B(object)) {
            return object;
        }
        Object h = s2.h();
        if (object != null) {
            s2.a(h, object);
        }
        return h;
    }

    private Object M(Object obj, int i, int i2) {
        ck2 s2 = s(i2);
        if (!D(obj, i, i2)) {
            return s2.h();
        }
        Object object = s.getObject(obj, R(k0(i2)));
        if (B(object)) {
            return object;
        }
        Object h = s2.h();
        if (object != null) {
            s2.a(h, object);
        }
        return h;
    }

    static kk1 N(Class cls, bk1 bk1Var, au1 au1Var, dc1 dc1Var, d83 d83Var, sn0 sn0Var, gh1 gh1Var) {
        if (bk1Var instanceof pc2) {
            return P((pc2) bk1Var, au1Var, dc1Var, d83Var, sn0Var, gh1Var);
        }
        he3.a(bk1Var);
        return O(null, au1Var, dc1Var, d83Var, sn0Var, gh1Var);
    }

    static kk1 O(mv2 mv2Var, au1 au1Var, dc1 dc1Var, d83 d83Var, sn0 sn0Var, gh1 gh1Var) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static defpackage.kk1 P(defpackage.pc2 r33, defpackage.au1 r34, defpackage.dc1 r35, defpackage.d83 r36, defpackage.sn0 r37, defpackage.gh1 r38) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk1.P(pc2, au1, dc1, d83, sn0, gh1):kk1");
    }

    private int Q(int i) {
        return this.a[i];
    }

    private static long R(int i) {
        return i & 1048575;
    }

    private static boolean S(Object obj, long j) {
        return ((Boolean) n83.z(obj, j)).booleanValue();
    }

    private static double T(Object obj, long j) {
        return ((Double) n83.z(obj, j)).doubleValue();
    }

    private static float U(Object obj, long j) {
        return ((Float) n83.z(obj, j)).floatValue();
    }

    private static int V(Object obj, long j) {
        return ((Integer) n83.z(obj, j)).intValue();
    }

    private static long W(Object obj, long j) {
        return ((Long) n83.z(obj, j)).longValue();
    }

    private int X(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return g0(i, 0);
    }

    private int Y(int i) {
        return this.a[i + 2];
    }

    private void Z(Object obj, long j, wc2 wc2Var, ck2 ck2Var, rn0 rn0Var) {
        wc2Var.K(this.n.c(obj, j), ck2Var, rn0Var);
    }

    private void a0(Object obj, int i, wc2 wc2Var, ck2 ck2Var, rn0 rn0Var) {
        wc2Var.i(this.n.c(obj, R(i)), ck2Var, rn0Var);
    }

    private void b0(Object obj, int i, wc2 wc2Var) {
        if (v(i)) {
            n83.O(obj, R(i), wc2Var.M());
        } else if (this.g) {
            n83.O(obj, R(i), wc2Var.z());
        } else {
            n83.O(obj, R(i), wc2Var.D());
        }
    }

    private void c0(Object obj, int i, wc2 wc2Var) {
        if (v(i)) {
            wc2Var.C(this.n.c(obj, R(i)));
        } else {
            wc2Var.B(this.n.c(obj, R(i)));
        }
    }

    private static Field d0(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void e0(Object obj, int i) {
        int Y = Y(i);
        long j = 1048575 & Y;
        if (j == 1048575) {
            return;
        }
        n83.M(obj, j, (1 << (Y >>> 20)) | n83.w(obj, j));
    }

    private void f0(Object obj, int i, int i2) {
        n83.M(obj, Y(i2) & 1048575, i);
    }

    private int g0(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int Q = Q(i4);
            if (i == Q) {
                return i4;
            }
            if (i < Q) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private void h0(Object obj, int i, Object obj2) {
        s.putObject(obj, R(k0(i)), obj2);
        e0(obj, i);
    }

    private void i0(Object obj, int i, int i2, Object obj2) {
        s.putObject(obj, R(k0(i2)), obj2);
        f0(obj, i, i2);
    }

    private boolean j(Object obj, Object obj2, int i) {
        return w(obj, i) == w(obj2, i);
    }

    private static int j0(int i) {
        return (i & 267386880) >>> 20;
    }

    private static boolean k(Object obj, long j) {
        return n83.p(obj, j);
    }

    private int k0(int i) {
        return this.a[i + 1];
    }

    private static void l(Object obj) {
        if (B(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void l0(java.lang.Object r19, defpackage.kl3 r20) {
        /*
            Method dump skipped, instructions count: 1424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk1.l0(java.lang.Object, kl3):void");
    }

    private static double m(Object obj, long j) {
        return n83.u(obj, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:275:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m0(java.lang.Object r11, defpackage.kl3 r12) {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk1.m0(java.lang.Object, kl3):void");
    }

    private boolean n(Object obj, Object obj2, int i) {
        int k0 = k0(i);
        long R = R(k0);
        switch (j0(k0)) {
            case 0:
                if (!j(obj, obj2, i) || Double.doubleToLongBits(n83.u(obj, R)) != Double.doubleToLongBits(n83.u(obj2, R))) {
                }
                break;
            case 1:
                if (!j(obj, obj2, i) || Float.floatToIntBits(n83.v(obj, R)) != Float.floatToIntBits(n83.v(obj2, R))) {
                }
                break;
            case 2:
                if (!j(obj, obj2, i) || n83.x(obj, R) != n83.x(obj2, R)) {
                }
                break;
            case 3:
                if (!j(obj, obj2, i) || n83.x(obj, R) != n83.x(obj2, R)) {
                }
                break;
            case 4:
                if (!j(obj, obj2, i) || n83.w(obj, R) != n83.w(obj2, R)) {
                }
                break;
            case 5:
                if (!j(obj, obj2, i) || n83.x(obj, R) != n83.x(obj2, R)) {
                }
                break;
            case 6:
                if (!j(obj, obj2, i) || n83.w(obj, R) != n83.w(obj2, R)) {
                }
                break;
            case 7:
                if (!j(obj, obj2, i) || n83.p(obj, R) != n83.p(obj2, R)) {
                }
                break;
            case 8:
                if (!j(obj, obj2, i) || !mk2.H(n83.z(obj, R), n83.z(obj2, R))) {
                }
                break;
            case 9:
                if (!j(obj, obj2, i) || !mk2.H(n83.z(obj, R), n83.z(obj2, R))) {
                }
                break;
            case 10:
                if (!j(obj, obj2, i) || !mk2.H(n83.z(obj, R), n83.z(obj2, R))) {
                }
                break;
            case 11:
                if (!j(obj, obj2, i) || n83.w(obj, R) != n83.w(obj2, R)) {
                }
                break;
            case 12:
                if (!j(obj, obj2, i) || n83.w(obj, R) != n83.w(obj2, R)) {
                }
                break;
            case 13:
                if (!j(obj, obj2, i) || n83.w(obj, R) != n83.w(obj2, R)) {
                }
                break;
            case 14:
                if (!j(obj, obj2, i) || n83.x(obj, R) != n83.x(obj2, R)) {
                }
                break;
            case 15:
                if (!j(obj, obj2, i) || n83.w(obj, R) != n83.w(obj2, R)) {
                }
                break;
            case 16:
                if (!j(obj, obj2, i) || n83.x(obj, R) != n83.x(obj2, R)) {
                }
                break;
            case 17:
                if (!j(obj, obj2, i) || !mk2.H(n83.z(obj, R), n83.z(obj2, R))) {
                }
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                if (!C(obj, obj2, i) || !mk2.H(n83.z(obj, R), n83.z(obj2, R))) {
                }
                break;
        }
        return true;
    }

    private void n0(kl3 kl3Var, int i, Object obj, int i2) {
        if (obj != null) {
            kl3Var.s(i, this.q.c(r(i2)), this.q.h(obj));
        }
    }

    private Object o(Object obj, int i, Object obj2, d83 d83Var, Object obj3) {
        Q(i);
        if (n83.z(obj, R(k0(i))) == null) {
            return obj2;
        }
        q(i);
        return obj2;
    }

    private void o0(int i, Object obj, kl3 kl3Var) {
        if (obj instanceof String) {
            kl3Var.m(i, (String) obj);
        } else {
            kl3Var.e(i, (ni) obj);
        }
    }

    private static float p(Object obj, long j) {
        return n83.v(obj, j);
    }

    private void p0(d83 d83Var, Object obj, kl3 kl3Var) {
        d83Var.t(d83Var.g(obj), kl3Var);
    }

    private j61.a q(int i) {
        he3.a(this.b[((i / 3) * 2) + 1]);
        return null;
    }

    private Object r(int i) {
        return this.b[(i / 3) * 2];
    }

    private ck2 s(int i) {
        int i2 = (i / 3) * 2;
        ck2 ck2Var = (ck2) this.b[i2];
        if (ck2Var != null) {
            return ck2Var;
        }
        ck2 c = q72.a().c((Class) this.b[i2 + 1]);
        this.b[i2] = c;
        return c;
    }

    private int t(d83 d83Var, Object obj) {
        return d83Var.h(d83Var.g(obj));
    }

    private static int u(Object obj, long j) {
        return n83.w(obj, j);
    }

    private static boolean v(int i) {
        return (i & 536870912) != 0;
    }

    private boolean w(Object obj, int i) {
        boolean equals;
        int Y = Y(i);
        long j = 1048575 & Y;
        if (j != 1048575) {
            return (n83.w(obj, j) & (1 << (Y >>> 20))) != 0;
        }
        int k0 = k0(i);
        long R = R(k0);
        switch (j0(k0)) {
            case 0:
                return Double.doubleToRawLongBits(n83.u(obj, R)) != 0;
            case 1:
                return Float.floatToRawIntBits(n83.v(obj, R)) != 0;
            case 2:
                return n83.x(obj, R) != 0;
            case 3:
                return n83.x(obj, R) != 0;
            case 4:
                return n83.w(obj, R) != 0;
            case 5:
                return n83.x(obj, R) != 0;
            case 6:
                return n83.w(obj, R) != 0;
            case 7:
                return n83.p(obj, R);
            case 8:
                Object z = n83.z(obj, R);
                if (z instanceof String) {
                    equals = ((String) z).isEmpty();
                    break;
                } else {
                    if (!(z instanceof ni)) {
                        throw new IllegalArgumentException();
                    }
                    equals = ni.n.equals(z);
                    break;
                }
            case 9:
                return n83.z(obj, R) != null;
            case 10:
                equals = ni.n.equals(n83.z(obj, R));
                break;
            case 11:
                return n83.w(obj, R) != 0;
            case 12:
                return n83.w(obj, R) != 0;
            case 13:
                return n83.w(obj, R) != 0;
            case 14:
                return n83.x(obj, R) != 0;
            case 15:
                return n83.w(obj, R) != 0;
            case 16:
                return n83.x(obj, R) != 0;
            case 17:
                return n83.z(obj, R) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !equals;
    }

    private boolean x(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? w(obj, i) : (i3 & i4) != 0;
    }

    private static boolean y(Object obj, int i, ck2 ck2Var) {
        return ck2Var.c(n83.z(obj, R(i)));
    }

    private boolean z(Object obj, int i, int i2) {
        List list = (List) n83.z(obj, R(i));
        if (list.isEmpty()) {
            return true;
        }
        ck2 s2 = s(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!s2.c(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.ck2
    public void a(Object obj, Object obj2) {
        l(obj);
        obj2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            K(obj, obj2, i);
        }
        mk2.F(this.o, obj, obj2);
        if (this.f) {
            mk2.D(this.p, obj, obj2);
        }
    }

    @Override // defpackage.ck2
    public void b(Object obj) {
        if (B(obj)) {
            if (obj instanceof bx0) {
                bx0 bx0Var = (bx0) obj;
                bx0Var.m();
                bx0Var.l();
                bx0Var.E();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int k0 = k0(i);
                long R = R(k0);
                int j0 = j0(k0);
                if (j0 != 9) {
                    if (j0 != 60 && j0 != 68) {
                        switch (j0) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.n.b(obj, R);
                                break;
                            case 50:
                                Unsafe unsafe = s;
                                Object object = unsafe.getObject(obj, R);
                                if (object != null) {
                                    unsafe.putObject(obj, R, this.q.b(object));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (D(obj, Q(i), i)) {
                        s(i).b(s.getObject(obj, R));
                    }
                }
                if (w(obj, i)) {
                    s(i).b(s.getObject(obj, R));
                }
            }
            this.o.j(obj);
            if (this.f) {
                this.p.f(obj);
            }
        }
    }

    @Override // defpackage.ck2
    public final boolean c(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.k) {
            int i6 = this.j[i4];
            int Q = Q(i6);
            int k0 = k0(i6);
            int i7 = this.a[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i5 = s.getInt(obj, i8);
                }
                i2 = i5;
                i = i8;
            } else {
                i = i3;
                i2 = i5;
            }
            Object obj2 = obj;
            if (E(k0) && !x(obj2, i6, i, i2, i9)) {
                return false;
            }
            int j0 = j0(k0);
            if (j0 != 9 && j0 != 17) {
                if (j0 != 27) {
                    if (j0 == 60 || j0 == 68) {
                        if (D(obj2, Q, i6) && !y(obj2, k0, s(i6))) {
                            return false;
                        }
                    } else if (j0 != 49) {
                        if (j0 == 50 && !A(obj2, k0, i6)) {
                            return false;
                        }
                    }
                }
                if (!z(obj2, k0, i6)) {
                    return false;
                }
            } else if (x(obj2, i6, i, i2, i9) && !y(obj2, k0, s(i6))) {
                return false;
            }
            i4++;
            obj = obj2;
            i3 = i;
            i5 = i2;
        }
        return !this.f || this.p.c(obj).k();
    }

    @Override // defpackage.ck2
    public void d(Object obj, wc2 wc2Var, rn0 rn0Var) {
        rn0Var.getClass();
        l(obj);
        G(this.o, this.p, obj, wc2Var, rn0Var);
    }

    @Override // defpackage.ck2
    public boolean e(Object obj, Object obj2) {
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            if (!n(obj, obj2, i)) {
                return false;
            }
        }
        if (!this.o.g(obj).equals(this.o.g(obj2))) {
            return false;
        }
        if (this.f) {
            return this.p.c(obj).equals(this.p.c(obj2));
        }
        return true;
    }

    @Override // defpackage.ck2
    public void f(Object obj, kl3 kl3Var) {
        if (kl3Var.k() == kl3.a.DESCENDING) {
            m0(obj, kl3Var);
        } else {
            l0(obj, kl3Var);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.ck2
    public int g(Object obj) {
        int i;
        int h;
        int p;
        int w;
        int i2;
        int O;
        int Q;
        kk1 kk1Var = this;
        Object obj2 = obj;
        Unsafe unsafe = s;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i4 < kk1Var.a.length) {
            int k0 = kk1Var.k0(i4);
            int j0 = j0(k0);
            int Q2 = kk1Var.Q(i4);
            int i8 = kk1Var.a[i4 + 2];
            int i9 = i8 & i3;
            if (j0 <= 17) {
                if (i9 != i7) {
                    i5 = i9 == i3 ? 0 : unsafe.getInt(obj2, i9);
                    i7 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            int i10 = i6;
            long R = R(k0);
            if (j0 < wo0.a0.d() || j0 > wo0.n0.d()) {
                i9 = 0;
            }
            switch (j0) {
                case 0:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        h = w10.h(Q2, 0.0d);
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 1:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        p = w10.p(Q2, 0.0f);
                        i6 = i10 + p;
                        kk1Var = this;
                        obj2 = obj;
                        break;
                    }
                    kk1Var = this;
                    obj2 = obj;
                    i6 = i10;
                    break;
                case 2:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        w = w10.w(Q2, unsafe.getLong(obj2, R));
                        i6 = i10 + w;
                        kk1Var = this;
                        break;
                    }
                    kk1Var = this;
                    i6 = i10;
                    break;
                case 3:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        w = w10.R(Q2, unsafe.getLong(obj2, R));
                        i6 = i10 + w;
                        kk1Var = this;
                        break;
                    }
                    kk1Var = this;
                    i6 = i10;
                    break;
                case 4:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        w = w10.u(Q2, unsafe.getInt(obj2, R));
                        i6 = i10 + w;
                        kk1Var = this;
                        break;
                    }
                    kk1Var = this;
                    i6 = i10;
                    break;
                case 5:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        p = w10.n(Q2, 0L);
                        i6 = i10 + p;
                        kk1Var = this;
                        obj2 = obj;
                        break;
                    }
                    kk1Var = this;
                    obj2 = obj;
                    i6 = i10;
                    break;
                case 6:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        p = w10.l(Q2, 0);
                        i6 = i10 + p;
                        kk1Var = this;
                        obj2 = obj;
                        break;
                    }
                    kk1Var = this;
                    obj2 = obj;
                    i6 = i10;
                    break;
                case 7:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        p = w10.c(Q2, true);
                        i6 = i10 + p;
                        kk1Var = this;
                        obj2 = obj;
                        break;
                    }
                    kk1Var = this;
                    obj2 = obj;
                    i6 = i10;
                    break;
                case 8:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        Object object = unsafe.getObject(obj2, R);
                        w = object instanceof ni ? w10.f(Q2, (ni) object) : w10.M(Q2, (String) object);
                        i6 = i10 + w;
                        kk1Var = this;
                        break;
                    }
                    kk1Var = this;
                    i6 = i10;
                    break;
                case 9:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        h = mk2.o(Q2, unsafe.getObject(obj2, R), kk1Var.s(i4));
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 10:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        w = w10.f(Q2, (ni) unsafe.getObject(obj2, R));
                        i6 = i10 + w;
                        kk1Var = this;
                        break;
                    }
                    kk1Var = this;
                    i6 = i10;
                    break;
                case 11:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        w = w10.P(Q2, unsafe.getInt(obj2, R));
                        i6 = i10 + w;
                        kk1Var = this;
                        break;
                    }
                    kk1Var = this;
                    i6 = i10;
                    break;
                case 12:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        w = w10.j(Q2, unsafe.getInt(obj2, R));
                        i6 = i10 + w;
                        kk1Var = this;
                        break;
                    }
                    kk1Var = this;
                    i6 = i10;
                    break;
                case 13:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        p = w10.E(Q2, 0);
                        i6 = i10 + p;
                        kk1Var = this;
                        obj2 = obj;
                        break;
                    }
                    kk1Var = this;
                    obj2 = obj;
                    i6 = i10;
                    break;
                case 14:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        p = w10.G(Q2, 0L);
                        i6 = i10 + p;
                        kk1Var = this;
                        obj2 = obj;
                        break;
                    }
                    kk1Var = this;
                    obj2 = obj;
                    i6 = i10;
                    break;
                case 15:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        w = w10.I(Q2, unsafe.getInt(obj2, R));
                        i6 = i10 + w;
                        kk1Var = this;
                        break;
                    }
                    kk1Var = this;
                    i6 = i10;
                    break;
                case 16:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        w = w10.K(Q2, unsafe.getLong(obj2, R));
                        i6 = i10 + w;
                        kk1Var = this;
                        break;
                    }
                    kk1Var = this;
                    i6 = i10;
                    break;
                case 17:
                    if (kk1Var.x(obj2, i4, i7, i5, i)) {
                        h = w10.r(Q2, (dk1) unsafe.getObject(obj2, R), kk1Var.s(i4));
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 18:
                    h = mk2.h(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 19:
                    h = mk2.f(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 20:
                    h = mk2.m(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 21:
                    h = mk2.x(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 22:
                    h = mk2.k(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 23:
                    h = mk2.h(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 24:
                    h = mk2.f(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 25:
                    h = mk2.a(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 26:
                    h = mk2.u(Q2, (List) unsafe.getObject(obj2, R));
                    i6 = i10 + h;
                    break;
                case 27:
                    h = mk2.p(Q2, (List) unsafe.getObject(obj2, R), kk1Var.s(i4));
                    i6 = i10 + h;
                    break;
                case 28:
                    h = mk2.c(Q2, (List) unsafe.getObject(obj2, R));
                    i6 = i10 + h;
                    break;
                case 29:
                    h = mk2.v(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 30:
                    h = mk2.d(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 31:
                    h = mk2.f(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 32:
                    h = mk2.h(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 33:
                    h = mk2.q(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 34:
                    h = mk2.s(Q2, (List) unsafe.getObject(obj2, R), false);
                    i6 = i10 + h;
                    break;
                case 35:
                    i2 = mk2.i((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 36:
                    i2 = mk2.g((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 37:
                    i2 = mk2.n((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 38:
                    i2 = mk2.y((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 39:
                    i2 = mk2.l((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 40:
                    i2 = mk2.i((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 41:
                    i2 = mk2.g((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 42:
                    i2 = mk2.b((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 43:
                    i2 = mk2.w((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 44:
                    i2 = mk2.e((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 45:
                    i2 = mk2.g((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 46:
                    i2 = mk2.i((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 47:
                    i2 = mk2.r((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 48:
                    i2 = mk2.t((List) unsafe.getObject(obj2, R));
                    if (i2 > 0) {
                        if (kk1Var.i) {
                            unsafe.putInt(obj2, i9, i2);
                        }
                        O = w10.O(Q2);
                        Q = w10.Q(i2);
                        i6 = i10 + O + Q + i2;
                        break;
                    }
                    i6 = i10;
                    break;
                case 49:
                    h = mk2.j(Q2, (List) unsafe.getObject(obj2, R), kk1Var.s(i4));
                    i6 = i10 + h;
                    break;
                case 50:
                    h = kk1Var.q.f(Q2, unsafe.getObject(obj2, R), kk1Var.r(i4));
                    i6 = i10 + h;
                    break;
                case 51:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.h(Q2, 0.0d);
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 52:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.p(Q2, 0.0f);
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 53:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.w(Q2, W(obj2, R));
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 54:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.R(Q2, W(obj2, R));
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 55:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.u(Q2, V(obj2, R));
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 56:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.n(Q2, 0L);
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 57:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.l(Q2, 0);
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 58:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.c(Q2, true);
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 59:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        Object object2 = unsafe.getObject(obj2, R);
                        h = object2 instanceof ni ? w10.f(Q2, (ni) object2) : w10.M(Q2, (String) object2);
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 60:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = mk2.o(Q2, unsafe.getObject(obj2, R), kk1Var.s(i4));
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 61:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.f(Q2, (ni) unsafe.getObject(obj2, R));
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 62:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.P(Q2, V(obj2, R));
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 63:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.j(Q2, V(obj2, R));
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 64:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.E(Q2, 0);
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 65:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.G(Q2, 0L);
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 66:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.I(Q2, V(obj2, R));
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 67:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.K(Q2, W(obj2, R));
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                case 68:
                    if (kk1Var.D(obj2, Q2, i4)) {
                        h = w10.r(Q2, (dk1) unsafe.getObject(obj2, R), kk1Var.s(i4));
                        i6 = i10 + h;
                        break;
                    }
                    i6 = i10;
                    break;
                default:
                    i6 = i10;
                    break;
            }
            i4 += 3;
            i3 = 1048575;
        }
        int t = i6 + kk1Var.t(kk1Var.o, obj2);
        return kk1Var.f ? t + kk1Var.p.c(obj2).h() : t;
    }

    @Override // defpackage.ck2
    public Object h() {
        return this.m.a(this.e);
    }

    @Override // defpackage.ck2
    public int i(Object obj) {
        int i;
        int f;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int k0 = k0(i3);
            int Q = Q(i3);
            long R = R(k0);
            int i4 = 37;
            switch (j0(k0)) {
                case 0:
                    i = i2 * 53;
                    f = j61.f(Double.doubleToLongBits(n83.u(obj, R)));
                    i2 = i + f;
                    break;
                case 1:
                    i = i2 * 53;
                    f = Float.floatToIntBits(n83.v(obj, R));
                    i2 = i + f;
                    break;
                case 2:
                    i = i2 * 53;
                    f = j61.f(n83.x(obj, R));
                    i2 = i + f;
                    break;
                case 3:
                    i = i2 * 53;
                    f = j61.f(n83.x(obj, R));
                    i2 = i + f;
                    break;
                case 4:
                    i = i2 * 53;
                    f = n83.w(obj, R);
                    i2 = i + f;
                    break;
                case 5:
                    i = i2 * 53;
                    f = j61.f(n83.x(obj, R));
                    i2 = i + f;
                    break;
                case 6:
                    i = i2 * 53;
                    f = n83.w(obj, R);
                    i2 = i + f;
                    break;
                case 7:
                    i = i2 * 53;
                    f = j61.c(n83.p(obj, R));
                    i2 = i + f;
                    break;
                case 8:
                    i = i2 * 53;
                    f = ((String) n83.z(obj, R)).hashCode();
                    i2 = i + f;
                    break;
                case 9:
                    Object z = n83.z(obj, R);
                    if (z != null) {
                        i4 = z.hashCode();
                    }
                    i2 = (i2 * 53) + i4;
                    break;
                case 10:
                    i = i2 * 53;
                    f = n83.z(obj, R).hashCode();
                    i2 = i + f;
                    break;
                case 11:
                    i = i2 * 53;
                    f = n83.w(obj, R);
                    i2 = i + f;
                    break;
                case 12:
                    i = i2 * 53;
                    f = n83.w(obj, R);
                    i2 = i + f;
                    break;
                case 13:
                    i = i2 * 53;
                    f = n83.w(obj, R);
                    i2 = i + f;
                    break;
                case 14:
                    i = i2 * 53;
                    f = j61.f(n83.x(obj, R));
                    i2 = i + f;
                    break;
                case 15:
                    i = i2 * 53;
                    f = n83.w(obj, R);
                    i2 = i + f;
                    break;
                case 16:
                    i = i2 * 53;
                    f = j61.f(n83.x(obj, R));
                    i2 = i + f;
                    break;
                case 17:
                    Object z2 = n83.z(obj, R);
                    if (z2 != null) {
                        i4 = z2.hashCode();
                    }
                    i2 = (i2 * 53) + i4;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    f = n83.z(obj, R).hashCode();
                    i2 = i + f;
                    break;
                case 50:
                    i = i2 * 53;
                    f = n83.z(obj, R).hashCode();
                    i2 = i + f;
                    break;
                case 51:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = j61.f(Double.doubleToLongBits(T(obj, R)));
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = Float.floatToIntBits(U(obj, R));
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = j61.f(W(obj, R));
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = j61.f(W(obj, R));
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = V(obj, R);
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = j61.f(W(obj, R));
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = V(obj, R);
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = j61.c(S(obj, R));
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = ((String) n83.z(obj, R)).hashCode();
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = n83.z(obj, R).hashCode();
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = n83.z(obj, R).hashCode();
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = V(obj, R);
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = V(obj, R);
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = V(obj, R);
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = j61.f(W(obj, R));
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = V(obj, R);
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = j61.f(W(obj, R));
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (D(obj, Q, i3)) {
                        i = i2 * 53;
                        f = n83.z(obj, R).hashCode();
                        i2 = i + f;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i2 * 53) + this.o.g(obj).hashCode();
        return this.f ? (hashCode * 53) + this.p.c(obj).hashCode() : hashCode;
    }
}
