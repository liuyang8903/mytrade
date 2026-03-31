package defpackage;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class s84 implements a94 {
    private static final int[] p = new int[0];
    private static final Unsafe q = t94.l();
    private final int[] a;
    private final Object[] b;
    private final int c;
    private final int d;
    private final p84 e;
    private final boolean f;
    private final boolean g;
    private final int[] h;
    private final int i;
    private final int j;
    private final y74 k;
    private final j94 l;
    private final r64 m;
    private final u84 n;
    private final k84 o;

    private s84(int[] iArr, Object[] objArr, int i, int i2, p84 p84Var, boolean z, boolean z2, int[] iArr2, int i3, int i4, u84 u84Var, y74 y74Var, j94 j94Var, r64 r64Var, k84 k84Var, byte[] bArr) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = z;
        boolean z3 = false;
        if (r64Var != null && r64Var.c(p84Var)) {
            z3 = true;
        }
        this.f = z3;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.n = u84Var;
        this.k = y74Var;
        this.l = j94Var;
        this.m = r64Var;
        this.e = p84Var;
        this.o = k84Var;
    }

    private final boolean A(Object obj, int i, int i2) {
        return t94.h(obj, (long) (S(i2) & 1048575)) == i;
    }

    private static boolean B(Object obj, long j) {
        return ((Boolean) t94.k(obj, j)).booleanValue();
    }

    private static final void C(int i, Object obj, ca4 ca4Var) {
        if (obj instanceof String) {
            ca4Var.h(i, (String) obj);
        } else {
            ca4Var.F(i, (e64) obj);
        }
    }

    static k94 E(Object obj) {
        e74 e74Var = (e74) obj;
        k94 k94Var = e74Var.zzc;
        if (k94Var != k94.c()) {
            return k94Var;
        }
        k94 e = k94.e();
        e74Var.zzc = e;
        return e;
    }

    static s84 F(Class cls, m84 m84Var, u84 u84Var, y74 y74Var, j94 j94Var, r64 r64Var, k84 k84Var) {
        if (m84Var instanceof z84) {
            return G((z84) m84Var, u84Var, y74Var, j94Var, r64Var, k84Var);
        }
        he3.a(m84Var);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0263  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static defpackage.s84 G(defpackage.z84 r34, defpackage.u84 r35, defpackage.y74 r36, defpackage.j94 r37, defpackage.r64 r38, defpackage.k84 r39) {
        /*
            Method dump skipped, instructions count: 995
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s84.G(z84, u84, y74, j94, r64, k84):s84");
    }

    private static double H(Object obj, long j) {
        return ((Double) t94.k(obj, j)).doubleValue();
    }

    private static float I(Object obj, long j) {
        return ((Float) t94.k(obj, j)).floatValue();
    }

    private final int J(Object obj) {
        int i;
        int a;
        int a2;
        int a3;
        int b;
        int a4;
        int z;
        int a5;
        int a6;
        int f;
        int a7;
        int Q;
        int C;
        int a8;
        int i2;
        Unsafe unsafe = q;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        for (int i6 = 0; i6 < this.a.length; i6 += 3) {
            int k = k(i6);
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int j = j(k);
            if (j <= 17) {
                int i8 = iArr[i6 + 2];
                int i9 = i8 & 1048575;
                i = 1 << (i8 >>> 20);
                if (i9 != i5) {
                    i4 = unsafe.getInt(obj, i9);
                    i5 = i9;
                }
            } else {
                i = 0;
            }
            long j2 = k & 1048575;
            switch (j) {
                case 0:
                    if ((i4 & i) != 0) {
                        a = m64.a(i7 << 3);
                        Q = a + 8;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i4 & i) != 0) {
                        a2 = m64.a(i7 << 3);
                        Q = a2 + 4;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i4 & i) != 0) {
                        long j3 = unsafe.getLong(obj, j2);
                        a3 = m64.a(i7 << 3);
                        b = m64.b(j3);
                        i3 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i4 & i) != 0) {
                        long j4 = unsafe.getLong(obj, j2);
                        a3 = m64.a(i7 << 3);
                        b = m64.b(j4);
                        i3 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i4 & i) != 0) {
                        int i10 = unsafe.getInt(obj, j2);
                        a4 = m64.a(i7 << 3);
                        z = m64.z(i10);
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i4 & i) != 0) {
                        a = m64.a(i7 << 3);
                        Q = a + 8;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i4 & i) != 0) {
                        a2 = m64.a(i7 << 3);
                        Q = a2 + 4;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i4 & i) != 0) {
                        a5 = m64.a(i7 << 3);
                        Q = a5 + 1;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if ((i4 & i) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof e64) {
                            a6 = m64.a(i7 << 3);
                            f = ((e64) object).f();
                            a7 = m64.a(f);
                            i2 = a6 + a7 + f;
                            i3 += i2;
                            break;
                        } else {
                            a4 = m64.a(i7 << 3);
                            z = m64.B((String) object);
                            i2 = a4 + z;
                            i3 += i2;
                        }
                    }
                case 9:
                    if ((i4 & i) != 0) {
                        Q = c94.Q(i7, unsafe.getObject(obj, j2), n(i6));
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i4 & i) != 0) {
                        e64 e64Var = (e64) unsafe.getObject(obj, j2);
                        a6 = m64.a(i7 << 3);
                        f = e64Var.f();
                        a7 = m64.a(f);
                        i2 = a6 + a7 + f;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i4 & i) != 0) {
                        int i11 = unsafe.getInt(obj, j2);
                        a4 = m64.a(i7 << 3);
                        z = m64.a(i11);
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i4 & i) != 0) {
                        int i12 = unsafe.getInt(obj, j2);
                        a4 = m64.a(i7 << 3);
                        z = m64.z(i12);
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i4 & i) != 0) {
                        a2 = m64.a(i7 << 3);
                        Q = a2 + 4;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i4 & i) != 0) {
                        a = m64.a(i7 << 3);
                        Q = a + 8;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i4 & i) != 0) {
                        int i13 = unsafe.getInt(obj, j2);
                        a4 = m64.a(i7 << 3);
                        z = m64.a((i13 >> 31) ^ (i13 + i13));
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i & i4) != 0) {
                        long j5 = unsafe.getLong(obj, j2);
                        a4 = m64.a(i7 << 3);
                        z = m64.b((j5 >> 63) ^ (j5 + j5));
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i4 & i) != 0) {
                        Q = m64.y(i7, (p84) unsafe.getObject(obj, j2), n(i6));
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    Q = c94.J(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 19:
                    Q = c94.H(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 20:
                    Q = c94.O(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 21:
                    Q = c94.Z(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 22:
                    Q = c94.M(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 23:
                    Q = c94.J(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 24:
                    Q = c94.H(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 25:
                    Q = c94.A(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 26:
                    Q = c94.W(i7, (List) unsafe.getObject(obj, j2));
                    i3 += Q;
                    break;
                case 27:
                    Q = c94.R(i7, (List) unsafe.getObject(obj, j2), n(i6));
                    i3 += Q;
                    break;
                case 28:
                    Q = c94.E(i7, (List) unsafe.getObject(obj, j2));
                    i3 += Q;
                    break;
                case 29:
                    Q = c94.X(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 30:
                    Q = c94.F(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 31:
                    Q = c94.H(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 32:
                    Q = c94.J(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 33:
                    Q = c94.S(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 34:
                    Q = c94.U(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 35:
                    z = c94.K((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    z = c94.I((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    z = c94.P((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    z = c94.a0((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    z = c94.N((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    z = c94.K((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    z = c94.I((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    z = c94.D((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    z = c94.Y((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    z = c94.G((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    z = c94.I((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    z = c94.K((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    z = c94.T((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    z = c94.V((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i7);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    Q = c94.L(i7, (List) unsafe.getObject(obj, j2), n(i6));
                    i3 += Q;
                    break;
                case 50:
                    k84.a(i7, unsafe.getObject(obj, j2), o(i6));
                    break;
                case 51:
                    if (A(obj, i7, i6)) {
                        a = m64.a(i7 << 3);
                        Q = a + 8;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (A(obj, i7, i6)) {
                        a2 = m64.a(i7 << 3);
                        Q = a2 + 4;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (A(obj, i7, i6)) {
                        long l = l(obj, j2);
                        a3 = m64.a(i7 << 3);
                        b = m64.b(l);
                        i3 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (A(obj, i7, i6)) {
                        long l2 = l(obj, j2);
                        a3 = m64.a(i7 << 3);
                        b = m64.b(l2);
                        i3 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (A(obj, i7, i6)) {
                        int L = L(obj, j2);
                        a4 = m64.a(i7 << 3);
                        z = m64.z(L);
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (A(obj, i7, i6)) {
                        a = m64.a(i7 << 3);
                        Q = a + 8;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (A(obj, i7, i6)) {
                        a2 = m64.a(i7 << 3);
                        Q = a2 + 4;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (A(obj, i7, i6)) {
                        a5 = m64.a(i7 << 3);
                        Q = a5 + 1;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!A(obj, i7, i6)) {
                        break;
                    } else {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof e64) {
                            a6 = m64.a(i7 << 3);
                            f = ((e64) object2).f();
                            a7 = m64.a(f);
                            i2 = a6 + a7 + f;
                            i3 += i2;
                            break;
                        } else {
                            a4 = m64.a(i7 << 3);
                            z = m64.B((String) object2);
                            i2 = a4 + z;
                            i3 += i2;
                        }
                    }
                case 60:
                    if (A(obj, i7, i6)) {
                        Q = c94.Q(i7, unsafe.getObject(obj, j2), n(i6));
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (A(obj, i7, i6)) {
                        e64 e64Var2 = (e64) unsafe.getObject(obj, j2);
                        a6 = m64.a(i7 << 3);
                        f = e64Var2.f();
                        a7 = m64.a(f);
                        i2 = a6 + a7 + f;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (A(obj, i7, i6)) {
                        int L2 = L(obj, j2);
                        a4 = m64.a(i7 << 3);
                        z = m64.a(L2);
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (A(obj, i7, i6)) {
                        int L3 = L(obj, j2);
                        a4 = m64.a(i7 << 3);
                        z = m64.z(L3);
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (A(obj, i7, i6)) {
                        a2 = m64.a(i7 << 3);
                        Q = a2 + 4;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (A(obj, i7, i6)) {
                        a = m64.a(i7 << 3);
                        Q = a + 8;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (A(obj, i7, i6)) {
                        int L4 = L(obj, j2);
                        a4 = m64.a(i7 << 3);
                        z = m64.a((L4 >> 31) ^ (L4 + L4));
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (A(obj, i7, i6)) {
                        long l3 = l(obj, j2);
                        a4 = m64.a(i7 << 3);
                        z = m64.b((l3 >> 63) ^ (l3 + l3));
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (A(obj, i7, i6)) {
                        Q = m64.y(i7, (p84) unsafe.getObject(obj, j2), n(i6));
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
            }
        }
        j94 j94Var = this.l;
        int a9 = i3 + j94Var.a(j94Var.c(obj));
        if (!this.f) {
            return a9;
        }
        this.m.a(obj);
        throw null;
    }

    private final int K(Object obj) {
        int a;
        int a2;
        int a3;
        int b;
        int a4;
        int z;
        int a5;
        int a6;
        int f;
        int a7;
        int Q;
        int C;
        int a8;
        int i;
        Unsafe unsafe = q;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.length; i3 += 3) {
            int k = k(i3);
            int j = j(k);
            int i4 = this.a[i3];
            long j2 = k & 1048575;
            if (j >= v64.Y.d() && j <= v64.l0.d()) {
                int i5 = this.a[i3 + 2];
            }
            switch (j) {
                case 0:
                    if (x(obj, i3)) {
                        a = m64.a(i4 << 3);
                        Q = a + 8;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (x(obj, i3)) {
                        a2 = m64.a(i4 << 3);
                        Q = a2 + 4;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (x(obj, i3)) {
                        long i6 = t94.i(obj, j2);
                        a3 = m64.a(i4 << 3);
                        b = m64.b(i6);
                        i2 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (x(obj, i3)) {
                        long i7 = t94.i(obj, j2);
                        a3 = m64.a(i4 << 3);
                        b = m64.b(i7);
                        i2 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (x(obj, i3)) {
                        int h = t94.h(obj, j2);
                        a4 = m64.a(i4 << 3);
                        z = m64.z(h);
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (x(obj, i3)) {
                        a = m64.a(i4 << 3);
                        Q = a + 8;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (x(obj, i3)) {
                        a2 = m64.a(i4 << 3);
                        Q = a2 + 4;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (x(obj, i3)) {
                        a5 = m64.a(i4 << 3);
                        Q = a5 + 1;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!x(obj, i3)) {
                        break;
                    } else {
                        Object k2 = t94.k(obj, j2);
                        if (k2 instanceof e64) {
                            a6 = m64.a(i4 << 3);
                            f = ((e64) k2).f();
                            a7 = m64.a(f);
                            i = a6 + a7 + f;
                            i2 += i;
                            break;
                        } else {
                            a4 = m64.a(i4 << 3);
                            z = m64.B((String) k2);
                            i = a4 + z;
                            i2 += i;
                        }
                    }
                case 9:
                    if (x(obj, i3)) {
                        Q = c94.Q(i4, t94.k(obj, j2), n(i3));
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (x(obj, i3)) {
                        e64 e64Var = (e64) t94.k(obj, j2);
                        a6 = m64.a(i4 << 3);
                        f = e64Var.f();
                        a7 = m64.a(f);
                        i = a6 + a7 + f;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (x(obj, i3)) {
                        int h2 = t94.h(obj, j2);
                        a4 = m64.a(i4 << 3);
                        z = m64.a(h2);
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (x(obj, i3)) {
                        int h3 = t94.h(obj, j2);
                        a4 = m64.a(i4 << 3);
                        z = m64.z(h3);
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (x(obj, i3)) {
                        a2 = m64.a(i4 << 3);
                        Q = a2 + 4;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (x(obj, i3)) {
                        a = m64.a(i4 << 3);
                        Q = a + 8;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (x(obj, i3)) {
                        int h4 = t94.h(obj, j2);
                        a4 = m64.a(i4 << 3);
                        z = m64.a((h4 >> 31) ^ (h4 + h4));
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (x(obj, i3)) {
                        long i8 = t94.i(obj, j2);
                        a4 = m64.a(i4 << 3);
                        z = m64.b((i8 >> 63) ^ (i8 + i8));
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (x(obj, i3)) {
                        Q = m64.y(i4, (p84) t94.k(obj, j2), n(i3));
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    Q = c94.J(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 19:
                    Q = c94.H(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 20:
                    Q = c94.O(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 21:
                    Q = c94.Z(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 22:
                    Q = c94.M(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 23:
                    Q = c94.J(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 24:
                    Q = c94.H(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 25:
                    Q = c94.A(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 26:
                    Q = c94.W(i4, (List) t94.k(obj, j2));
                    i2 += Q;
                    break;
                case 27:
                    Q = c94.R(i4, (List) t94.k(obj, j2), n(i3));
                    i2 += Q;
                    break;
                case 28:
                    Q = c94.E(i4, (List) t94.k(obj, j2));
                    i2 += Q;
                    break;
                case 29:
                    Q = c94.X(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 30:
                    Q = c94.F(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 31:
                    Q = c94.H(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 32:
                    Q = c94.J(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 33:
                    Q = c94.S(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 34:
                    Q = c94.U(i4, (List) t94.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 35:
                    z = c94.K((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    z = c94.I((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    z = c94.P((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    z = c94.a0((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    z = c94.N((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    z = c94.K((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    z = c94.I((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    z = c94.D((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    z = c94.Y((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    z = c94.G((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    z = c94.I((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    z = c94.K((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    z = c94.T((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    z = c94.V((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = m64.C(i4);
                        a8 = m64.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    Q = c94.L(i4, (List) t94.k(obj, j2), n(i3));
                    i2 += Q;
                    break;
                case 50:
                    k84.a(i4, t94.k(obj, j2), o(i3));
                    break;
                case 51:
                    if (A(obj, i4, i3)) {
                        a = m64.a(i4 << 3);
                        Q = a + 8;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (A(obj, i4, i3)) {
                        a2 = m64.a(i4 << 3);
                        Q = a2 + 4;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (A(obj, i4, i3)) {
                        long l = l(obj, j2);
                        a3 = m64.a(i4 << 3);
                        b = m64.b(l);
                        i2 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (A(obj, i4, i3)) {
                        long l2 = l(obj, j2);
                        a3 = m64.a(i4 << 3);
                        b = m64.b(l2);
                        i2 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (A(obj, i4, i3)) {
                        int L = L(obj, j2);
                        a4 = m64.a(i4 << 3);
                        z = m64.z(L);
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (A(obj, i4, i3)) {
                        a = m64.a(i4 << 3);
                        Q = a + 8;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (A(obj, i4, i3)) {
                        a2 = m64.a(i4 << 3);
                        Q = a2 + 4;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (A(obj, i4, i3)) {
                        a5 = m64.a(i4 << 3);
                        Q = a5 + 1;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!A(obj, i4, i3)) {
                        break;
                    } else {
                        Object k3 = t94.k(obj, j2);
                        if (k3 instanceof e64) {
                            a6 = m64.a(i4 << 3);
                            f = ((e64) k3).f();
                            a7 = m64.a(f);
                            i = a6 + a7 + f;
                            i2 += i;
                            break;
                        } else {
                            a4 = m64.a(i4 << 3);
                            z = m64.B((String) k3);
                            i = a4 + z;
                            i2 += i;
                        }
                    }
                case 60:
                    if (A(obj, i4, i3)) {
                        Q = c94.Q(i4, t94.k(obj, j2), n(i3));
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (A(obj, i4, i3)) {
                        e64 e64Var2 = (e64) t94.k(obj, j2);
                        a6 = m64.a(i4 << 3);
                        f = e64Var2.f();
                        a7 = m64.a(f);
                        i = a6 + a7 + f;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (A(obj, i4, i3)) {
                        int L2 = L(obj, j2);
                        a4 = m64.a(i4 << 3);
                        z = m64.a(L2);
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (A(obj, i4, i3)) {
                        int L3 = L(obj, j2);
                        a4 = m64.a(i4 << 3);
                        z = m64.z(L3);
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (A(obj, i4, i3)) {
                        a2 = m64.a(i4 << 3);
                        Q = a2 + 4;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (A(obj, i4, i3)) {
                        a = m64.a(i4 << 3);
                        Q = a + 8;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (A(obj, i4, i3)) {
                        int L4 = L(obj, j2);
                        a4 = m64.a(i4 << 3);
                        z = m64.a((L4 >> 31) ^ (L4 + L4));
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (A(obj, i4, i3)) {
                        long l3 = l(obj, j2);
                        a4 = m64.a(i4 << 3);
                        z = m64.b((l3 >> 63) ^ (l3 + l3));
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (A(obj, i4, i3)) {
                        Q = m64.y(i4, (p84) t94.k(obj, j2), n(i3));
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
            }
        }
        j94 j94Var = this.l;
        return i2 + j94Var.a(j94Var.c(obj));
    }

    private static int L(Object obj, long j) {
        return ((Integer) t94.k(obj, j)).intValue();
    }

    private final int M(Object obj, byte[] bArr, int i, int i2, int i3, long j, n54 n54Var) {
        Unsafe unsafe = q;
        Object o = o(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((j84) object).m()) {
            j84 h = j84.g().h();
            k84.b(h, object);
            unsafe.putObject(obj, j, h);
        }
        he3.a(o);
        throw null;
    }

    private final int N(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, n54 n54Var) {
        Object object;
        Unsafe unsafe = q;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(o54.n(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(o54.b(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int m = o54.m(bArr, i, n54Var);
                unsafe.putObject(obj, j, Long.valueOf(n54Var.b));
                unsafe.putInt(obj, j2, i4);
                return m;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int j3 = o54.j(bArr, i, n54Var);
                unsafe.putObject(obj, j, Integer.valueOf(n54Var.a));
                unsafe.putInt(obj, j2, i4);
                return j3;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(o54.n(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(o54.b(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int m2 = o54.m(bArr, i, n54Var);
                unsafe.putObject(obj, j, Boolean.valueOf(n54Var.b != 0));
                unsafe.putInt(obj, j2, i4);
                return m2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int j4 = o54.j(bArr, i, n54Var);
                int i9 = n54Var.a;
                if (i9 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !ba4.f(bArr, j4, j4 + i9)) {
                        throw n74.c();
                    }
                    unsafe.putObject(obj, j, new String(bArr, j4, i9, l74.b));
                    j4 += i9;
                }
                unsafe.putInt(obj, j2, i4);
                return j4;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int d = o54.d(n(i8), bArr, i, i2, n54Var);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                if (object == null) {
                    unsafe.putObject(obj, j, n54Var.c);
                } else {
                    unsafe.putObject(obj, j, l74.g(object, n54Var.c));
                }
                unsafe.putInt(obj, j2, i4);
                return d;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int a = o54.a(bArr, i, n54Var);
                unsafe.putObject(obj, j, n54Var.c);
                unsafe.putInt(obj, j2, i4);
                return a;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int j5 = o54.j(bArr, i, n54Var);
                int i10 = n54Var.a;
                h74 m3 = m(i8);
                if (m3 != null && !m3.j(i10)) {
                    E(obj).h(i3, Long.valueOf(i10));
                    return j5;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i10));
                unsafe.putInt(obj, j2, i4);
                return j5;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int j6 = o54.j(bArr, i, n54Var);
                unsafe.putObject(obj, j, Integer.valueOf(i64.a(n54Var.a)));
                unsafe.putInt(obj, j2, i4);
                return j6;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int m4 = o54.m(bArr, i, n54Var);
                unsafe.putObject(obj, j, Long.valueOf(i64.b(n54Var.b)));
                unsafe.putInt(obj, j2, i4);
                return m4;
            case 68:
                if (i5 == 3) {
                    int c = o54.c(n(i8), bArr, i, i2, (i3 & (-8)) | 4, n54Var);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j, n54Var.c);
                    } else {
                        unsafe.putObject(obj, j, l74.g(object, n54Var.c));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return c;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0080. Please report as an issue. */
    private final int O(Object obj, byte[] bArr, int i, int i2, n54 n54Var) {
        Unsafe unsafe;
        int i3;
        int i4;
        int i5;
        int i6;
        Object obj2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        s84 s84Var = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        int i13 = i2;
        n54 n54Var2 = n54Var;
        Unsafe unsafe2 = q;
        int i14 = -1;
        int i15 = i;
        int i16 = -1;
        int i17 = 0;
        int i18 = 0;
        int i19 = 1048575;
        while (i15 < i13) {
            int i20 = i15 + 1;
            int i21 = bArr2[i15];
            if (i21 < 0) {
                i20 = o54.k(i21, bArr2, i20, n54Var2);
                i21 = n54Var2.a;
            }
            int i22 = i20;
            int i23 = i21 >>> 3;
            int i24 = i21 & 7;
            int R = i23 > i16 ? s84Var.R(i23, i17 / 3) : s84Var.Q(i23);
            if (R == i14) {
                unsafe = unsafe2;
                i3 = i21;
                i4 = i14;
                i5 = i23;
                i6 = 0;
                obj2 = obj3;
            } else {
                int[] iArr = s84Var.a;
                int i25 = iArr[R + 1];
                int j = j(i25);
                int i26 = i21;
                int i27 = R;
                long j2 = i25 & 1048575;
                if (j <= 17) {
                    int i28 = iArr[i27 + 2];
                    int i29 = 1 << (i28 >>> 20);
                    int i30 = i28 & 1048575;
                    if (i30 != i19) {
                        int i31 = 1048575;
                        if (i19 != 1048575) {
                            unsafe2.putInt(obj3, i19, i18);
                            i31 = 1048575;
                        }
                        if (i30 != i31) {
                            i18 = unsafe2.getInt(obj3, i30);
                        }
                        i19 = i30;
                    }
                    switch (j) {
                        case 0:
                            i12 = i27;
                            if (i24 != 1) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                t94.t(obj3, j2, Double.longBitsToDouble(o54.n(bArr2, i22)));
                                i15 = i22 + 8;
                                i18 |= i29;
                                i13 = i2;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                break;
                            }
                        case 1:
                            i12 = i27;
                            if (i24 != 5) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                t94.u(obj3, j2, Float.intBitsToFloat(o54.b(bArr2, i22)));
                                i15 = i22 + 4;
                                i18 |= i29;
                                i13 = i2;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                break;
                            }
                        case 2:
                        case 3:
                            i12 = i27;
                            if (i24 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                int m = o54.m(bArr2, i22, n54Var2);
                                Unsafe unsafe3 = unsafe2;
                                Object obj4 = obj3;
                                unsafe3.putLong(obj4, j2, n54Var2.b);
                                unsafe2 = unsafe3;
                                obj3 = obj4;
                                i18 |= i29;
                                i15 = m;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                i13 = i2;
                                break;
                            }
                        case 4:
                        case 11:
                            i12 = i27;
                            if (i24 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                int j3 = o54.j(bArr2, i22, n54Var2);
                                unsafe2.putInt(obj3, j2, n54Var2.a);
                                i18 |= i29;
                                i13 = i2;
                                i15 = j3;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                break;
                            }
                        case 5:
                        case 14:
                            i12 = i27;
                            if (i24 != 1) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                Unsafe unsafe4 = unsafe2;
                                Object obj5 = obj3;
                                unsafe4.putLong(obj5, j2, o54.n(bArr2, i22));
                                unsafe2 = unsafe4;
                                obj3 = obj5;
                                i15 = i22 + 8;
                                i18 |= i29;
                                i13 = i2;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                break;
                            }
                        case 6:
                        case 13:
                            i12 = i27;
                            if (i24 != 5) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                unsafe2.putInt(obj3, j2, o54.b(bArr2, i22));
                                i15 = i22 + 4;
                                i18 |= i29;
                                i13 = i2;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                break;
                            }
                        case 7:
                            i12 = i27;
                            if (i24 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                i15 = o54.m(bArr2, i22, n54Var2);
                                t94.r(obj3, j2, n54Var2.b != 0);
                                i18 |= i29;
                                i13 = i2;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                break;
                            }
                        case 8:
                            i12 = i27;
                            if (i24 != 2) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                i15 = (536870912 & i25) == 0 ? o54.g(bArr2, i22, n54Var2) : o54.h(bArr2, i22, n54Var2);
                                unsafe2.putObject(obj3, j2, n54Var2.c);
                                i18 |= i29;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                break;
                            }
                        case 9:
                            i12 = i27;
                            if (i24 != 2) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                i15 = o54.d(s84Var.n(i12), bArr2, i22, i13, n54Var2);
                                Object object = unsafe2.getObject(obj3, j2);
                                if (object == null) {
                                    unsafe2.putObject(obj3, j2, n54Var2.c);
                                } else {
                                    unsafe2.putObject(obj3, j2, l74.g(object, n54Var2.c));
                                }
                                i18 |= i29;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                break;
                            }
                        case 10:
                            i12 = i27;
                            if (i24 != 2) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                i15 = o54.a(bArr2, i22, n54Var2);
                                unsafe2.putObject(obj3, j2, n54Var2.c);
                                i18 |= i29;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                break;
                            }
                        case 12:
                            i12 = i27;
                            if (i24 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                i15 = o54.j(bArr2, i22, n54Var2);
                                unsafe2.putInt(obj3, j2, n54Var2.a);
                                i18 |= i29;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                break;
                            }
                        case 15:
                            i12 = i27;
                            if (i24 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                i15 = o54.j(bArr2, i22, n54Var2);
                                unsafe2.putInt(obj3, j2, i64.a(n54Var2.a));
                                i18 |= i29;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                break;
                            }
                        case 16:
                            if (i24 != 0) {
                                i12 = i27;
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i23;
                                i6 = i12;
                                i4 = -1;
                                i3 = i26;
                                break;
                            } else {
                                int m2 = o54.m(bArr2, i22, n54Var2);
                                Unsafe unsafe5 = unsafe2;
                                Object obj6 = obj3;
                                i12 = i27;
                                unsafe5.putLong(obj6, j2, i64.b(n54Var2.b));
                                unsafe2 = unsafe5;
                                obj3 = obj6;
                                i18 |= i29;
                                i15 = m2;
                                i16 = i23;
                                i17 = i12;
                                i14 = -1;
                                break;
                            }
                        default:
                            i12 = i27;
                            obj2 = obj3;
                            unsafe = unsafe2;
                            i5 = i23;
                            i6 = i12;
                            i4 = -1;
                            i3 = i26;
                            break;
                    }
                } else {
                    i6 = i27;
                    if (j != 27) {
                        i7 = i22;
                        Unsafe unsafe6 = unsafe2;
                        if (j <= 49) {
                            i8 = i18;
                            unsafe = unsafe6;
                            i4 = -1;
                            i10 = i19;
                            int P = s84Var.P(obj, bArr, i7, i2, i26, i23, i24, i6, i25, j, j2, n54Var);
                            i9 = i26;
                            i11 = i23;
                            if (P != i7) {
                                s84Var = this;
                                obj3 = obj;
                                n54Var2 = n54Var;
                                i15 = P;
                                i17 = i6;
                                i16 = i11;
                                i19 = i10;
                                i14 = i4;
                                i18 = i8;
                                unsafe2 = unsafe;
                                bArr2 = bArr;
                                i13 = i2;
                            } else {
                                obj2 = obj;
                                i22 = P;
                                i5 = i11;
                                i3 = i9;
                            }
                        } else {
                            i8 = i18;
                            unsafe = unsafe6;
                            i4 = -1;
                            i9 = i26;
                            i10 = i19;
                            i11 = i23;
                            if (j != 50) {
                                i5 = i11;
                                int N = N(obj, bArr, i7, i2, i9, i5, i24, i25, j, j2, i6, n54Var);
                                obj2 = obj;
                                i3 = i9;
                                i6 = i6;
                                if (N != i7) {
                                    s84Var = this;
                                    n54Var2 = n54Var;
                                    i16 = i5;
                                    i15 = N;
                                    i17 = i6;
                                    obj3 = obj2;
                                    i19 = i10;
                                    i14 = i4;
                                    i18 = i8;
                                    unsafe2 = unsafe;
                                    bArr2 = bArr;
                                    i13 = i2;
                                } else {
                                    i22 = N;
                                }
                            } else if (i24 == 2) {
                                int M = M(obj, bArr, i7, i2, i6, j2, n54Var);
                                i6 = i6;
                                if (M != i7) {
                                    s84Var = this;
                                    obj3 = obj;
                                    bArr2 = bArr;
                                    n54Var2 = n54Var;
                                    i15 = M;
                                    i17 = i6;
                                    i16 = i11;
                                    i19 = i10;
                                    i14 = -1;
                                    i18 = i8;
                                    unsafe2 = unsafe;
                                    i13 = i2;
                                } else {
                                    obj2 = obj;
                                    i22 = M;
                                    i5 = i11;
                                    i3 = i9;
                                }
                            } else {
                                i6 = i6;
                                obj2 = obj;
                                i22 = i7;
                                i5 = i11;
                                i3 = i9;
                            }
                        }
                    } else if (i24 == 2) {
                        k74 k74Var = (k74) unsafe2.getObject(obj3, j2);
                        if (!k74Var.c()) {
                            int size = k74Var.size();
                            k74Var = k74Var.l(size == 0 ? 10 : size + size);
                            unsafe2.putObject(obj3, j2, k74Var);
                        }
                        int e = o54.e(s84Var.n(i6), i26, bArr2, i22, i2, k74Var, n54Var2);
                        bArr2 = bArr;
                        n54Var2 = n54Var;
                        i15 = e;
                        i17 = i6;
                        unsafe2 = unsafe2;
                        i16 = i23;
                        i14 = -1;
                        obj3 = obj;
                        i13 = i2;
                    } else {
                        i7 = i22;
                        i10 = i19;
                        i8 = i18;
                        unsafe = unsafe2;
                        i11 = i23;
                        i4 = -1;
                        i9 = i26;
                        obj2 = obj;
                        i22 = i7;
                        i5 = i11;
                        i3 = i9;
                    }
                    i19 = i10;
                    i18 = i8;
                }
            }
            int i32 = o54.i(i3, bArr, i22, i2, E(obj2), n54Var);
            bArr2 = bArr;
            n54Var2 = n54Var;
            i16 = i5;
            i17 = i6;
            obj3 = obj2;
            i14 = i4;
            unsafe2 = unsafe;
            i13 = i2;
            i15 = i32;
            s84Var = this;
        }
        Object obj7 = obj3;
        Unsafe unsafe7 = unsafe2;
        int i33 = i13;
        int i34 = i19;
        int i35 = i18;
        if (i34 != 1048575) {
            unsafe7.putInt(obj7, i34, i35);
        }
        if (i15 == i33) {
            return i15;
        }
        throw n74.e();
    }

    private final int P(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, n54 n54Var) {
        int l;
        Unsafe unsafe = q;
        k74 k74Var = (k74) unsafe.getObject(obj, j2);
        if (!k74Var.c()) {
            int size = k74Var.size();
            k74Var = k74Var.l(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, k74Var);
        }
        k74 k74Var2 = k74Var;
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                    if (i5 == 1) {
                        he3.a(k74Var2);
                        Double.longBitsToDouble(o54.n(bArr, i));
                        throw null;
                    }
                    return i;
                }
                he3.a(k74Var2);
                int j3 = o54.j(bArr, i, n54Var);
                int i8 = n54Var.a + j3;
                if (j3 < i8) {
                    Double.longBitsToDouble(o54.n(bArr, j3));
                    throw null;
                }
                if (j3 == i8) {
                    return j3;
                }
                throw n74.f();
            case 19:
            case 36:
                if (i5 != 2) {
                    if (i5 == 5) {
                        he3.a(k74Var2);
                        Float.intBitsToFloat(o54.b(bArr, i));
                        throw null;
                    }
                    return i;
                }
                he3.a(k74Var2);
                int j4 = o54.j(bArr, i, n54Var);
                int i9 = n54Var.a + j4;
                if (j4 < i9) {
                    Float.intBitsToFloat(o54.b(bArr, j4));
                    throw null;
                }
                if (j4 == i9) {
                    return j4;
                }
                throw n74.f();
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    e84 e84Var = (e84) k74Var2;
                    int j5 = o54.j(bArr, i, n54Var);
                    int i10 = n54Var.a + j5;
                    while (j5 < i10) {
                        j5 = o54.m(bArr, j5, n54Var);
                        e84Var.f(n54Var.b);
                    }
                    if (j5 == i10) {
                        return j5;
                    }
                    throw n74.f();
                }
                if (i5 == 0) {
                    e84 e84Var2 = (e84) k74Var2;
                    int m = o54.m(bArr, i, n54Var);
                    e84Var2.f(n54Var.b);
                    while (m < i2) {
                        int j6 = o54.j(bArr, m, n54Var);
                        if (i3 != n54Var.a) {
                            return m;
                        }
                        m = o54.m(bArr, j6, n54Var);
                        e84Var2.f(n54Var.b);
                    }
                    return m;
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return o54.f(bArr, i, k74Var2, n54Var);
                }
                if (i5 == 0) {
                    return o54.l(i3, bArr, i, i2, k74Var2, n54Var);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    e84 e84Var3 = (e84) k74Var2;
                    int j7 = o54.j(bArr, i, n54Var);
                    int i11 = n54Var.a + j7;
                    while (j7 < i11) {
                        e84Var3.f(o54.n(bArr, j7));
                        j7 += 8;
                    }
                    if (j7 == i11) {
                        return j7;
                    }
                    throw n74.f();
                }
                if (i5 == 1) {
                    e84 e84Var4 = (e84) k74Var2;
                    e84Var4.f(o54.n(bArr, i));
                    int i12 = i + 8;
                    while (i12 < i2) {
                        int j8 = o54.j(bArr, i12, n54Var);
                        if (i3 != n54Var.a) {
                            return i12;
                        }
                        e84Var4.f(o54.n(bArr, j8));
                        i12 = j8 + 8;
                    }
                    return i12;
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    f74 f74Var = (f74) k74Var2;
                    int j9 = o54.j(bArr, i, n54Var);
                    int i13 = n54Var.a + j9;
                    while (j9 < i13) {
                        f74Var.h(o54.b(bArr, j9));
                        j9 += 4;
                    }
                    if (j9 == i13) {
                        return j9;
                    }
                    throw n74.f();
                }
                if (i5 == 5) {
                    f74 f74Var2 = (f74) k74Var2;
                    f74Var2.h(o54.b(bArr, i));
                    int i14 = i + 4;
                    while (i14 < i2) {
                        int j10 = o54.j(bArr, i14, n54Var);
                        if (i3 != n54Var.a) {
                            return i14;
                        }
                        f74Var2.h(o54.b(bArr, j10));
                        i14 = j10 + 4;
                    }
                    return i14;
                }
                return i;
            case 25:
            case 42:
                if (i5 != 2) {
                    if (i5 == 0) {
                        he3.a(k74Var2);
                        o54.m(bArr, i, n54Var);
                        long j11 = n54Var.b;
                        throw null;
                    }
                    return i;
                }
                he3.a(k74Var2);
                int j12 = o54.j(bArr, i, n54Var);
                int i15 = n54Var.a + j12;
                if (j12 < i15) {
                    o54.m(bArr, j12, n54Var);
                    throw null;
                }
                if (j12 == i15) {
                    return j12;
                }
                throw n74.f();
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int j13 = o54.j(bArr, i, n54Var);
                        int i16 = n54Var.a;
                        if (i16 < 0) {
                            throw n74.d();
                        }
                        if (i16 == 0) {
                            k74Var2.add("");
                        } else {
                            k74Var2.add(new String(bArr, j13, i16, l74.b));
                            j13 += i16;
                        }
                        while (j13 < i2) {
                            int j14 = o54.j(bArr, j13, n54Var);
                            if (i3 != n54Var.a) {
                                return j13;
                            }
                            j13 = o54.j(bArr, j14, n54Var);
                            int i17 = n54Var.a;
                            if (i17 < 0) {
                                throw n74.d();
                            }
                            if (i17 == 0) {
                                k74Var2.add("");
                            } else {
                                k74Var2.add(new String(bArr, j13, i17, l74.b));
                                j13 += i17;
                            }
                        }
                        return j13;
                    }
                    int j15 = o54.j(bArr, i, n54Var);
                    int i18 = n54Var.a;
                    if (i18 < 0) {
                        throw n74.d();
                    }
                    if (i18 == 0) {
                        k74Var2.add("");
                    } else {
                        int i19 = j15 + i18;
                        if (!ba4.f(bArr, j15, i19)) {
                            throw n74.c();
                        }
                        k74Var2.add(new String(bArr, j15, i18, l74.b));
                        j15 = i19;
                    }
                    while (j15 < i2) {
                        int j16 = o54.j(bArr, j15, n54Var);
                        if (i3 != n54Var.a) {
                            return j15;
                        }
                        j15 = o54.j(bArr, j16, n54Var);
                        int i20 = n54Var.a;
                        if (i20 < 0) {
                            throw n74.d();
                        }
                        if (i20 == 0) {
                            k74Var2.add("");
                        } else {
                            int i21 = j15 + i20;
                            if (!ba4.f(bArr, j15, i21)) {
                                throw n74.c();
                            }
                            k74Var2.add(new String(bArr, j15, i20, l74.b));
                            j15 = i21;
                        }
                    }
                    return j15;
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return o54.e(n(i6), i3, bArr, i, i2, k74Var2, n54Var);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int j17 = o54.j(bArr, i, n54Var);
                    int i22 = n54Var.a;
                    if (i22 < 0) {
                        throw n74.d();
                    }
                    if (i22 > bArr.length - j17) {
                        throw n74.f();
                    }
                    if (i22 == 0) {
                        k74Var2.add(e64.n);
                    } else {
                        k74Var2.add(e64.r(bArr, j17, i22));
                        j17 += i22;
                    }
                    while (j17 < i2) {
                        int j18 = o54.j(bArr, j17, n54Var);
                        if (i3 != n54Var.a) {
                            return j17;
                        }
                        j17 = o54.j(bArr, j18, n54Var);
                        int i23 = n54Var.a;
                        if (i23 < 0) {
                            throw n74.d();
                        }
                        if (i23 > bArr.length - j17) {
                            throw n74.f();
                        }
                        if (i23 == 0) {
                            k74Var2.add(e64.n);
                        } else {
                            k74Var2.add(e64.r(bArr, j17, i23));
                            j17 += i23;
                        }
                    }
                    return j17;
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        l = o54.l(i3, bArr, i, i2, k74Var2, n54Var);
                    }
                    return i;
                }
                l = o54.f(bArr, i, k74Var2, n54Var);
                e74 e74Var = (e74) obj;
                k94 k94Var = e74Var.zzc;
                Object c = c94.c(i4, k74Var2, m(i6), k94Var != k94.c() ? k94Var : null, this.l);
                if (c == null) {
                    return l;
                }
                e74Var.zzc = (k94) c;
                return l;
            case 33:
            case 47:
                if (i5 == 2) {
                    f74 f74Var3 = (f74) k74Var2;
                    int j19 = o54.j(bArr, i, n54Var);
                    int i24 = n54Var.a + j19;
                    while (j19 < i24) {
                        j19 = o54.j(bArr, j19, n54Var);
                        f74Var3.h(i64.a(n54Var.a));
                    }
                    if (j19 == i24) {
                        return j19;
                    }
                    throw n74.f();
                }
                if (i5 == 0) {
                    f74 f74Var4 = (f74) k74Var2;
                    int j20 = o54.j(bArr, i, n54Var);
                    f74Var4.h(i64.a(n54Var.a));
                    while (j20 < i2) {
                        int j21 = o54.j(bArr, j20, n54Var);
                        if (i3 != n54Var.a) {
                            return j20;
                        }
                        j20 = o54.j(bArr, j21, n54Var);
                        f74Var4.h(i64.a(n54Var.a));
                    }
                    return j20;
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    e84 e84Var5 = (e84) k74Var2;
                    int j22 = o54.j(bArr, i, n54Var);
                    int i25 = n54Var.a + j22;
                    while (j22 < i25) {
                        j22 = o54.m(bArr, j22, n54Var);
                        e84Var5.f(i64.b(n54Var.b));
                    }
                    if (j22 == i25) {
                        return j22;
                    }
                    throw n74.f();
                }
                if (i5 == 0) {
                    e84 e84Var6 = (e84) k74Var2;
                    int m2 = o54.m(bArr, i, n54Var);
                    e84Var6.f(i64.b(n54Var.b));
                    while (m2 < i2) {
                        int j23 = o54.j(bArr, m2, n54Var);
                        if (i3 != n54Var.a) {
                            return m2;
                        }
                        m2 = o54.m(bArr, j23, n54Var);
                        e84Var6.f(i64.b(n54Var.b));
                    }
                    return m2;
                }
                return i;
            default:
                if (i5 == 3) {
                    a94 n = n(i6);
                    int i26 = (i3 & (-8)) | 4;
                    int c2 = o54.c(n, bArr, i, i2, i26, n54Var);
                    a94 a94Var = n;
                    n54 n54Var2 = n54Var;
                    k74Var2.add(n54Var2.c);
                    while (c2 < i2) {
                        int j24 = o54.j(bArr, c2, n54Var2);
                        if (i3 != n54Var2.a) {
                            return c2;
                        }
                        a94 a94Var2 = a94Var;
                        n54 n54Var3 = n54Var2;
                        c2 = o54.c(a94Var2, bArr, j24, i2, i26, n54Var3);
                        k74Var2.add(n54Var3.c);
                        a94Var = a94Var2;
                        n54Var2 = n54Var3;
                    }
                    return c2;
                }
                return i;
        }
    }

    private final int Q(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return T(i, 0);
    }

    private final int R(int i, int i2) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return T(i, i2);
    }

    private final int S(int i) {
        return this.a[i + 2];
    }

    private final int T(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int j(int i) {
        return (i >>> 20) & 255;
    }

    private final int k(int i) {
        return this.a[i + 1];
    }

    private static long l(Object obj, long j) {
        return ((Long) t94.k(obj, j)).longValue();
    }

    private final h74 m(int i) {
        int i2 = i / 3;
        return (h74) this.b[i2 + i2 + 1];
    }

    private final a94 n(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        a94 a94Var = (a94) this.b[i3];
        if (a94Var != null) {
            return a94Var;
        }
        a94 b = x84.a().b((Class) this.b[i3 + 1]);
        this.b[i3] = b;
        return b;
    }

    private final Object o(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    private static Field p(Class cls, String str) {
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

    private final void q(Object obj, Object obj2, int i) {
        long k = k(i) & 1048575;
        if (x(obj2, i)) {
            Object k2 = t94.k(obj, k);
            Object k3 = t94.k(obj2, k);
            if (k2 != null && k3 != null) {
                t94.x(obj, k, l74.g(k2, k3));
                s(obj, i);
            } else if (k3 != null) {
                t94.x(obj, k, k3);
                s(obj, i);
            }
        }
    }

    private final void r(Object obj, Object obj2, int i) {
        int k = k(i);
        int i2 = this.a[i];
        long j = k & 1048575;
        if (A(obj2, i2, i)) {
            Object k2 = A(obj, i2, i) ? t94.k(obj, j) : null;
            Object k3 = t94.k(obj2, j);
            if (k2 != null && k3 != null) {
                t94.x(obj, j, l74.g(k2, k3));
                t(obj, i2, i);
            } else if (k3 != null) {
                t94.x(obj, j, k3);
                t(obj, i2, i);
            }
        }
    }

    private final void s(Object obj, int i) {
        int S = S(i);
        long j = 1048575 & S;
        if (j == 1048575) {
            return;
        }
        t94.v(obj, j, (1 << (S >>> 20)) | t94.h(obj, j));
    }

    private final void t(Object obj, int i, int i2) {
        t94.v(obj, S(i2) & 1048575, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final void u(Object obj, ca4 ca4Var) {
        int i;
        boolean z;
        if (this.f) {
            this.m.a(obj);
            throw null;
        }
        int length = this.a.length;
        Unsafe unsafe = q;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int k = k(i4);
            int[] iArr = this.a;
            int i6 = iArr[i4];
            int j = j(k);
            if (j <= 17) {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & i2;
                if (i8 != i3) {
                    i5 = unsafe.getInt(obj, i8);
                    i3 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j2 = k & i2;
            switch (j) {
                case 0:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.t(i6, t94.f(obj, j2));
                        break;
                    }
                case 1:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.w(i6, t94.g(obj, j2));
                        break;
                    }
                case 2:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.i(i6, unsafe.getLong(obj, j2));
                        break;
                    }
                case 3:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.C(i6, unsafe.getLong(obj, j2));
                        break;
                    }
                case 4:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.r(i6, unsafe.getInt(obj, j2));
                        break;
                    }
                case 5:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.G(i6, unsafe.getLong(obj, j2));
                        break;
                    }
                case 6:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.e(i6, unsafe.getInt(obj, j2));
                        break;
                    }
                case 7:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.f(i6, t94.B(obj, j2));
                        break;
                    }
                case 8:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        C(i6, unsafe.getObject(obj, j2), ca4Var);
                        break;
                    }
                case 9:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.q(i6, unsafe.getObject(obj, j2), n(i4));
                        break;
                    }
                case 10:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.F(i6, (e64) unsafe.getObject(obj, j2));
                        break;
                    }
                case 11:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.b(i6, unsafe.getInt(obj, j2));
                        break;
                    }
                case 12:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.o(i6, unsafe.getInt(obj, j2));
                        break;
                    }
                case 13:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.v(i6, unsafe.getInt(obj, j2));
                        break;
                    }
                case 14:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.k(i6, unsafe.getLong(obj, j2));
                        break;
                    }
                case 15:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.g(i6, unsafe.getInt(obj, j2));
                        break;
                    }
                case 16:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.I(i6, unsafe.getLong(obj, j2));
                        break;
                    }
                case 17:
                    if ((i5 & i) == 0) {
                        break;
                    } else {
                        ca4Var.a(i6, unsafe.getObject(obj, j2), n(i4));
                        break;
                    }
                case 18:
                    c94.j(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 19:
                    c94.n(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 20:
                    c94.q(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 21:
                    c94.y(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 22:
                    c94.p(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 23:
                    c94.m(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 24:
                    c94.l(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 25:
                    c94.h(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 26:
                    c94.w(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var);
                    break;
                case 27:
                    c94.r(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, n(i4));
                    break;
                case 28:
                    c94.i(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var);
                    break;
                case 29:
                    z = false;
                    c94.x(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 30:
                    z = false;
                    c94.k(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 31:
                    z = false;
                    c94.s(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 32:
                    z = false;
                    c94.t(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 33:
                    z = false;
                    c94.u(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 34:
                    z = false;
                    c94.v(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, false);
                    break;
                case 35:
                    c94.j(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 36:
                    c94.n(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 37:
                    c94.q(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 38:
                    c94.y(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 39:
                    c94.p(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 40:
                    c94.m(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 41:
                    c94.l(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 42:
                    c94.h(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 43:
                    c94.x(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 44:
                    c94.k(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 45:
                    c94.s(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 46:
                    c94.t(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 47:
                    c94.u(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 48:
                    c94.v(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, true);
                    break;
                case 49:
                    c94.o(this.a[i4], (List) unsafe.getObject(obj, j2), ca4Var, n(i4));
                    break;
                case 50:
                    v(ca4Var, i6, unsafe.getObject(obj, j2), i4);
                    break;
                case 51:
                    if (A(obj, i6, i4)) {
                        ca4Var.t(i6, H(obj, j2));
                    }
                    break;
                case 52:
                    if (A(obj, i6, i4)) {
                        ca4Var.w(i6, I(obj, j2));
                    }
                    break;
                case 53:
                    if (A(obj, i6, i4)) {
                        ca4Var.i(i6, l(obj, j2));
                    }
                    break;
                case 54:
                    if (A(obj, i6, i4)) {
                        ca4Var.C(i6, l(obj, j2));
                    }
                    break;
                case 55:
                    if (A(obj, i6, i4)) {
                        ca4Var.r(i6, L(obj, j2));
                    }
                    break;
                case 56:
                    if (A(obj, i6, i4)) {
                        ca4Var.G(i6, l(obj, j2));
                    }
                    break;
                case 57:
                    if (A(obj, i6, i4)) {
                        ca4Var.e(i6, L(obj, j2));
                    }
                    break;
                case 58:
                    if (A(obj, i6, i4)) {
                        ca4Var.f(i6, B(obj, j2));
                    }
                    break;
                case 59:
                    if (A(obj, i6, i4)) {
                        C(i6, unsafe.getObject(obj, j2), ca4Var);
                    }
                    break;
                case 60:
                    if (A(obj, i6, i4)) {
                        ca4Var.q(i6, unsafe.getObject(obj, j2), n(i4));
                    }
                    break;
                case 61:
                    if (A(obj, i6, i4)) {
                        ca4Var.F(i6, (e64) unsafe.getObject(obj, j2));
                    }
                    break;
                case 62:
                    if (A(obj, i6, i4)) {
                        ca4Var.b(i6, L(obj, j2));
                    }
                    break;
                case 63:
                    if (A(obj, i6, i4)) {
                        ca4Var.o(i6, L(obj, j2));
                    }
                    break;
                case 64:
                    if (A(obj, i6, i4)) {
                        ca4Var.v(i6, L(obj, j2));
                    }
                    break;
                case 65:
                    if (A(obj, i6, i4)) {
                        ca4Var.k(i6, l(obj, j2));
                    }
                    break;
                case 66:
                    if (A(obj, i6, i4)) {
                        ca4Var.g(i6, L(obj, j2));
                    }
                    break;
                case 67:
                    if (A(obj, i6, i4)) {
                        ca4Var.I(i6, l(obj, j2));
                    }
                    break;
                case 68:
                    if (A(obj, i6, i4)) {
                        ca4Var.a(i6, unsafe.getObject(obj, j2), n(i4));
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
        }
        j94 j94Var = this.l;
        j94Var.i(j94Var.c(obj), ca4Var);
    }

    private final void v(ca4 ca4Var, int i, Object obj, int i2) {
        if (obj == null) {
            return;
        }
        he3.a(o(i2));
        throw null;
    }

    private final boolean w(Object obj, Object obj2, int i) {
        return x(obj, i) == x(obj2, i);
    }

    private final boolean x(Object obj, int i) {
        int S = S(i);
        long j = S & 1048575;
        if (j != 1048575) {
            return (t94.h(obj, j) & (1 << (S >>> 20))) != 0;
        }
        int k = k(i);
        long j2 = k & 1048575;
        switch (j(k)) {
            case 0:
                return Double.doubleToRawLongBits(t94.f(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(t94.g(obj, j2)) != 0;
            case 2:
                return t94.i(obj, j2) != 0;
            case 3:
                return t94.i(obj, j2) != 0;
            case 4:
                return t94.h(obj, j2) != 0;
            case 5:
                return t94.i(obj, j2) != 0;
            case 6:
                return t94.h(obj, j2) != 0;
            case 7:
                return t94.B(obj, j2);
            case 8:
                Object k2 = t94.k(obj, j2);
                if (k2 instanceof String) {
                    return !((String) k2).isEmpty();
                }
                if (k2 instanceof e64) {
                    return !e64.n.equals(k2);
                }
                throw new IllegalArgumentException();
            case 9:
                return t94.k(obj, j2) != null;
            case 10:
                return !e64.n.equals(t94.k(obj, j2));
            case 11:
                return t94.h(obj, j2) != 0;
            case 12:
                return t94.h(obj, j2) != 0;
            case 13:
                return t94.h(obj, j2) != 0;
            case 14:
                return t94.i(obj, j2) != 0;
            case 15:
                return t94.h(obj, j2) != 0;
            case 16:
                return t94.i(obj, j2) != 0;
            case 17:
                return t94.k(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean y(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? x(obj, i) : (i3 & i4) != 0;
    }

    private static boolean z(Object obj, int i, a94 a94Var) {
        return a94Var.c(t94.k(obj, i & 1048575));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:111:0x0086. Please report as an issue. */
    final int D(Object obj, byte[] bArr, int i, int i2, int i3, n54 n54Var) {
        int i4;
        Object obj2;
        Unsafe unsafe;
        int i5;
        s84 s84Var;
        int i6;
        int i7;
        int i8;
        q64 q64Var;
        int i9;
        int i10;
        int i11;
        int i12;
        n54 n54Var2;
        Unsafe unsafe2;
        int i13;
        int i14;
        byte[] bArr2;
        int i15;
        int i16;
        byte[] bArr3;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        s84 s84Var2 = this;
        Object obj3 = obj;
        byte[] bArr4 = bArr;
        int i23 = i2;
        n54 n54Var3 = n54Var;
        Unsafe unsafe3 = q;
        int i24 = i;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = -1;
        int i29 = 1048575;
        while (true) {
            if (i24 < i23) {
                int i30 = i24 + 1;
                int i31 = bArr4[i24];
                if (i31 < 0) {
                    i30 = o54.k(i31, bArr4, i30, n54Var3);
                    i31 = n54Var3.a;
                }
                int i32 = i31;
                int i33 = i30;
                int i34 = i32 >>> 3;
                int i35 = i32 & 7;
                i27 = i34 > i28 ? s84Var2.R(i34, i27 / 3) : s84Var2.Q(i34);
                if (i27 == -1) {
                    obj2 = obj3;
                    i6 = i33;
                    unsafe = unsafe3;
                    i27 = 0;
                    i5 = 1048575;
                    i4 = i3;
                    s84Var = s84Var2;
                    i7 = i32;
                } else {
                    int[] iArr = s84Var2.a;
                    int i36 = iArr[i27 + 1];
                    int j = j(i36);
                    int i37 = i32;
                    long j2 = i36 & 1048575;
                    if (j <= 17) {
                        int i38 = iArr[i27 + 2];
                        int i39 = 1 << (i38 >>> 20);
                        int i40 = i38 & 1048575;
                        if (i40 != i29) {
                            i9 = 1048575;
                            if (i29 != 1048575) {
                                unsafe3.putInt(obj3, i29, i26);
                            }
                            i29 = i40;
                            i26 = unsafe3.getInt(obj3, i40);
                        } else {
                            i9 = 1048575;
                        }
                        switch (j) {
                            case 0:
                                i10 = i34;
                                unsafe2 = unsafe3;
                                i13 = i33;
                                i14 = i37;
                                n54Var2 = n54Var;
                                i12 = i9;
                                bArr2 = bArr;
                                if (i35 == 1) {
                                    t94.t(obj3, j2, Double.longBitsToDouble(o54.n(bArr2, i13)));
                                    i24 = i13 + 8;
                                    i26 |= i39;
                                    bArr4 = bArr2;
                                    i25 = i14;
                                    n54Var3 = n54Var2;
                                    i28 = i10;
                                    unsafe3 = unsafe2;
                                    i23 = i2;
                                    break;
                                } else {
                                    int i41 = i14;
                                    s84Var = s84Var2;
                                    i7 = i41;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                            case 1:
                                i10 = i34;
                                unsafe2 = unsafe3;
                                i13 = i33;
                                i14 = i37;
                                n54Var2 = n54Var;
                                i12 = i9;
                                bArr2 = bArr;
                                if (i35 == 5) {
                                    t94.u(obj3, j2, Float.intBitsToFloat(o54.b(bArr2, i13)));
                                    i24 = i13 + 4;
                                    i26 |= i39;
                                    bArr4 = bArr2;
                                    i25 = i14;
                                    n54Var3 = n54Var2;
                                    i28 = i10;
                                    unsafe3 = unsafe2;
                                    i23 = i2;
                                    break;
                                } else {
                                    int i412 = i14;
                                    s84Var = s84Var2;
                                    i7 = i412;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                            case 2:
                            case 3:
                                i10 = i34;
                                unsafe2 = unsafe3;
                                i13 = i33;
                                i14 = i37;
                                n54Var2 = n54Var;
                                i12 = i9;
                                if (i35 == 0) {
                                    int m = o54.m(bArr, i13, n54Var2);
                                    unsafe2.putLong(obj, j2, n54Var2.b);
                                    unsafe2 = unsafe2;
                                    obj3 = obj;
                                    i26 |= i39;
                                    bArr4 = bArr;
                                    i25 = i14;
                                    i24 = m;
                                    n54Var3 = n54Var2;
                                    i28 = i10;
                                    unsafe3 = unsafe2;
                                    i23 = i2;
                                    break;
                                } else {
                                    int i4122 = i14;
                                    s84Var = s84Var2;
                                    i7 = i4122;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                            case 4:
                            case 11:
                                i10 = i34;
                                unsafe2 = unsafe3;
                                i13 = i33;
                                i14 = i37;
                                n54Var2 = n54Var;
                                i12 = i9;
                                bArr2 = bArr;
                                if (i35 == 0) {
                                    i24 = o54.j(bArr2, i13, n54Var2);
                                    unsafe2.putInt(obj3, j2, n54Var2.a);
                                    i26 |= i39;
                                    bArr4 = bArr2;
                                    i25 = i14;
                                    n54Var3 = n54Var2;
                                    i28 = i10;
                                    unsafe3 = unsafe2;
                                    i23 = i2;
                                    break;
                                } else {
                                    int i41222 = i14;
                                    s84Var = s84Var2;
                                    i7 = i41222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                            case 5:
                            case 14:
                                i10 = i34;
                                unsafe2 = unsafe3;
                                i15 = i33;
                                i14 = i37;
                                n54Var2 = n54Var;
                                i12 = i9;
                                bArr2 = bArr;
                                if (i35 == 1) {
                                    i13 = i15;
                                    unsafe2.putLong(obj, j2, o54.n(bArr2, i15));
                                    unsafe2 = unsafe2;
                                    obj3 = obj;
                                    i24 = i13 + 8;
                                    i26 |= i39;
                                    bArr4 = bArr2;
                                    i25 = i14;
                                    n54Var3 = n54Var2;
                                    i28 = i10;
                                    unsafe3 = unsafe2;
                                    i23 = i2;
                                    break;
                                } else {
                                    i13 = i15;
                                    int i412222 = i14;
                                    s84Var = s84Var2;
                                    i7 = i412222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                            case 6:
                            case 13:
                                i10 = i34;
                                unsafe2 = unsafe3;
                                i15 = i33;
                                i14 = i37;
                                n54Var2 = n54Var;
                                i12 = i9;
                                bArr2 = bArr;
                                if (i35 == 5) {
                                    unsafe2.putInt(obj3, j2, o54.b(bArr2, i15));
                                    i24 = i15 + 4;
                                    i26 |= i39;
                                    bArr4 = bArr2;
                                    i25 = i14;
                                    n54Var3 = n54Var2;
                                    i28 = i10;
                                    unsafe3 = unsafe2;
                                    i23 = i2;
                                    break;
                                } else {
                                    i13 = i15;
                                    int i4122222 = i14;
                                    s84Var = s84Var2;
                                    i7 = i4122222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                            case 7:
                                i10 = i34;
                                unsafe2 = unsafe3;
                                i15 = i33;
                                i14 = i37;
                                n54Var2 = n54Var;
                                i12 = i9;
                                bArr2 = bArr;
                                if (i35 == 0) {
                                    i24 = o54.m(bArr2, i15, n54Var2);
                                    t94.r(obj3, j2, n54Var2.b != 0);
                                    i26 |= i39;
                                    bArr4 = bArr2;
                                    i25 = i14;
                                    n54Var3 = n54Var2;
                                    i28 = i10;
                                    unsafe3 = unsafe2;
                                    i23 = i2;
                                    break;
                                } else {
                                    i13 = i15;
                                    int i41222222 = i14;
                                    s84Var = s84Var2;
                                    i7 = i41222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                            case 8:
                                i10 = i34;
                                unsafe2 = unsafe3;
                                i15 = i33;
                                i14 = i37;
                                n54Var2 = n54Var;
                                i12 = i9;
                                bArr2 = bArr;
                                if (i35 == 2) {
                                    i24 = (536870912 & i36) == 0 ? o54.g(bArr2, i15, n54Var2) : o54.h(bArr2, i15, n54Var2);
                                    unsafe2.putObject(obj3, j2, n54Var2.c);
                                    i26 |= i39;
                                    bArr4 = bArr2;
                                    i25 = i14;
                                    n54Var3 = n54Var2;
                                    i28 = i10;
                                    unsafe3 = unsafe2;
                                    i23 = i2;
                                    break;
                                } else {
                                    i13 = i15;
                                    int i412222222 = i14;
                                    s84Var = s84Var2;
                                    i7 = i412222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                            case 9:
                                i16 = i2;
                                i10 = i34;
                                unsafe2 = unsafe3;
                                i15 = i33;
                                i14 = i37;
                                n54Var2 = n54Var;
                                i12 = i9;
                                bArr3 = bArr;
                                if (i35 == 2) {
                                    i24 = o54.d(s84Var2.n(i27), bArr3, i15, i16, n54Var2);
                                    if ((i26 & i39) == 0) {
                                        unsafe2.putObject(obj3, j2, n54Var2.c);
                                    } else {
                                        unsafe2.putObject(obj3, j2, l74.g(unsafe2.getObject(obj3, j2), n54Var2.c));
                                    }
                                    i26 |= i39;
                                    bArr4 = bArr3;
                                    i25 = i14;
                                    n54Var3 = n54Var2;
                                    i28 = i10;
                                    unsafe3 = unsafe2;
                                    i23 = i16;
                                    break;
                                } else {
                                    i13 = i15;
                                    int i4122222222 = i14;
                                    s84Var = s84Var2;
                                    i7 = i4122222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                            case 10:
                                i16 = i2;
                                i10 = i34;
                                unsafe2 = unsafe3;
                                i15 = i33;
                                i14 = i37;
                                n54Var2 = n54Var;
                                i12 = i9;
                                bArr3 = bArr;
                                if (i35 == 2) {
                                    i24 = o54.a(bArr3, i15, n54Var2);
                                    unsafe2.putObject(obj3, j2, n54Var2.c);
                                    i26 |= i39;
                                    bArr4 = bArr3;
                                    i25 = i14;
                                    n54Var3 = n54Var2;
                                    i28 = i10;
                                    unsafe3 = unsafe2;
                                    i23 = i16;
                                    break;
                                } else {
                                    i13 = i15;
                                    int i41222222222 = i14;
                                    s84Var = s84Var2;
                                    i7 = i41222222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                            case 12:
                                i16 = i2;
                                i10 = i34;
                                unsafe2 = unsafe3;
                                i15 = i33;
                                n54Var2 = n54Var;
                                i12 = i9;
                                bArr3 = bArr;
                                if (i35 != 0) {
                                    i14 = i37;
                                    i13 = i15;
                                    int i412222222222 = i14;
                                    s84Var = s84Var2;
                                    i7 = i412222222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                } else {
                                    i24 = o54.j(bArr3, i15, n54Var2);
                                    int i42 = n54Var2.a;
                                    h74 m2 = s84Var2.m(i27);
                                    if (m2 == null || m2.j(i42)) {
                                        i14 = i37;
                                        unsafe2.putInt(obj3, j2, i42);
                                        i26 |= i39;
                                        bArr4 = bArr3;
                                        i25 = i14;
                                        n54Var3 = n54Var2;
                                        i28 = i10;
                                        unsafe3 = unsafe2;
                                        i23 = i16;
                                        break;
                                    } else {
                                        i14 = i37;
                                        E(obj3).h(i14, Long.valueOf(i42));
                                        bArr4 = bArr3;
                                        i25 = i14;
                                        n54Var3 = n54Var2;
                                        i28 = i10;
                                        unsafe3 = unsafe2;
                                        i23 = i16;
                                    }
                                }
                                break;
                            case 15:
                                i17 = i2;
                                i10 = i34;
                                unsafe2 = unsafe3;
                                n54Var2 = n54Var;
                                i12 = i9;
                                if (i35 == 0) {
                                    i24 = o54.j(bArr, i33, n54Var2);
                                    unsafe2.putInt(obj3, j2, i64.a(n54Var2.a));
                                    i26 |= i39;
                                    unsafe3 = unsafe2;
                                    bArr4 = bArr;
                                    i23 = i17;
                                    n54Var3 = n54Var2;
                                    i28 = i10;
                                    i25 = i37;
                                    break;
                                } else {
                                    i13 = i33;
                                    i14 = i37;
                                    int i4122222222222 = i14;
                                    s84Var = s84Var2;
                                    i7 = i4122222222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                            case 16:
                                i17 = i2;
                                i10 = i34;
                                i11 = i33;
                                i12 = i9;
                                if (i35 == 0) {
                                    int m3 = o54.m(bArr, i11, n54Var);
                                    n54Var2 = n54Var;
                                    Object obj4 = obj3;
                                    Unsafe unsafe4 = unsafe3;
                                    unsafe4.putLong(obj4, j2, i64.b(n54Var.b));
                                    obj3 = obj4;
                                    i26 |= i39;
                                    unsafe3 = unsafe4;
                                    bArr4 = bArr;
                                    i24 = m3;
                                    i23 = i17;
                                    n54Var3 = n54Var2;
                                    i28 = i10;
                                    i25 = i37;
                                    break;
                                } else {
                                    n54Var2 = n54Var;
                                    i13 = i11;
                                    unsafe2 = unsafe3;
                                    i14 = i37;
                                    int i41222222222222 = i14;
                                    s84Var = s84Var2;
                                    i7 = i41222222222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                            default:
                                if (i35 == 3) {
                                    int c = o54.c(s84Var2.n(i27), bArr, i33, i2, (i34 << 3) | 4, n54Var);
                                    if ((i26 & i39) == 0) {
                                        unsafe3.putObject(obj3, j2, n54Var.c);
                                    } else {
                                        unsafe3.putObject(obj3, j2, l74.g(unsafe3.getObject(obj3, j2), n54Var.c));
                                    }
                                    i26 |= i39;
                                    n54Var3 = n54Var;
                                    i23 = i2;
                                    i25 = i37;
                                    i24 = c;
                                    bArr4 = bArr;
                                    i28 = i34;
                                    break;
                                } else {
                                    i10 = i34;
                                    i11 = i33;
                                    i12 = i9;
                                    n54Var2 = n54Var;
                                    i13 = i11;
                                    unsafe2 = unsafe3;
                                    i14 = i37;
                                    int i412222222222222 = i14;
                                    s84Var = s84Var2;
                                    i7 = i412222222222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    n54Var3 = n54Var2;
                                    i6 = i13;
                                    i34 = i10;
                                    i5 = i12;
                                    unsafe = unsafe2;
                                    break;
                                }
                        }
                    } else {
                        Unsafe unsafe5 = unsafe3;
                        n54 n54Var4 = n54Var3;
                        if (j != 27) {
                            i37 = i37;
                            i18 = i33;
                            if (j <= 49) {
                                unsafe = unsafe5;
                                i5 = 1048575;
                                i19 = i29;
                                i21 = i26;
                                int P = s84Var2.P(obj, bArr, i18, i2, i37, i34, i35, i27, i36, j, j2, n54Var);
                                i20 = i34;
                                i22 = i27;
                                if (P != i18) {
                                    s84Var2 = this;
                                    obj3 = obj;
                                    bArr4 = bArr;
                                    i23 = i2;
                                    n54Var3 = n54Var;
                                    i24 = P;
                                    i28 = i20;
                                    i27 = i22;
                                    i29 = i19;
                                    i26 = i21;
                                    unsafe3 = unsafe;
                                    i25 = i37;
                                } else {
                                    s84Var = this;
                                    n54Var3 = n54Var;
                                    i6 = P;
                                    i34 = i20;
                                    i27 = i22;
                                    i29 = i19;
                                    i26 = i21;
                                    i7 = i37;
                                    obj2 = obj;
                                    i4 = i3;
                                }
                            } else {
                                unsafe = unsafe5;
                                i5 = 1048575;
                                i19 = i29;
                                i20 = i34;
                                i21 = i26;
                                i22 = i27;
                                if (j != 50) {
                                    i34 = i20;
                                    int N = N(obj, bArr, i18, i2, i37, i34, i35, i36, j, j2, i22, n54Var);
                                    s84Var = this;
                                    obj2 = obj;
                                    i7 = i37;
                                    n54Var3 = n54Var;
                                    if (N != i18) {
                                        bArr4 = bArr;
                                        i23 = i2;
                                        i24 = N;
                                        obj3 = obj2;
                                        i27 = i22;
                                        i29 = i19;
                                        i26 = i21;
                                        i28 = i34;
                                        i25 = i7;
                                        s84Var2 = s84Var;
                                        unsafe3 = unsafe;
                                    } else {
                                        i6 = N;
                                        i27 = i22;
                                        i29 = i19;
                                        i26 = i21;
                                        i4 = i3;
                                    }
                                } else if (i35 == 2) {
                                    int M = M(obj, bArr, i18, i2, i22, j2, n54Var);
                                    if (M != i18) {
                                        s84Var2 = this;
                                        obj3 = obj;
                                        bArr4 = bArr;
                                        i23 = i2;
                                        n54Var3 = n54Var;
                                        i24 = M;
                                        i28 = i20;
                                        i27 = i22;
                                        i29 = i19;
                                        i26 = i21;
                                        unsafe3 = unsafe;
                                        i25 = i37;
                                    } else {
                                        s84Var = this;
                                        i4 = i3;
                                        n54Var3 = n54Var;
                                        i6 = M;
                                        i34 = i20;
                                        i27 = i22;
                                        i29 = i19;
                                        i26 = i21;
                                        i7 = i37;
                                        obj2 = obj;
                                    }
                                }
                            }
                        } else if (i35 == 2) {
                            k74 k74Var = (k74) unsafe5.getObject(obj3, j2);
                            if (!k74Var.c()) {
                                int size = k74Var.size();
                                k74Var = k74Var.l(size == 0 ? 10 : size + size);
                                unsafe5.putObject(obj3, j2, k74Var);
                            }
                            int e = o54.e(s84Var2.n(i27), i37, bArr, i33, i2, k74Var, n54Var4);
                            bArr4 = bArr;
                            i23 = i2;
                            n54Var3 = n54Var;
                            i24 = e;
                            unsafe3 = unsafe5;
                            i28 = i34;
                            i25 = i37;
                            obj3 = obj;
                        } else {
                            i37 = i37;
                            i19 = i29;
                            i18 = i33;
                            i20 = i34;
                            i5 = 1048575;
                            unsafe = unsafe5;
                            i21 = i26;
                            i22 = i27;
                        }
                        s84Var = this;
                        i4 = i3;
                        n54Var3 = n54Var;
                        i6 = i18;
                        i34 = i20;
                        i27 = i22;
                        i29 = i19;
                        i26 = i21;
                        i7 = i37;
                        obj2 = obj;
                    }
                }
                if (i7 != i4 || i4 == 0) {
                    if (!s84Var.f || (q64Var = n54Var3.d) == q64.c) {
                        i8 = o54.i(i7, bArr, i6, i2, E(obj2), n54Var);
                        i23 = i2;
                    } else {
                        q64Var.b(s84Var.e, i34);
                        i8 = o54.i(i7, bArr, i6, i2, E(obj2), n54Var3);
                        i23 = i2;
                    }
                    i24 = i8;
                    bArr4 = bArr;
                    n54Var3 = n54Var;
                    i28 = i34;
                    obj3 = obj2;
                    i25 = i7;
                    s84Var2 = s84Var;
                    unsafe3 = unsafe;
                } else {
                    i23 = i2;
                    i25 = i7;
                    i24 = i6;
                }
            } else {
                i4 = i3;
                obj2 = obj3;
                unsafe = unsafe3;
                i5 = 1048575;
                s84Var = s84Var2;
            }
        }
        if (i29 != i5) {
            unsafe.putInt(obj2, i29, i26);
        }
        for (int i43 = s84Var.i; i43 < s84Var.j; i43++) {
            int i44 = s84Var.h[i43];
            int i45 = s84Var.a[i44];
            Object k = t94.k(obj2, s84Var.k(i44) & i5);
            if (k != null && s84Var.m(i44) != null) {
                he3.a(s84Var.o(i44));
                throw null;
            }
        }
        if (i4 == 0) {
            if (i24 != i23) {
                throw n74.e();
            }
        } else if (i24 > i23 || i25 != i4) {
            throw n74.e();
        }
        return i24;
    }

    @Override // defpackage.a94
    public final void a(Object obj) {
        int i;
        int i2 = this.i;
        while (true) {
            i = this.j;
            if (i2 >= i) {
                break;
            }
            long k = k(this.h[i2]) & 1048575;
            Object k2 = t94.k(obj, k);
            if (k2 != null) {
                ((j84) k2).i();
                t94.x(obj, k, k2);
            }
            i2++;
        }
        int length = this.h.length;
        while (i < length) {
            this.k.a(obj, this.h[i]);
            i++;
        }
        this.l.g(obj);
        if (this.f) {
            this.m.b(obj);
        }
    }

    @Override // defpackage.a94
    public final void b(Object obj, ca4 ca4Var) {
        if (!this.g) {
            u(obj, ca4Var);
            return;
        }
        if (this.f) {
            this.m.a(obj);
            throw null;
        }
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int k = k(i);
            int i2 = this.a[i];
            switch (j(k)) {
                case 0:
                    if (x(obj, i)) {
                        ca4Var.t(i2, t94.f(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (x(obj, i)) {
                        ca4Var.w(i2, t94.g(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (x(obj, i)) {
                        ca4Var.i(i2, t94.i(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (x(obj, i)) {
                        ca4Var.C(i2, t94.i(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (x(obj, i)) {
                        ca4Var.r(i2, t94.h(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (x(obj, i)) {
                        ca4Var.G(i2, t94.i(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (x(obj, i)) {
                        ca4Var.e(i2, t94.h(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (x(obj, i)) {
                        ca4Var.f(i2, t94.B(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (x(obj, i)) {
                        C(i2, t94.k(obj, k & 1048575), ca4Var);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (x(obj, i)) {
                        ca4Var.q(i2, t94.k(obj, k & 1048575), n(i));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (x(obj, i)) {
                        ca4Var.F(i2, (e64) t94.k(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (x(obj, i)) {
                        ca4Var.b(i2, t94.h(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (x(obj, i)) {
                        ca4Var.o(i2, t94.h(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (x(obj, i)) {
                        ca4Var.v(i2, t94.h(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (x(obj, i)) {
                        ca4Var.k(i2, t94.i(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (x(obj, i)) {
                        ca4Var.g(i2, t94.h(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (x(obj, i)) {
                        ca4Var.I(i2, t94.i(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (x(obj, i)) {
                        ca4Var.a(i2, t94.k(obj, k & 1048575), n(i));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    c94.j(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 19:
                    c94.n(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 20:
                    c94.q(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 21:
                    c94.y(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 22:
                    c94.p(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 23:
                    c94.m(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 24:
                    c94.l(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 25:
                    c94.h(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 26:
                    c94.w(i2, (List) t94.k(obj, k & 1048575), ca4Var);
                    break;
                case 27:
                    c94.r(i2, (List) t94.k(obj, k & 1048575), ca4Var, n(i));
                    break;
                case 28:
                    c94.i(i2, (List) t94.k(obj, k & 1048575), ca4Var);
                    break;
                case 29:
                    c94.x(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 30:
                    c94.k(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 31:
                    c94.s(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 32:
                    c94.t(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 33:
                    c94.u(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 34:
                    c94.v(i2, (List) t94.k(obj, k & 1048575), ca4Var, false);
                    break;
                case 35:
                    c94.j(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 36:
                    c94.n(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 37:
                    c94.q(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 38:
                    c94.y(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 39:
                    c94.p(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 40:
                    c94.m(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 41:
                    c94.l(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 42:
                    c94.h(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 43:
                    c94.x(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 44:
                    c94.k(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 45:
                    c94.s(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 46:
                    c94.t(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 47:
                    c94.u(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 48:
                    c94.v(i2, (List) t94.k(obj, k & 1048575), ca4Var, true);
                    break;
                case 49:
                    c94.o(i2, (List) t94.k(obj, k & 1048575), ca4Var, n(i));
                    break;
                case 50:
                    v(ca4Var, i2, t94.k(obj, k & 1048575), i);
                    break;
                case 51:
                    if (A(obj, i2, i)) {
                        ca4Var.t(i2, H(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (A(obj, i2, i)) {
                        ca4Var.w(i2, I(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (A(obj, i2, i)) {
                        ca4Var.i(i2, l(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (A(obj, i2, i)) {
                        ca4Var.C(i2, l(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (A(obj, i2, i)) {
                        ca4Var.r(i2, L(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (A(obj, i2, i)) {
                        ca4Var.G(i2, l(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (A(obj, i2, i)) {
                        ca4Var.e(i2, L(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (A(obj, i2, i)) {
                        ca4Var.f(i2, B(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (A(obj, i2, i)) {
                        C(i2, t94.k(obj, k & 1048575), ca4Var);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (A(obj, i2, i)) {
                        ca4Var.q(i2, t94.k(obj, k & 1048575), n(i));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (A(obj, i2, i)) {
                        ca4Var.F(i2, (e64) t94.k(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (A(obj, i2, i)) {
                        ca4Var.b(i2, L(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (A(obj, i2, i)) {
                        ca4Var.o(i2, L(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (A(obj, i2, i)) {
                        ca4Var.v(i2, L(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (A(obj, i2, i)) {
                        ca4Var.k(i2, l(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (A(obj, i2, i)) {
                        ca4Var.g(i2, L(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (A(obj, i2, i)) {
                        ca4Var.I(i2, l(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (A(obj, i2, i)) {
                        ca4Var.a(i2, t94.k(obj, k & 1048575), n(i));
                        break;
                    } else {
                        break;
                    }
            }
        }
        j94 j94Var = this.l;
        j94Var.i(j94Var.c(obj), ca4Var);
    }

    @Override // defpackage.a94
    public final boolean c(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.i) {
            int i7 = this.h[i6];
            int i8 = this.a[i7];
            int k = k(i7);
            int i9 = this.a[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = q.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & k) != 0 && !y(obj, i2, i, i3, i11)) {
                return false;
            }
            int j = j(k);
            if (j != 9 && j != 17) {
                if (j != 27) {
                    if (j == 60 || j == 68) {
                        if (A(obj, i8, i2) && !z(obj, k, n(i2))) {
                            return false;
                        }
                    } else if (j != 49) {
                        if (j == 50 && !((j84) t94.k(obj, k & 1048575)).isEmpty()) {
                            he3.a(o(i2));
                            throw null;
                        }
                    }
                }
                List list = (List) t94.k(obj, k & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    a94 n = n(i2);
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        if (!n.c(list.get(i13))) {
                            return false;
                        }
                    }
                }
            } else if (y(obj, i2, i, i3, i11) && !z(obj, k, n(i2))) {
                return false;
            }
            i6++;
            i4 = i;
            i5 = i3;
        }
        if (!this.f) {
            return true;
        }
        this.m.a(obj);
        throw null;
    }

    @Override // defpackage.a94
    public final int d(Object obj) {
        int i;
        int c;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int k = k(i3);
            int i4 = this.a[i3];
            long j = 1048575 & k;
            int i5 = 37;
            switch (j(k)) {
                case 0:
                    i = i2 * 53;
                    c = l74.c(Double.doubleToLongBits(t94.f(obj, j)));
                    i2 = i + c;
                    break;
                case 1:
                    i = i2 * 53;
                    c = Float.floatToIntBits(t94.g(obj, j));
                    i2 = i + c;
                    break;
                case 2:
                    i = i2 * 53;
                    c = l74.c(t94.i(obj, j));
                    i2 = i + c;
                    break;
                case 3:
                    i = i2 * 53;
                    c = l74.c(t94.i(obj, j));
                    i2 = i + c;
                    break;
                case 4:
                    i = i2 * 53;
                    c = t94.h(obj, j);
                    i2 = i + c;
                    break;
                case 5:
                    i = i2 * 53;
                    c = l74.c(t94.i(obj, j));
                    i2 = i + c;
                    break;
                case 6:
                    i = i2 * 53;
                    c = t94.h(obj, j);
                    i2 = i + c;
                    break;
                case 7:
                    i = i2 * 53;
                    c = l74.a(t94.B(obj, j));
                    i2 = i + c;
                    break;
                case 8:
                    i = i2 * 53;
                    c = ((String) t94.k(obj, j)).hashCode();
                    i2 = i + c;
                    break;
                case 9:
                    Object k2 = t94.k(obj, j);
                    if (k2 != null) {
                        i5 = k2.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 10:
                    i = i2 * 53;
                    c = t94.k(obj, j).hashCode();
                    i2 = i + c;
                    break;
                case 11:
                    i = i2 * 53;
                    c = t94.h(obj, j);
                    i2 = i + c;
                    break;
                case 12:
                    i = i2 * 53;
                    c = t94.h(obj, j);
                    i2 = i + c;
                    break;
                case 13:
                    i = i2 * 53;
                    c = t94.h(obj, j);
                    i2 = i + c;
                    break;
                case 14:
                    i = i2 * 53;
                    c = l74.c(t94.i(obj, j));
                    i2 = i + c;
                    break;
                case 15:
                    i = i2 * 53;
                    c = t94.h(obj, j);
                    i2 = i + c;
                    break;
                case 16:
                    i = i2 * 53;
                    c = l74.c(t94.i(obj, j));
                    i2 = i + c;
                    break;
                case 17:
                    Object k3 = t94.k(obj, j);
                    if (k3 != null) {
                        i5 = k3.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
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
                    c = t94.k(obj, j).hashCode();
                    i2 = i + c;
                    break;
                case 50:
                    i = i2 * 53;
                    c = t94.k(obj, j).hashCode();
                    i2 = i + c;
                    break;
                case 51:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = l74.c(Double.doubleToLongBits(H(obj, j)));
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = Float.floatToIntBits(I(obj, j));
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = l74.c(l(obj, j));
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = l74.c(l(obj, j));
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = L(obj, j);
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = l74.c(l(obj, j));
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = L(obj, j);
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = l74.a(B(obj, j));
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = ((String) t94.k(obj, j)).hashCode();
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = t94.k(obj, j).hashCode();
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = t94.k(obj, j).hashCode();
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = L(obj, j);
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = L(obj, j);
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = L(obj, j);
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = l74.c(l(obj, j));
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = L(obj, j);
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = l74.c(l(obj, j));
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = t94.k(obj, j).hashCode();
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i2 * 53) + this.l.c(obj).hashCode();
        if (!this.f) {
            return hashCode;
        }
        this.m.a(obj);
        throw null;
    }

    @Override // defpackage.a94
    public final int e(Object obj) {
        return this.g ? K(obj) : J(obj);
    }

    @Override // defpackage.a94
    public final void f(Object obj, Object obj2) {
        obj2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            int k = k(i);
            long j = 1048575 & k;
            int i2 = this.a[i];
            switch (j(k)) {
                case 0:
                    if (x(obj2, i)) {
                        t94.t(obj, j, t94.f(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (x(obj2, i)) {
                        t94.u(obj, j, t94.g(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (x(obj2, i)) {
                        t94.w(obj, j, t94.i(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (x(obj2, i)) {
                        t94.w(obj, j, t94.i(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (x(obj2, i)) {
                        t94.v(obj, j, t94.h(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (x(obj2, i)) {
                        t94.w(obj, j, t94.i(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (x(obj2, i)) {
                        t94.v(obj, j, t94.h(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (x(obj2, i)) {
                        t94.r(obj, j, t94.B(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (x(obj2, i)) {
                        t94.x(obj, j, t94.k(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    q(obj, obj2, i);
                    break;
                case 10:
                    if (x(obj2, i)) {
                        t94.x(obj, j, t94.k(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (x(obj2, i)) {
                        t94.v(obj, j, t94.h(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (x(obj2, i)) {
                        t94.v(obj, j, t94.h(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (x(obj2, i)) {
                        t94.v(obj, j, t94.h(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (x(obj2, i)) {
                        t94.w(obj, j, t94.i(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (x(obj2, i)) {
                        t94.v(obj, j, t94.h(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (x(obj2, i)) {
                        t94.w(obj, j, t94.i(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    q(obj, obj2, i);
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
                    this.k.b(obj, obj2, j);
                    break;
                case 50:
                    c94.B(this.o, obj, obj2, j);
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
                    if (A(obj2, i2, i)) {
                        t94.x(obj, j, t94.k(obj2, j));
                        t(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    r(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (A(obj2, i2, i)) {
                        t94.x(obj, j, t94.k(obj2, j));
                        t(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    r(obj, obj2, i);
                    break;
            }
        }
        c94.f(this.l, obj, obj2);
        if (this.f) {
            c94.e(this.m, obj, obj2);
        }
    }

    @Override // defpackage.a94
    public final Object g() {
        return ((e74) this.e).y(4, null, null);
    }

    @Override // defpackage.a94
    public final void h(Object obj, byte[] bArr, int i, int i2, n54 n54Var) {
        if (this.g) {
            O(obj, bArr, i, i2, n54Var);
        } else {
            D(obj, bArr, i, i2, 0, n54Var);
        }
    }

    @Override // defpackage.a94
    public final boolean i(Object obj, Object obj2) {
        boolean z;
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int k = k(i);
            long j = k & 1048575;
            switch (j(k)) {
                case 0:
                    if (w(obj, obj2, i) && Double.doubleToLongBits(t94.f(obj, j)) == Double.doubleToLongBits(t94.f(obj2, j))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (w(obj, obj2, i) && Float.floatToIntBits(t94.g(obj, j)) == Float.floatToIntBits(t94.g(obj2, j))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (w(obj, obj2, i) && t94.i(obj, j) == t94.i(obj2, j)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (w(obj, obj2, i) && t94.i(obj, j) == t94.i(obj2, j)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (w(obj, obj2, i) && t94.h(obj, j) == t94.h(obj2, j)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (w(obj, obj2, i) && t94.i(obj, j) == t94.i(obj2, j)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (w(obj, obj2, i) && t94.h(obj, j) == t94.h(obj2, j)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (w(obj, obj2, i) && t94.B(obj, j) == t94.B(obj2, j)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (w(obj, obj2, i) && c94.z(t94.k(obj, j), t94.k(obj2, j))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (w(obj, obj2, i) && c94.z(t94.k(obj, j), t94.k(obj2, j))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (w(obj, obj2, i) && c94.z(t94.k(obj, j), t94.k(obj2, j))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (w(obj, obj2, i) && t94.h(obj, j) == t94.h(obj2, j)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (w(obj, obj2, i) && t94.h(obj, j) == t94.h(obj2, j)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (w(obj, obj2, i) && t94.h(obj, j) == t94.h(obj2, j)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (w(obj, obj2, i) && t94.i(obj, j) == t94.i(obj2, j)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (w(obj, obj2, i) && t94.h(obj, j) == t94.h(obj2, j)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (w(obj, obj2, i) && t94.i(obj, j) == t94.i(obj2, j)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (w(obj, obj2, i) && c94.z(t94.k(obj, j), t94.k(obj2, j))) {
                        continue;
                    }
                    return false;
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
                    z = c94.z(t94.k(obj, j), t94.k(obj2, j));
                    break;
                case 50:
                    z = c94.z(t94.k(obj, j), t94.k(obj2, j));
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
                    long S = S(i) & 1048575;
                    if (t94.h(obj, S) == t94.h(obj2, S) && c94.z(t94.k(obj, j), t94.k(obj2, j))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!z) {
                return false;
            }
        }
        if (!this.l.c(obj).equals(this.l.c(obj2))) {
            return false;
        }
        if (!this.f) {
            return true;
        }
        this.m.a(obj);
        this.m.a(obj2);
        throw null;
    }
}
