package defpackage;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ps3 implements xs3 {
    private static final int[] p = new int[0];
    private static final Unsafe q = qt3.l();
    private final int[] a;
    private final Object[] b;
    private final int c;
    private final int d;
    private final ms3 e;
    private final boolean f;
    private final boolean g;
    private final int[] h;
    private final int i;
    private final int j;
    private final vr3 k;
    private final gt3 l;
    private final oq3 m;
    private final rs3 n;
    private final hs3 o;

    private ps3(int[] iArr, Object[] objArr, int i, int i2, ms3 ms3Var, boolean z, boolean z2, int[] iArr2, int i3, int i4, rs3 rs3Var, vr3 vr3Var, gt3 gt3Var, oq3 oq3Var, hs3 hs3Var, byte[] bArr) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = z;
        boolean z3 = false;
        if (oq3Var != null && oq3Var.c(ms3Var)) {
            z3 = true;
        }
        this.f = z3;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.n = rs3Var;
        this.k = vr3Var;
        this.l = gt3Var;
        this.m = oq3Var;
        this.e = ms3Var;
        this.o = hs3Var;
    }

    private final boolean A(Object obj, int i, int i2) {
        return qt3.h(obj, (long) (S(i2) & 1048575)) == i;
    }

    private static boolean B(Object obj, long j) {
        return ((Boolean) qt3.k(obj, j)).booleanValue();
    }

    private static final void C(int i, Object obj, zt3 zt3Var) {
        if (obj instanceof String) {
            zt3Var.h(i, (String) obj);
        } else {
            zt3Var.F(i, (bq3) obj);
        }
    }

    static ht3 E(Object obj) {
        br3 br3Var = (br3) obj;
        ht3 ht3Var = br3Var.zzc;
        if (ht3Var != ht3.c()) {
            return ht3Var;
        }
        ht3 e = ht3.e();
        br3Var.zzc = e;
        return e;
    }

    static ps3 F(Class cls, js3 js3Var, rs3 rs3Var, vr3 vr3Var, gt3 gt3Var, oq3 oq3Var, hs3 hs3Var) {
        if (js3Var instanceof ws3) {
            return G((ws3) js3Var, rs3Var, vr3Var, gt3Var, oq3Var, hs3Var);
        }
        g03.a(js3Var);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static defpackage.ps3 G(defpackage.ws3 r34, defpackage.rs3 r35, defpackage.vr3 r36, defpackage.gt3 r37, defpackage.oq3 r38, defpackage.hs3 r39) {
        /*
            Method dump skipped, instructions count: 994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps3.G(ws3, rs3, vr3, gt3, oq3, hs3):ps3");
    }

    private static double H(Object obj, long j) {
        return ((Double) qt3.k(obj, j)).doubleValue();
    }

    private static float I(Object obj, long j) {
        return ((Float) qt3.k(obj, j)).floatValue();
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
        int h;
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
                        a = jq3.a(i7 << 3);
                        Q = a + 8;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i4 & i) != 0) {
                        a2 = jq3.a(i7 << 3);
                        Q = a2 + 4;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i4 & i) != 0) {
                        long j3 = unsafe.getLong(obj, j2);
                        a3 = jq3.a(i7 << 3);
                        b = jq3.b(j3);
                        i3 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i4 & i) != 0) {
                        long j4 = unsafe.getLong(obj, j2);
                        a3 = jq3.a(i7 << 3);
                        b = jq3.b(j4);
                        i3 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i4 & i) != 0) {
                        int i10 = unsafe.getInt(obj, j2);
                        a4 = jq3.a(i7 << 3);
                        z = jq3.z(i10);
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i4 & i) != 0) {
                        a = jq3.a(i7 << 3);
                        Q = a + 8;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i4 & i) != 0) {
                        a2 = jq3.a(i7 << 3);
                        Q = a2 + 4;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i4 & i) != 0) {
                        a5 = jq3.a(i7 << 3);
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
                        if (object instanceof bq3) {
                            a6 = jq3.a(i7 << 3);
                            h = ((bq3) object).h();
                            a7 = jq3.a(h);
                            i2 = a6 + a7 + h;
                            i3 += i2;
                            break;
                        } else {
                            a4 = jq3.a(i7 << 3);
                            z = jq3.B((String) object);
                            i2 = a4 + z;
                            i3 += i2;
                        }
                    }
                case 9:
                    if ((i4 & i) != 0) {
                        Q = zs3.Q(i7, unsafe.getObject(obj, j2), n(i6));
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i4 & i) != 0) {
                        bq3 bq3Var = (bq3) unsafe.getObject(obj, j2);
                        a6 = jq3.a(i7 << 3);
                        h = bq3Var.h();
                        a7 = jq3.a(h);
                        i2 = a6 + a7 + h;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i4 & i) != 0) {
                        int i11 = unsafe.getInt(obj, j2);
                        a4 = jq3.a(i7 << 3);
                        z = jq3.a(i11);
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i4 & i) != 0) {
                        int i12 = unsafe.getInt(obj, j2);
                        a4 = jq3.a(i7 << 3);
                        z = jq3.z(i12);
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i4 & i) != 0) {
                        a2 = jq3.a(i7 << 3);
                        Q = a2 + 4;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i4 & i) != 0) {
                        a = jq3.a(i7 << 3);
                        Q = a + 8;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i4 & i) != 0) {
                        int i13 = unsafe.getInt(obj, j2);
                        a4 = jq3.a(i7 << 3);
                        z = jq3.a((i13 >> 31) ^ (i13 + i13));
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i & i4) != 0) {
                        long j5 = unsafe.getLong(obj, j2);
                        a4 = jq3.a(i7 << 3);
                        z = jq3.b((j5 >> 63) ^ (j5 + j5));
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i4 & i) != 0) {
                        Q = jq3.y(i7, (ms3) unsafe.getObject(obj, j2), n(i6));
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    Q = zs3.J(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 19:
                    Q = zs3.H(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 20:
                    Q = zs3.O(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 21:
                    Q = zs3.Z(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 22:
                    Q = zs3.M(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 23:
                    Q = zs3.J(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 24:
                    Q = zs3.H(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 25:
                    Q = zs3.A(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 26:
                    Q = zs3.W(i7, (List) unsafe.getObject(obj, j2));
                    i3 += Q;
                    break;
                case 27:
                    Q = zs3.R(i7, (List) unsafe.getObject(obj, j2), n(i6));
                    i3 += Q;
                    break;
                case 28:
                    Q = zs3.E(i7, (List) unsafe.getObject(obj, j2));
                    i3 += Q;
                    break;
                case 29:
                    Q = zs3.X(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 30:
                    Q = zs3.F(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 31:
                    Q = zs3.H(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 32:
                    Q = zs3.J(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 33:
                    Q = zs3.S(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 34:
                    Q = zs3.U(i7, (List) unsafe.getObject(obj, j2), false);
                    i3 += Q;
                    break;
                case 35:
                    z = zs3.K((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    z = zs3.I((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    z = zs3.P((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    z = zs3.a0((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    z = zs3.N((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    z = zs3.K((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    z = zs3.I((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    z = zs3.D((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    z = zs3.Y((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    z = zs3.G((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    z = zs3.I((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    z = zs3.K((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    z = zs3.T((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    z = zs3.V((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i7);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    Q = zs3.L(i7, (List) unsafe.getObject(obj, j2), n(i6));
                    i3 += Q;
                    break;
                case 50:
                    hs3.a(i7, unsafe.getObject(obj, j2), o(i6));
                    break;
                case 51:
                    if (A(obj, i7, i6)) {
                        a = jq3.a(i7 << 3);
                        Q = a + 8;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (A(obj, i7, i6)) {
                        a2 = jq3.a(i7 << 3);
                        Q = a2 + 4;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (A(obj, i7, i6)) {
                        long l = l(obj, j2);
                        a3 = jq3.a(i7 << 3);
                        b = jq3.b(l);
                        i3 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (A(obj, i7, i6)) {
                        long l2 = l(obj, j2);
                        a3 = jq3.a(i7 << 3);
                        b = jq3.b(l2);
                        i3 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (A(obj, i7, i6)) {
                        int L = L(obj, j2);
                        a4 = jq3.a(i7 << 3);
                        z = jq3.z(L);
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (A(obj, i7, i6)) {
                        a = jq3.a(i7 << 3);
                        Q = a + 8;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (A(obj, i7, i6)) {
                        a2 = jq3.a(i7 << 3);
                        Q = a2 + 4;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (A(obj, i7, i6)) {
                        a5 = jq3.a(i7 << 3);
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
                        if (object2 instanceof bq3) {
                            a6 = jq3.a(i7 << 3);
                            h = ((bq3) object2).h();
                            a7 = jq3.a(h);
                            i2 = a6 + a7 + h;
                            i3 += i2;
                            break;
                        } else {
                            a4 = jq3.a(i7 << 3);
                            z = jq3.B((String) object2);
                            i2 = a4 + z;
                            i3 += i2;
                        }
                    }
                case 60:
                    if (A(obj, i7, i6)) {
                        Q = zs3.Q(i7, unsafe.getObject(obj, j2), n(i6));
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (A(obj, i7, i6)) {
                        bq3 bq3Var2 = (bq3) unsafe.getObject(obj, j2);
                        a6 = jq3.a(i7 << 3);
                        h = bq3Var2.h();
                        a7 = jq3.a(h);
                        i2 = a6 + a7 + h;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (A(obj, i7, i6)) {
                        int L2 = L(obj, j2);
                        a4 = jq3.a(i7 << 3);
                        z = jq3.a(L2);
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (A(obj, i7, i6)) {
                        int L3 = L(obj, j2);
                        a4 = jq3.a(i7 << 3);
                        z = jq3.z(L3);
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (A(obj, i7, i6)) {
                        a2 = jq3.a(i7 << 3);
                        Q = a2 + 4;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (A(obj, i7, i6)) {
                        a = jq3.a(i7 << 3);
                        Q = a + 8;
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (A(obj, i7, i6)) {
                        int L4 = L(obj, j2);
                        a4 = jq3.a(i7 << 3);
                        z = jq3.a((L4 >> 31) ^ (L4 + L4));
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (A(obj, i7, i6)) {
                        long l3 = l(obj, j2);
                        a4 = jq3.a(i7 << 3);
                        z = jq3.b((l3 >> 63) ^ (l3 + l3));
                        i2 = a4 + z;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (A(obj, i7, i6)) {
                        Q = jq3.y(i7, (ms3) unsafe.getObject(obj, j2), n(i6));
                        i3 += Q;
                        break;
                    } else {
                        break;
                    }
            }
        }
        gt3 gt3Var = this.l;
        int a9 = i3 + gt3Var.a(gt3Var.c(obj));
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
        int h;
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
            if (j >= sq3.Y.a() && j <= sq3.l0.a()) {
                int i5 = this.a[i3 + 2];
            }
            switch (j) {
                case 0:
                    if (x(obj, i3)) {
                        a = jq3.a(i4 << 3);
                        Q = a + 8;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (x(obj, i3)) {
                        a2 = jq3.a(i4 << 3);
                        Q = a2 + 4;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (x(obj, i3)) {
                        long i6 = qt3.i(obj, j2);
                        a3 = jq3.a(i4 << 3);
                        b = jq3.b(i6);
                        i2 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (x(obj, i3)) {
                        long i7 = qt3.i(obj, j2);
                        a3 = jq3.a(i4 << 3);
                        b = jq3.b(i7);
                        i2 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (x(obj, i3)) {
                        int h2 = qt3.h(obj, j2);
                        a4 = jq3.a(i4 << 3);
                        z = jq3.z(h2);
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (x(obj, i3)) {
                        a = jq3.a(i4 << 3);
                        Q = a + 8;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (x(obj, i3)) {
                        a2 = jq3.a(i4 << 3);
                        Q = a2 + 4;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (x(obj, i3)) {
                        a5 = jq3.a(i4 << 3);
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
                        Object k2 = qt3.k(obj, j2);
                        if (k2 instanceof bq3) {
                            a6 = jq3.a(i4 << 3);
                            h = ((bq3) k2).h();
                            a7 = jq3.a(h);
                            i = a6 + a7 + h;
                            i2 += i;
                            break;
                        } else {
                            a4 = jq3.a(i4 << 3);
                            z = jq3.B((String) k2);
                            i = a4 + z;
                            i2 += i;
                        }
                    }
                case 9:
                    if (x(obj, i3)) {
                        Q = zs3.Q(i4, qt3.k(obj, j2), n(i3));
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (x(obj, i3)) {
                        bq3 bq3Var = (bq3) qt3.k(obj, j2);
                        a6 = jq3.a(i4 << 3);
                        h = bq3Var.h();
                        a7 = jq3.a(h);
                        i = a6 + a7 + h;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (x(obj, i3)) {
                        int h3 = qt3.h(obj, j2);
                        a4 = jq3.a(i4 << 3);
                        z = jq3.a(h3);
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (x(obj, i3)) {
                        int h4 = qt3.h(obj, j2);
                        a4 = jq3.a(i4 << 3);
                        z = jq3.z(h4);
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (x(obj, i3)) {
                        a2 = jq3.a(i4 << 3);
                        Q = a2 + 4;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (x(obj, i3)) {
                        a = jq3.a(i4 << 3);
                        Q = a + 8;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (x(obj, i3)) {
                        int h5 = qt3.h(obj, j2);
                        a4 = jq3.a(i4 << 3);
                        z = jq3.a((h5 >> 31) ^ (h5 + h5));
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (x(obj, i3)) {
                        long i8 = qt3.i(obj, j2);
                        a4 = jq3.a(i4 << 3);
                        z = jq3.b((i8 >> 63) ^ (i8 + i8));
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (x(obj, i3)) {
                        Q = jq3.y(i4, (ms3) qt3.k(obj, j2), n(i3));
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    Q = zs3.J(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 19:
                    Q = zs3.H(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 20:
                    Q = zs3.O(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 21:
                    Q = zs3.Z(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 22:
                    Q = zs3.M(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 23:
                    Q = zs3.J(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 24:
                    Q = zs3.H(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 25:
                    Q = zs3.A(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 26:
                    Q = zs3.W(i4, (List) qt3.k(obj, j2));
                    i2 += Q;
                    break;
                case 27:
                    Q = zs3.R(i4, (List) qt3.k(obj, j2), n(i3));
                    i2 += Q;
                    break;
                case 28:
                    Q = zs3.E(i4, (List) qt3.k(obj, j2));
                    i2 += Q;
                    break;
                case 29:
                    Q = zs3.X(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 30:
                    Q = zs3.F(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 31:
                    Q = zs3.H(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 32:
                    Q = zs3.J(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 33:
                    Q = zs3.S(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 34:
                    Q = zs3.U(i4, (List) qt3.k(obj, j2), false);
                    i2 += Q;
                    break;
                case 35:
                    z = zs3.K((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    z = zs3.I((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    z = zs3.P((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    z = zs3.a0((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    z = zs3.N((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    z = zs3.K((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    z = zs3.I((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    z = zs3.D((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    z = zs3.Y((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    z = zs3.G((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    z = zs3.I((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    z = zs3.K((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    z = zs3.T((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    z = zs3.V((List) unsafe.getObject(obj, j2));
                    if (z > 0) {
                        C = jq3.C(i4);
                        a8 = jq3.a(z);
                        a4 = C + a8;
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    Q = zs3.L(i4, (List) qt3.k(obj, j2), n(i3));
                    i2 += Q;
                    break;
                case 50:
                    hs3.a(i4, qt3.k(obj, j2), o(i3));
                    break;
                case 51:
                    if (A(obj, i4, i3)) {
                        a = jq3.a(i4 << 3);
                        Q = a + 8;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (A(obj, i4, i3)) {
                        a2 = jq3.a(i4 << 3);
                        Q = a2 + 4;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (A(obj, i4, i3)) {
                        long l = l(obj, j2);
                        a3 = jq3.a(i4 << 3);
                        b = jq3.b(l);
                        i2 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (A(obj, i4, i3)) {
                        long l2 = l(obj, j2);
                        a3 = jq3.a(i4 << 3);
                        b = jq3.b(l2);
                        i2 += a3 + b;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (A(obj, i4, i3)) {
                        int L = L(obj, j2);
                        a4 = jq3.a(i4 << 3);
                        z = jq3.z(L);
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (A(obj, i4, i3)) {
                        a = jq3.a(i4 << 3);
                        Q = a + 8;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (A(obj, i4, i3)) {
                        a2 = jq3.a(i4 << 3);
                        Q = a2 + 4;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (A(obj, i4, i3)) {
                        a5 = jq3.a(i4 << 3);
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
                        Object k3 = qt3.k(obj, j2);
                        if (k3 instanceof bq3) {
                            a6 = jq3.a(i4 << 3);
                            h = ((bq3) k3).h();
                            a7 = jq3.a(h);
                            i = a6 + a7 + h;
                            i2 += i;
                            break;
                        } else {
                            a4 = jq3.a(i4 << 3);
                            z = jq3.B((String) k3);
                            i = a4 + z;
                            i2 += i;
                        }
                    }
                case 60:
                    if (A(obj, i4, i3)) {
                        Q = zs3.Q(i4, qt3.k(obj, j2), n(i3));
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (A(obj, i4, i3)) {
                        bq3 bq3Var2 = (bq3) qt3.k(obj, j2);
                        a6 = jq3.a(i4 << 3);
                        h = bq3Var2.h();
                        a7 = jq3.a(h);
                        i = a6 + a7 + h;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (A(obj, i4, i3)) {
                        int L2 = L(obj, j2);
                        a4 = jq3.a(i4 << 3);
                        z = jq3.a(L2);
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (A(obj, i4, i3)) {
                        int L3 = L(obj, j2);
                        a4 = jq3.a(i4 << 3);
                        z = jq3.z(L3);
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (A(obj, i4, i3)) {
                        a2 = jq3.a(i4 << 3);
                        Q = a2 + 4;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (A(obj, i4, i3)) {
                        a = jq3.a(i4 << 3);
                        Q = a + 8;
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (A(obj, i4, i3)) {
                        int L4 = L(obj, j2);
                        a4 = jq3.a(i4 << 3);
                        z = jq3.a((L4 >> 31) ^ (L4 + L4));
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (A(obj, i4, i3)) {
                        long l3 = l(obj, j2);
                        a4 = jq3.a(i4 << 3);
                        z = jq3.b((l3 >> 63) ^ (l3 + l3));
                        i = a4 + z;
                        i2 += i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (A(obj, i4, i3)) {
                        Q = jq3.y(i4, (ms3) qt3.k(obj, j2), n(i3));
                        i2 += Q;
                        break;
                    } else {
                        break;
                    }
            }
        }
        gt3 gt3Var = this.l;
        return i2 + gt3Var.a(gt3Var.c(obj));
    }

    private static int L(Object obj, long j) {
        return ((Integer) qt3.k(obj, j)).intValue();
    }

    private final int M(Object obj, byte[] bArr, int i, int i2, int i3, long j, kp3 kp3Var) {
        Unsafe unsafe = q;
        Object o = o(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((gs3) object).l()) {
            gs3 h = gs3.g().h();
            hs3.b(h, object);
            unsafe.putObject(obj, j, h);
        }
        g03.a(o);
        throw null;
    }

    private final int N(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, kp3 kp3Var) {
        Object object;
        Unsafe unsafe = q;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(lp3.n(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(lp3.b(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int m = lp3.m(bArr, i, kp3Var);
                unsafe.putObject(obj, j, Long.valueOf(kp3Var.b));
                unsafe.putInt(obj, j2, i4);
                return m;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int j3 = lp3.j(bArr, i, kp3Var);
                unsafe.putObject(obj, j, Integer.valueOf(kp3Var.a));
                unsafe.putInt(obj, j2, i4);
                return j3;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(lp3.n(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(lp3.b(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int m2 = lp3.m(bArr, i, kp3Var);
                unsafe.putObject(obj, j, Boolean.valueOf(kp3Var.b != 0));
                unsafe.putInt(obj, j2, i4);
                return m2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int j4 = lp3.j(bArr, i, kp3Var);
                int i9 = kp3Var.a;
                if (i9 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !yt3.f(bArr, j4, j4 + i9)) {
                        throw kr3.c();
                    }
                    unsafe.putObject(obj, j, new String(bArr, j4, i9, ir3.b));
                    j4 += i9;
                }
                unsafe.putInt(obj, j2, i4);
                return j4;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int d = lp3.d(n(i8), bArr, i, i2, kp3Var);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                if (object == null) {
                    unsafe.putObject(obj, j, kp3Var.c);
                } else {
                    unsafe.putObject(obj, j, ir3.g(object, kp3Var.c));
                }
                unsafe.putInt(obj, j2, i4);
                return d;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int a = lp3.a(bArr, i, kp3Var);
                unsafe.putObject(obj, j, kp3Var.c);
                unsafe.putInt(obj, j2, i4);
                return a;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int j5 = lp3.j(bArr, i, kp3Var);
                int i10 = kp3Var.a;
                er3 m3 = m(i8);
                if (m3 != null && !m3.a(i10)) {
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
                int j6 = lp3.j(bArr, i, kp3Var);
                unsafe.putObject(obj, j, Integer.valueOf(fq3.a(kp3Var.a)));
                unsafe.putInt(obj, j2, i4);
                return j6;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int m4 = lp3.m(bArr, i, kp3Var);
                unsafe.putObject(obj, j, Long.valueOf(fq3.b(kp3Var.b)));
                unsafe.putInt(obj, j2, i4);
                return m4;
            case 68:
                if (i5 == 3) {
                    int c = lp3.c(n(i8), bArr, i, i2, (i3 & (-8)) | 4, kp3Var);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j, kp3Var.c);
                    } else {
                        unsafe.putObject(obj, j, ir3.g(object, kp3Var.c));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return c;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x007f. Please report as an issue. */
    private final int O(Object obj, byte[] bArr, int i, int i2, kp3 kp3Var) {
        Object obj2;
        Unsafe unsafe;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ps3 ps3Var = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        int i12 = i2;
        kp3 kp3Var2 = kp3Var;
        Unsafe unsafe2 = q;
        int i13 = -1;
        int i14 = i;
        int i15 = -1;
        int i16 = 0;
        int i17 = 1048575;
        int i18 = 0;
        while (i14 < i12) {
            int i19 = i14 + 1;
            int i20 = bArr2[i14];
            if (i20 < 0) {
                i19 = lp3.k(i20, bArr2, i19, kp3Var2);
                i20 = kp3Var2.a;
            }
            int i21 = i19;
            int i22 = i20 >>> 3;
            int i23 = i20 & 7;
            int R = i22 > i15 ? ps3Var.R(i22, i16 / 3) : ps3Var.Q(i22);
            if (R == i13) {
                obj2 = obj3;
                unsafe = unsafe2;
                i3 = i20;
                i4 = i22;
                i5 = 0;
            } else {
                int[] iArr = ps3Var.a;
                int i24 = iArr[R + 1];
                int j = j(i24);
                int i25 = i20;
                int i26 = R;
                long j2 = i24 & 1048575;
                if (j <= 17) {
                    int i27 = iArr[i26 + 2];
                    int i28 = 1 << (i27 >>> 20);
                    int i29 = i27 & 1048575;
                    if (i29 != i17) {
                        int i30 = 1048575;
                        if (i17 != 1048575) {
                            unsafe2.putInt(obj3, i17, i18);
                            i30 = 1048575;
                        }
                        if (i29 != i30) {
                            i18 = unsafe2.getInt(obj3, i29);
                        }
                        i17 = i29;
                    }
                    switch (j) {
                        case 0:
                            i11 = i26;
                            if (i23 != 1) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                qt3.t(obj3, j2, Double.longBitsToDouble(lp3.n(bArr2, i21)));
                                i14 = i21 + 8;
                                i18 |= i28;
                                i12 = i2;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                break;
                            }
                        case 1:
                            i11 = i26;
                            if (i23 != 5) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                qt3.u(obj3, j2, Float.intBitsToFloat(lp3.b(bArr2, i21)));
                                i14 = i21 + 4;
                                i18 |= i28;
                                i12 = i2;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                break;
                            }
                        case 2:
                        case 3:
                            i11 = i26;
                            if (i23 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                int m = lp3.m(bArr2, i21, kp3Var2);
                                Unsafe unsafe3 = unsafe2;
                                Object obj4 = obj3;
                                unsafe3.putLong(obj4, j2, kp3Var2.b);
                                unsafe2 = unsafe3;
                                obj3 = obj4;
                                i18 |= i28;
                                i14 = m;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                i12 = i2;
                                break;
                            }
                        case 4:
                        case 11:
                            i11 = i26;
                            if (i23 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                int j3 = lp3.j(bArr2, i21, kp3Var2);
                                unsafe2.putInt(obj3, j2, kp3Var2.a);
                                i18 |= i28;
                                i12 = i2;
                                i14 = j3;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                break;
                            }
                        case 5:
                        case 14:
                            i11 = i26;
                            if (i23 != 1) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                Unsafe unsafe4 = unsafe2;
                                Object obj5 = obj3;
                                unsafe4.putLong(obj5, j2, lp3.n(bArr2, i21));
                                unsafe2 = unsafe4;
                                obj3 = obj5;
                                i14 = i21 + 8;
                                i18 |= i28;
                                i12 = i2;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                break;
                            }
                        case 6:
                        case 13:
                            i11 = i26;
                            if (i23 != 5) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                unsafe2.putInt(obj3, j2, lp3.b(bArr2, i21));
                                i14 = i21 + 4;
                                i18 |= i28;
                                i12 = i2;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                break;
                            }
                        case 7:
                            i11 = i26;
                            if (i23 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                i14 = lp3.m(bArr2, i21, kp3Var2);
                                qt3.r(obj3, j2, kp3Var2.b != 0);
                                i18 |= i28;
                                i12 = i2;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                break;
                            }
                        case 8:
                            i11 = i26;
                            if (i23 != 2) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                i14 = (536870912 & i24) == 0 ? lp3.g(bArr2, i21, kp3Var2) : lp3.h(bArr2, i21, kp3Var2);
                                unsafe2.putObject(obj3, j2, kp3Var2.c);
                                i18 |= i28;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                break;
                            }
                        case 9:
                            i11 = i26;
                            if (i23 != 2) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                i14 = lp3.d(ps3Var.n(i11), bArr2, i21, i12, kp3Var2);
                                Object object = unsafe2.getObject(obj3, j2);
                                if (object == null) {
                                    unsafe2.putObject(obj3, j2, kp3Var2.c);
                                } else {
                                    unsafe2.putObject(obj3, j2, ir3.g(object, kp3Var2.c));
                                }
                                i18 |= i28;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                break;
                            }
                        case 10:
                            i11 = i26;
                            if (i23 != 2) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                i14 = lp3.a(bArr2, i21, kp3Var2);
                                unsafe2.putObject(obj3, j2, kp3Var2.c);
                                i18 |= i28;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                break;
                            }
                        case 12:
                            i11 = i26;
                            if (i23 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                i14 = lp3.j(bArr2, i21, kp3Var2);
                                unsafe2.putInt(obj3, j2, kp3Var2.a);
                                i18 |= i28;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                break;
                            }
                        case 15:
                            i11 = i26;
                            if (i23 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                i14 = lp3.j(bArr2, i21, kp3Var2);
                                unsafe2.putInt(obj3, j2, fq3.a(kp3Var2.a));
                                i18 |= i28;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                break;
                            }
                        case 16:
                            if (i23 != 0) {
                                i11 = i26;
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i4 = i22;
                                i5 = i11;
                                i3 = i25;
                                break;
                            } else {
                                int m2 = lp3.m(bArr2, i21, kp3Var2);
                                Unsafe unsafe5 = unsafe2;
                                Object obj6 = obj3;
                                i11 = i26;
                                unsafe5.putLong(obj6, j2, fq3.b(kp3Var2.b));
                                unsafe2 = unsafe5;
                                obj3 = obj6;
                                i18 |= i28;
                                i14 = m2;
                                i15 = i22;
                                i16 = i11;
                                i13 = -1;
                                break;
                            }
                        default:
                            i11 = i26;
                            obj2 = obj3;
                            unsafe = unsafe2;
                            i4 = i22;
                            i5 = i11;
                            i3 = i25;
                            break;
                    }
                } else {
                    i5 = i26;
                    if (j != 27) {
                        i6 = i21;
                        Unsafe unsafe6 = unsafe2;
                        if (j <= 49) {
                            i7 = i18;
                            unsafe = unsafe6;
                            i9 = i17;
                            int P = ps3Var.P(obj, bArr, i6, i2, i25, i22, i23, i5, i24, j, j2, kp3Var);
                            i8 = i25;
                            i10 = i22;
                            if (P != i6) {
                                ps3Var = this;
                                obj3 = obj;
                                kp3Var2 = kp3Var;
                                i14 = P;
                                i16 = i5;
                                i15 = i10;
                                i17 = i9;
                                i18 = i7;
                                unsafe2 = unsafe;
                                i13 = -1;
                                bArr2 = bArr;
                                i12 = i2;
                            } else {
                                obj2 = obj;
                                i21 = P;
                                i4 = i10;
                                i3 = i8;
                            }
                        } else {
                            i7 = i18;
                            unsafe = unsafe6;
                            i8 = i25;
                            i9 = i17;
                            i10 = i22;
                            if (j != 50) {
                                i4 = i10;
                                int N = N(obj, bArr, i6, i2, i8, i4, i23, i24, j, j2, i5, kp3Var);
                                obj2 = obj;
                                i3 = i8;
                                i5 = i5;
                                if (N != i6) {
                                    ps3Var = this;
                                    kp3Var2 = kp3Var;
                                    i15 = i4;
                                    i14 = N;
                                    i16 = i5;
                                    obj3 = obj2;
                                    i17 = i9;
                                    i18 = i7;
                                    unsafe2 = unsafe;
                                    i13 = -1;
                                    bArr2 = bArr;
                                    i12 = i2;
                                } else {
                                    i21 = N;
                                }
                            } else if (i23 == 2) {
                                int M = M(obj, bArr, i6, i2, i5, j2, kp3Var);
                                i5 = i5;
                                if (M != i6) {
                                    ps3Var = this;
                                    obj3 = obj;
                                    bArr2 = bArr;
                                    kp3Var2 = kp3Var;
                                    i14 = M;
                                    i16 = i5;
                                    i15 = i10;
                                    i17 = i9;
                                    i18 = i7;
                                    unsafe2 = unsafe;
                                    i13 = -1;
                                    i12 = i2;
                                } else {
                                    obj2 = obj;
                                    i21 = M;
                                    i4 = i10;
                                    i3 = i8;
                                }
                            } else {
                                i5 = i5;
                                obj2 = obj;
                                i21 = i6;
                                i4 = i10;
                                i3 = i8;
                            }
                        }
                    } else if (i23 == 2) {
                        hr3 hr3Var = (hr3) unsafe2.getObject(obj3, j2);
                        if (!hr3Var.c()) {
                            int size = hr3Var.size();
                            hr3Var = hr3Var.j(size == 0 ? 10 : size + size);
                            unsafe2.putObject(obj3, j2, hr3Var);
                        }
                        int e = lp3.e(ps3Var.n(i5), i25, bArr2, i21, i2, hr3Var, kp3Var2);
                        bArr2 = bArr;
                        kp3Var2 = kp3Var;
                        i14 = e;
                        i16 = i5;
                        unsafe2 = unsafe2;
                        i15 = i22;
                        i13 = -1;
                        obj3 = obj;
                        i12 = i2;
                    } else {
                        i6 = i21;
                        i9 = i17;
                        i7 = i18;
                        unsafe = unsafe2;
                        i10 = i22;
                        i8 = i25;
                        obj2 = obj;
                        i21 = i6;
                        i4 = i10;
                        i3 = i8;
                    }
                    i17 = i9;
                    i18 = i7;
                }
            }
            int i31 = lp3.i(i3, bArr, i21, i2, E(obj2), kp3Var);
            bArr2 = bArr;
            kp3Var2 = kp3Var;
            i15 = i4;
            i16 = i5;
            obj3 = obj2;
            unsafe2 = unsafe;
            i13 = -1;
            i12 = i2;
            i14 = i31;
            ps3Var = this;
        }
        Object obj7 = obj3;
        Unsafe unsafe7 = unsafe2;
        int i32 = i12;
        int i33 = i17;
        int i34 = i18;
        if (i33 != 1048575) {
            unsafe7.putInt(obj7, i33, i34);
        }
        if (i14 == i32) {
            return i14;
        }
        throw kr3.e();
    }

    private final int P(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, kp3 kp3Var) {
        int l;
        Unsafe unsafe = q;
        hr3 hr3Var = (hr3) unsafe.getObject(obj, j2);
        if (!hr3Var.c()) {
            int size = hr3Var.size();
            hr3Var = hr3Var.j(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, hr3Var);
        }
        hr3 hr3Var2 = hr3Var;
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                    if (i5 == 1) {
                        g03.a(hr3Var2);
                        Double.longBitsToDouble(lp3.n(bArr, i));
                        throw null;
                    }
                    return i;
                }
                g03.a(hr3Var2);
                int j3 = lp3.j(bArr, i, kp3Var);
                int i8 = kp3Var.a + j3;
                if (j3 < i8) {
                    Double.longBitsToDouble(lp3.n(bArr, j3));
                    throw null;
                }
                if (j3 == i8) {
                    return j3;
                }
                throw kr3.f();
            case 19:
            case 36:
                if (i5 != 2) {
                    if (i5 == 5) {
                        g03.a(hr3Var2);
                        Float.intBitsToFloat(lp3.b(bArr, i));
                        throw null;
                    }
                    return i;
                }
                g03.a(hr3Var2);
                int j4 = lp3.j(bArr, i, kp3Var);
                int i9 = kp3Var.a + j4;
                if (j4 < i9) {
                    Float.intBitsToFloat(lp3.b(bArr, j4));
                    throw null;
                }
                if (j4 == i9) {
                    return j4;
                }
                throw kr3.f();
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    bs3 bs3Var = (bs3) hr3Var2;
                    int j5 = lp3.j(bArr, i, kp3Var);
                    int i10 = kp3Var.a + j5;
                    while (j5 < i10) {
                        j5 = lp3.m(bArr, j5, kp3Var);
                        bs3Var.h(kp3Var.b);
                    }
                    if (j5 == i10) {
                        return j5;
                    }
                    throw kr3.f();
                }
                if (i5 == 0) {
                    bs3 bs3Var2 = (bs3) hr3Var2;
                    int m = lp3.m(bArr, i, kp3Var);
                    bs3Var2.h(kp3Var.b);
                    while (m < i2) {
                        int j6 = lp3.j(bArr, m, kp3Var);
                        if (i3 != kp3Var.a) {
                            return m;
                        }
                        m = lp3.m(bArr, j6, kp3Var);
                        bs3Var2.h(kp3Var.b);
                    }
                    return m;
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return lp3.f(bArr, i, hr3Var2, kp3Var);
                }
                if (i5 == 0) {
                    return lp3.l(i3, bArr, i, i2, hr3Var2, kp3Var);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    bs3 bs3Var3 = (bs3) hr3Var2;
                    int j7 = lp3.j(bArr, i, kp3Var);
                    int i11 = kp3Var.a + j7;
                    while (j7 < i11) {
                        bs3Var3.h(lp3.n(bArr, j7));
                        j7 += 8;
                    }
                    if (j7 == i11) {
                        return j7;
                    }
                    throw kr3.f();
                }
                if (i5 == 1) {
                    bs3 bs3Var4 = (bs3) hr3Var2;
                    bs3Var4.h(lp3.n(bArr, i));
                    int i12 = i + 8;
                    while (i12 < i2) {
                        int j8 = lp3.j(bArr, i12, kp3Var);
                        if (i3 != kp3Var.a) {
                            return i12;
                        }
                        bs3Var4.h(lp3.n(bArr, j8));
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
                    cr3 cr3Var = (cr3) hr3Var2;
                    int j9 = lp3.j(bArr, i, kp3Var);
                    int i13 = kp3Var.a + j9;
                    while (j9 < i13) {
                        cr3Var.i(lp3.b(bArr, j9));
                        j9 += 4;
                    }
                    if (j9 == i13) {
                        return j9;
                    }
                    throw kr3.f();
                }
                if (i5 == 5) {
                    cr3 cr3Var2 = (cr3) hr3Var2;
                    cr3Var2.i(lp3.b(bArr, i));
                    int i14 = i + 4;
                    while (i14 < i2) {
                        int j10 = lp3.j(bArr, i14, kp3Var);
                        if (i3 != kp3Var.a) {
                            return i14;
                        }
                        cr3Var2.i(lp3.b(bArr, j10));
                        i14 = j10 + 4;
                    }
                    return i14;
                }
                return i;
            case 25:
            case 42:
                if (i5 != 2) {
                    if (i5 == 0) {
                        g03.a(hr3Var2);
                        lp3.m(bArr, i, kp3Var);
                        long j11 = kp3Var.b;
                        throw null;
                    }
                    return i;
                }
                g03.a(hr3Var2);
                int j12 = lp3.j(bArr, i, kp3Var);
                int i15 = kp3Var.a + j12;
                if (j12 < i15) {
                    lp3.m(bArr, j12, kp3Var);
                    throw null;
                }
                if (j12 == i15) {
                    return j12;
                }
                throw kr3.f();
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int j13 = lp3.j(bArr, i, kp3Var);
                        int i16 = kp3Var.a;
                        if (i16 < 0) {
                            throw kr3.d();
                        }
                        if (i16 == 0) {
                            hr3Var2.add("");
                        } else {
                            hr3Var2.add(new String(bArr, j13, i16, ir3.b));
                            j13 += i16;
                        }
                        while (j13 < i2) {
                            int j14 = lp3.j(bArr, j13, kp3Var);
                            if (i3 != kp3Var.a) {
                                return j13;
                            }
                            j13 = lp3.j(bArr, j14, kp3Var);
                            int i17 = kp3Var.a;
                            if (i17 < 0) {
                                throw kr3.d();
                            }
                            if (i17 == 0) {
                                hr3Var2.add("");
                            } else {
                                hr3Var2.add(new String(bArr, j13, i17, ir3.b));
                                j13 += i17;
                            }
                        }
                        return j13;
                    }
                    int j15 = lp3.j(bArr, i, kp3Var);
                    int i18 = kp3Var.a;
                    if (i18 < 0) {
                        throw kr3.d();
                    }
                    if (i18 == 0) {
                        hr3Var2.add("");
                    } else {
                        int i19 = j15 + i18;
                        if (!yt3.f(bArr, j15, i19)) {
                            throw kr3.c();
                        }
                        hr3Var2.add(new String(bArr, j15, i18, ir3.b));
                        j15 = i19;
                    }
                    while (j15 < i2) {
                        int j16 = lp3.j(bArr, j15, kp3Var);
                        if (i3 != kp3Var.a) {
                            return j15;
                        }
                        j15 = lp3.j(bArr, j16, kp3Var);
                        int i20 = kp3Var.a;
                        if (i20 < 0) {
                            throw kr3.d();
                        }
                        if (i20 == 0) {
                            hr3Var2.add("");
                        } else {
                            int i21 = j15 + i20;
                            if (!yt3.f(bArr, j15, i21)) {
                                throw kr3.c();
                            }
                            hr3Var2.add(new String(bArr, j15, i20, ir3.b));
                            j15 = i21;
                        }
                    }
                    return j15;
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return lp3.e(n(i6), i3, bArr, i, i2, hr3Var2, kp3Var);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int j17 = lp3.j(bArr, i, kp3Var);
                    int i22 = kp3Var.a;
                    if (i22 < 0) {
                        throw kr3.d();
                    }
                    if (i22 > bArr.length - j17) {
                        throw kr3.f();
                    }
                    if (i22 == 0) {
                        hr3Var2.add(bq3.n);
                    } else {
                        hr3Var2.add(bq3.s(bArr, j17, i22));
                        j17 += i22;
                    }
                    while (j17 < i2) {
                        int j18 = lp3.j(bArr, j17, kp3Var);
                        if (i3 != kp3Var.a) {
                            return j17;
                        }
                        j17 = lp3.j(bArr, j18, kp3Var);
                        int i23 = kp3Var.a;
                        if (i23 < 0) {
                            throw kr3.d();
                        }
                        if (i23 > bArr.length - j17) {
                            throw kr3.f();
                        }
                        if (i23 == 0) {
                            hr3Var2.add(bq3.n);
                        } else {
                            hr3Var2.add(bq3.s(bArr, j17, i23));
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
                        l = lp3.l(i3, bArr, i, i2, hr3Var2, kp3Var);
                    }
                    return i;
                }
                l = lp3.f(bArr, i, hr3Var2, kp3Var);
                br3 br3Var = (br3) obj;
                ht3 ht3Var = br3Var.zzc;
                Object c = zs3.c(i4, hr3Var2, m(i6), ht3Var != ht3.c() ? ht3Var : null, this.l);
                if (c == null) {
                    return l;
                }
                br3Var.zzc = (ht3) c;
                return l;
            case 33:
            case 47:
                if (i5 == 2) {
                    cr3 cr3Var3 = (cr3) hr3Var2;
                    int j19 = lp3.j(bArr, i, kp3Var);
                    int i24 = kp3Var.a + j19;
                    while (j19 < i24) {
                        j19 = lp3.j(bArr, j19, kp3Var);
                        cr3Var3.i(fq3.a(kp3Var.a));
                    }
                    if (j19 == i24) {
                        return j19;
                    }
                    throw kr3.f();
                }
                if (i5 == 0) {
                    cr3 cr3Var4 = (cr3) hr3Var2;
                    int j20 = lp3.j(bArr, i, kp3Var);
                    cr3Var4.i(fq3.a(kp3Var.a));
                    while (j20 < i2) {
                        int j21 = lp3.j(bArr, j20, kp3Var);
                        if (i3 != kp3Var.a) {
                            return j20;
                        }
                        j20 = lp3.j(bArr, j21, kp3Var);
                        cr3Var4.i(fq3.a(kp3Var.a));
                    }
                    return j20;
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    bs3 bs3Var5 = (bs3) hr3Var2;
                    int j22 = lp3.j(bArr, i, kp3Var);
                    int i25 = kp3Var.a + j22;
                    while (j22 < i25) {
                        j22 = lp3.m(bArr, j22, kp3Var);
                        bs3Var5.h(fq3.b(kp3Var.b));
                    }
                    if (j22 == i25) {
                        return j22;
                    }
                    throw kr3.f();
                }
                if (i5 == 0) {
                    bs3 bs3Var6 = (bs3) hr3Var2;
                    int m2 = lp3.m(bArr, i, kp3Var);
                    bs3Var6.h(fq3.b(kp3Var.b));
                    while (m2 < i2) {
                        int j23 = lp3.j(bArr, m2, kp3Var);
                        if (i3 != kp3Var.a) {
                            return m2;
                        }
                        m2 = lp3.m(bArr, j23, kp3Var);
                        bs3Var6.h(fq3.b(kp3Var.b));
                    }
                    return m2;
                }
                return i;
            default:
                if (i5 == 3) {
                    xs3 n = n(i6);
                    int i26 = (i3 & (-8)) | 4;
                    int c2 = lp3.c(n, bArr, i, i2, i26, kp3Var);
                    xs3 xs3Var = n;
                    kp3 kp3Var2 = kp3Var;
                    hr3Var2.add(kp3Var2.c);
                    while (c2 < i2) {
                        int j24 = lp3.j(bArr, c2, kp3Var2);
                        if (i3 != kp3Var2.a) {
                            return c2;
                        }
                        xs3 xs3Var2 = xs3Var;
                        kp3 kp3Var3 = kp3Var2;
                        c2 = lp3.c(xs3Var2, bArr, j24, i2, i26, kp3Var3);
                        hr3Var2.add(kp3Var3.c);
                        xs3Var = xs3Var2;
                        kp3Var2 = kp3Var3;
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
        return ((Long) qt3.k(obj, j)).longValue();
    }

    private final er3 m(int i) {
        int i2 = i / 3;
        return (er3) this.b[i2 + i2 + 1];
    }

    private final xs3 n(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        xs3 xs3Var = (xs3) this.b[i3];
        if (xs3Var != null) {
            return xs3Var;
        }
        xs3 b = us3.a().b((Class) this.b[i3 + 1]);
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
            Object k2 = qt3.k(obj, k);
            Object k3 = qt3.k(obj2, k);
            if (k2 != null && k3 != null) {
                qt3.x(obj, k, ir3.g(k2, k3));
                s(obj, i);
            } else if (k3 != null) {
                qt3.x(obj, k, k3);
                s(obj, i);
            }
        }
    }

    private final void r(Object obj, Object obj2, int i) {
        int k = k(i);
        int i2 = this.a[i];
        long j = k & 1048575;
        if (A(obj2, i2, i)) {
            Object k2 = A(obj, i2, i) ? qt3.k(obj, j) : null;
            Object k3 = qt3.k(obj2, j);
            if (k2 != null && k3 != null) {
                qt3.x(obj, j, ir3.g(k2, k3));
                t(obj, i2, i);
            } else if (k3 != null) {
                qt3.x(obj, j, k3);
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
        qt3.v(obj, j, (1 << (S >>> 20)) | qt3.h(obj, j));
    }

    private final void t(Object obj, int i, int i2) {
        qt3.v(obj, S(i2) & 1048575, i);
    }

    private final void u(Object obj, zt3 zt3Var) {
        int i;
        if (this.f) {
            this.m.a(obj);
            throw null;
        }
        int length = this.a.length;
        Unsafe unsafe = q;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < length) {
            int k = k(i3);
            int[] iArr = this.a;
            int i6 = iArr[i3];
            int j = j(k);
            if (j <= 17) {
                int i7 = iArr[i3 + 2];
                int i8 = i7 & i2;
                if (i8 != i5) {
                    i4 = unsafe.getInt(obj, i8);
                    i5 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j2 = k & i2;
            switch (j) {
                case 0:
                    if ((i4 & i) == 0) {
                        break;
                    } else {
                        zt3Var.t(i6, qt3.f(obj, j2));
                        continue;
                    }
                case 1:
                    if ((i4 & i) != 0) {
                        zt3Var.w(i6, qt3.g(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    if ((i4 & i) != 0) {
                        zt3Var.i(i6, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    if ((i4 & i) != 0) {
                        zt3Var.C(i6, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if ((i4 & i) != 0) {
                        zt3Var.r(i6, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    if ((i4 & i) != 0) {
                        zt3Var.G(i6, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    if ((i4 & i) != 0) {
                        zt3Var.e(i6, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    if ((i4 & i) != 0) {
                        zt3Var.f(i6, qt3.B(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    if ((i4 & i) != 0) {
                        C(i6, unsafe.getObject(obj, j2), zt3Var);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    if ((i4 & i) != 0) {
                        zt3Var.q(i6, unsafe.getObject(obj, j2), n(i3));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if ((i4 & i) != 0) {
                        zt3Var.F(i6, (bq3) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    if ((i4 & i) != 0) {
                        zt3Var.b(i6, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    if ((i4 & i) != 0) {
                        zt3Var.o(i6, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    if ((i4 & i) != 0) {
                        zt3Var.v(i6, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    if ((i4 & i) != 0) {
                        zt3Var.k(i6, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    if ((i4 & i) != 0) {
                        zt3Var.g(i6, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if ((i4 & i) != 0) {
                        zt3Var.I(i6, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    if ((i4 & i) != 0) {
                        zt3Var.a(i6, unsafe.getObject(obj, j2), n(i3));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    zs3.j(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    continue;
                case 19:
                    zs3.n(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    continue;
                case 20:
                    zs3.q(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    continue;
                case 21:
                    zs3.y(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    continue;
                case 22:
                    zs3.p(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    continue;
                case 23:
                    zs3.m(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    continue;
                case 24:
                    zs3.l(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    continue;
                case 25:
                    zs3.h(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    continue;
                case 26:
                    zs3.w(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var);
                    break;
                case 27:
                    zs3.r(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, n(i3));
                    break;
                case 28:
                    zs3.i(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var);
                    break;
                case 29:
                    zs3.x(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    break;
                case 30:
                    zs3.k(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    break;
                case 31:
                    zs3.s(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    break;
                case 32:
                    zs3.t(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    break;
                case 33:
                    zs3.u(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    break;
                case 34:
                    zs3.v(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, false);
                    break;
                case 35:
                    zs3.j(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 36:
                    zs3.n(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 37:
                    zs3.q(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 38:
                    zs3.y(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 39:
                    zs3.p(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 40:
                    zs3.m(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 41:
                    zs3.l(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 42:
                    zs3.h(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 43:
                    zs3.x(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 44:
                    zs3.k(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 45:
                    zs3.s(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 46:
                    zs3.t(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 47:
                    zs3.u(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 48:
                    zs3.v(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, true);
                    break;
                case 49:
                    zs3.o(this.a[i3], (List) unsafe.getObject(obj, j2), zt3Var, n(i3));
                    break;
                case 50:
                    v(zt3Var, i6, unsafe.getObject(obj, j2), i3);
                    break;
                case 51:
                    if (A(obj, i6, i3)) {
                        zt3Var.t(i6, H(obj, j2));
                        break;
                    }
                    break;
                case 52:
                    if (A(obj, i6, i3)) {
                        zt3Var.w(i6, I(obj, j2));
                        break;
                    }
                    break;
                case 53:
                    if (A(obj, i6, i3)) {
                        zt3Var.i(i6, l(obj, j2));
                        break;
                    }
                    break;
                case 54:
                    if (A(obj, i6, i3)) {
                        zt3Var.C(i6, l(obj, j2));
                        break;
                    }
                    break;
                case 55:
                    if (A(obj, i6, i3)) {
                        zt3Var.r(i6, L(obj, j2));
                        break;
                    }
                    break;
                case 56:
                    if (A(obj, i6, i3)) {
                        zt3Var.G(i6, l(obj, j2));
                        break;
                    }
                    break;
                case 57:
                    if (A(obj, i6, i3)) {
                        zt3Var.e(i6, L(obj, j2));
                        break;
                    }
                    break;
                case 58:
                    if (A(obj, i6, i3)) {
                        zt3Var.f(i6, B(obj, j2));
                        break;
                    }
                    break;
                case 59:
                    if (A(obj, i6, i3)) {
                        C(i6, unsafe.getObject(obj, j2), zt3Var);
                        break;
                    }
                    break;
                case 60:
                    if (A(obj, i6, i3)) {
                        zt3Var.q(i6, unsafe.getObject(obj, j2), n(i3));
                        break;
                    }
                    break;
                case 61:
                    if (A(obj, i6, i3)) {
                        zt3Var.F(i6, (bq3) unsafe.getObject(obj, j2));
                        break;
                    }
                    break;
                case 62:
                    if (A(obj, i6, i3)) {
                        zt3Var.b(i6, L(obj, j2));
                        break;
                    }
                    break;
                case 63:
                    if (A(obj, i6, i3)) {
                        zt3Var.o(i6, L(obj, j2));
                        break;
                    }
                    break;
                case 64:
                    if (A(obj, i6, i3)) {
                        zt3Var.v(i6, L(obj, j2));
                        break;
                    }
                    break;
                case 65:
                    if (A(obj, i6, i3)) {
                        zt3Var.k(i6, l(obj, j2));
                        break;
                    }
                    break;
                case 66:
                    if (A(obj, i6, i3)) {
                        zt3Var.g(i6, L(obj, j2));
                        break;
                    }
                    break;
                case 67:
                    if (A(obj, i6, i3)) {
                        zt3Var.I(i6, l(obj, j2));
                        break;
                    }
                    break;
                case 68:
                    if (A(obj, i6, i3)) {
                        zt3Var.a(i6, unsafe.getObject(obj, j2), n(i3));
                        break;
                    }
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        gt3 gt3Var = this.l;
        gt3Var.i(gt3Var.c(obj), zt3Var);
    }

    private final void v(zt3 zt3Var, int i, Object obj, int i2) {
        if (obj == null) {
            return;
        }
        g03.a(o(i2));
        throw null;
    }

    private final boolean w(Object obj, Object obj2, int i) {
        return x(obj, i) == x(obj2, i);
    }

    private final boolean x(Object obj, int i) {
        int S = S(i);
        long j = S & 1048575;
        if (j != 1048575) {
            return (qt3.h(obj, j) & (1 << (S >>> 20))) != 0;
        }
        int k = k(i);
        long j2 = k & 1048575;
        switch (j(k)) {
            case 0:
                return Double.doubleToRawLongBits(qt3.f(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(qt3.g(obj, j2)) != 0;
            case 2:
                return qt3.i(obj, j2) != 0;
            case 3:
                return qt3.i(obj, j2) != 0;
            case 4:
                return qt3.h(obj, j2) != 0;
            case 5:
                return qt3.i(obj, j2) != 0;
            case 6:
                return qt3.h(obj, j2) != 0;
            case 7:
                return qt3.B(obj, j2);
            case 8:
                Object k2 = qt3.k(obj, j2);
                if (k2 instanceof String) {
                    return !((String) k2).isEmpty();
                }
                if (k2 instanceof bq3) {
                    return !bq3.n.equals(k2);
                }
                throw new IllegalArgumentException();
            case 9:
                return qt3.k(obj, j2) != null;
            case 10:
                return !bq3.n.equals(qt3.k(obj, j2));
            case 11:
                return qt3.h(obj, j2) != 0;
            case 12:
                return qt3.h(obj, j2) != 0;
            case 13:
                return qt3.h(obj, j2) != 0;
            case 14:
                return qt3.i(obj, j2) != 0;
            case 15:
                return qt3.h(obj, j2) != 0;
            case 16:
                return qt3.i(obj, j2) != 0;
            case 17:
                return qt3.k(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean y(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? x(obj, i) : (i3 & i4) != 0;
    }

    private static boolean z(Object obj, int i, xs3 xs3Var) {
        return xs3Var.c(qt3.k(obj, i & 1048575));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:111:0x0087. Please report as an issue. */
    final int D(Object obj, byte[] bArr, int i, int i2, int i3, kp3 kp3Var) {
        int i4;
        Object obj2;
        Unsafe unsafe;
        int i5;
        ps3 ps3Var;
        int i6;
        int i7;
        int i8;
        nq3 nq3Var;
        int i9;
        int i10;
        kp3 kp3Var2;
        byte[] bArr2;
        Unsafe unsafe2;
        int i11;
        int i12;
        int i13;
        byte[] bArr3;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        ps3 ps3Var2 = this;
        Object obj3 = obj;
        byte[] bArr4 = bArr;
        int i21 = i2;
        kp3 kp3Var3 = kp3Var;
        Unsafe unsafe3 = q;
        int i22 = i;
        int i23 = 0;
        int i24 = -1;
        int i25 = 1048575;
        int i26 = 0;
        int i27 = 0;
        while (true) {
            if (i22 < i21) {
                int i28 = i22 + 1;
                int i29 = bArr4[i22];
                if (i29 < 0) {
                    i28 = lp3.k(i29, bArr4, i28, kp3Var3);
                    i29 = kp3Var3.a;
                }
                int i30 = i29;
                int i31 = i28;
                int i32 = i30 >>> 3;
                int i33 = i30 & 7;
                i27 = i32 > i24 ? ps3Var2.R(i32, i27 / 3) : ps3Var2.Q(i32);
                if (i27 == -1) {
                    i4 = i3;
                    obj2 = obj3;
                    i6 = i31;
                    unsafe = unsafe3;
                    i27 = 0;
                    i5 = 1048575;
                    ps3Var = ps3Var2;
                    i7 = i30;
                } else {
                    int[] iArr = ps3Var2.a;
                    int i34 = iArr[i27 + 1];
                    int j = j(i34);
                    int i35 = i30;
                    long j2 = i34 & 1048575;
                    if (j <= 17) {
                        int i36 = iArr[i27 + 2];
                        int i37 = 1 << (i36 >>> 20);
                        int i38 = i36 & 1048575;
                        if (i38 != i25) {
                            if (i25 != 1048575) {
                                unsafe3.putInt(obj3, i25, i26);
                            }
                            i25 = i38;
                            i26 = unsafe3.getInt(obj3, i38);
                        }
                        switch (j) {
                            case 0:
                                bArr2 = bArr;
                                i9 = i32;
                                unsafe2 = unsafe3;
                                i11 = i31;
                                i12 = i35;
                                kp3Var2 = kp3Var;
                                if (i33 == 1) {
                                    qt3.t(obj3, j2, Double.longBitsToDouble(lp3.n(bArr2, i11)));
                                    i22 = i11 + 8;
                                    i26 |= i37;
                                    bArr4 = bArr2;
                                    i23 = i12;
                                    kp3Var3 = kp3Var2;
                                    i24 = i9;
                                    unsafe3 = unsafe2;
                                    i21 = i2;
                                    break;
                                } else {
                                    int i39 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i39;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                            case 1:
                                bArr2 = bArr;
                                i9 = i32;
                                unsafe2 = unsafe3;
                                i11 = i31;
                                i12 = i35;
                                kp3Var2 = kp3Var;
                                if (i33 == 5) {
                                    qt3.u(obj3, j2, Float.intBitsToFloat(lp3.b(bArr2, i11)));
                                    i22 = i11 + 4;
                                    i26 |= i37;
                                    bArr4 = bArr2;
                                    i23 = i12;
                                    kp3Var3 = kp3Var2;
                                    i24 = i9;
                                    unsafe3 = unsafe2;
                                    i21 = i2;
                                    break;
                                } else {
                                    int i392 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i392;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                            case 2:
                            case 3:
                                i9 = i32;
                                unsafe2 = unsafe3;
                                i11 = i31;
                                i12 = i35;
                                kp3Var2 = kp3Var;
                                if (i33 == 0) {
                                    int m = lp3.m(bArr, i11, kp3Var2);
                                    unsafe2.putLong(obj, j2, kp3Var2.b);
                                    unsafe2 = unsafe2;
                                    obj3 = obj;
                                    i26 |= i37;
                                    bArr4 = bArr;
                                    i23 = i12;
                                    i22 = m;
                                    kp3Var3 = kp3Var2;
                                    i24 = i9;
                                    unsafe3 = unsafe2;
                                    i21 = i2;
                                    break;
                                } else {
                                    int i3922 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i3922;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i9 = i32;
                                unsafe2 = unsafe3;
                                i11 = i31;
                                i12 = i35;
                                kp3Var2 = kp3Var;
                                if (i33 == 0) {
                                    i22 = lp3.j(bArr2, i11, kp3Var2);
                                    unsafe2.putInt(obj3, j2, kp3Var2.a);
                                    i26 |= i37;
                                    bArr4 = bArr2;
                                    i23 = i12;
                                    kp3Var3 = kp3Var2;
                                    i24 = i9;
                                    unsafe3 = unsafe2;
                                    i21 = i2;
                                    break;
                                } else {
                                    int i39222 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i39222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i9 = i32;
                                unsafe2 = unsafe3;
                                i13 = i31;
                                i12 = i35;
                                kp3Var2 = kp3Var;
                                if (i33 == 1) {
                                    i11 = i13;
                                    unsafe2.putLong(obj, j2, lp3.n(bArr2, i13));
                                    unsafe2 = unsafe2;
                                    obj3 = obj;
                                    i22 = i11 + 8;
                                    i26 |= i37;
                                    bArr4 = bArr2;
                                    i23 = i12;
                                    kp3Var3 = kp3Var2;
                                    i24 = i9;
                                    unsafe3 = unsafe2;
                                    i21 = i2;
                                    break;
                                } else {
                                    i11 = i13;
                                    int i392222 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i392222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i9 = i32;
                                unsafe2 = unsafe3;
                                i13 = i31;
                                i12 = i35;
                                kp3Var2 = kp3Var;
                                if (i33 == 5) {
                                    unsafe2.putInt(obj3, j2, lp3.b(bArr2, i13));
                                    i22 = i13 + 4;
                                    i26 |= i37;
                                    bArr4 = bArr2;
                                    i23 = i12;
                                    kp3Var3 = kp3Var2;
                                    i24 = i9;
                                    unsafe3 = unsafe2;
                                    i21 = i2;
                                    break;
                                } else {
                                    i11 = i13;
                                    int i3922222 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i3922222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                            case 7:
                                bArr2 = bArr;
                                i9 = i32;
                                unsafe2 = unsafe3;
                                i13 = i31;
                                i12 = i35;
                                kp3Var2 = kp3Var;
                                if (i33 == 0) {
                                    i22 = lp3.m(bArr2, i13, kp3Var2);
                                    qt3.r(obj3, j2, kp3Var2.b != 0);
                                    i26 |= i37;
                                    bArr4 = bArr2;
                                    i23 = i12;
                                    kp3Var3 = kp3Var2;
                                    i24 = i9;
                                    unsafe3 = unsafe2;
                                    i21 = i2;
                                    break;
                                } else {
                                    i11 = i13;
                                    int i39222222 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i39222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                            case 8:
                                bArr2 = bArr;
                                i9 = i32;
                                unsafe2 = unsafe3;
                                i13 = i31;
                                i12 = i35;
                                kp3Var2 = kp3Var;
                                if (i33 == 2) {
                                    i22 = (536870912 & i34) == 0 ? lp3.g(bArr2, i13, kp3Var2) : lp3.h(bArr2, i13, kp3Var2);
                                    unsafe2.putObject(obj3, j2, kp3Var2.c);
                                    i26 |= i37;
                                    bArr4 = bArr2;
                                    i23 = i12;
                                    kp3Var3 = kp3Var2;
                                    i24 = i9;
                                    unsafe3 = unsafe2;
                                    i21 = i2;
                                    break;
                                } else {
                                    i11 = i13;
                                    int i392222222 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i392222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i14 = i2;
                                i9 = i32;
                                unsafe2 = unsafe3;
                                i13 = i31;
                                i12 = i35;
                                kp3Var2 = kp3Var;
                                if (i33 == 2) {
                                    i22 = lp3.d(ps3Var2.n(i27), bArr3, i13, i14, kp3Var2);
                                    if ((i26 & i37) == 0) {
                                        unsafe2.putObject(obj3, j2, kp3Var2.c);
                                    } else {
                                        unsafe2.putObject(obj3, j2, ir3.g(unsafe2.getObject(obj3, j2), kp3Var2.c));
                                    }
                                    i26 |= i37;
                                    bArr4 = bArr3;
                                    i23 = i12;
                                    kp3Var3 = kp3Var2;
                                    i24 = i9;
                                    unsafe3 = unsafe2;
                                    i21 = i14;
                                    break;
                                } else {
                                    i11 = i13;
                                    int i3922222222 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i3922222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                            case 10:
                                bArr3 = bArr;
                                i14 = i2;
                                i9 = i32;
                                unsafe2 = unsafe3;
                                i13 = i31;
                                i12 = i35;
                                kp3Var2 = kp3Var;
                                if (i33 == 2) {
                                    i22 = lp3.a(bArr3, i13, kp3Var2);
                                    unsafe2.putObject(obj3, j2, kp3Var2.c);
                                    i26 |= i37;
                                    bArr4 = bArr3;
                                    i23 = i12;
                                    kp3Var3 = kp3Var2;
                                    i24 = i9;
                                    unsafe3 = unsafe2;
                                    i21 = i14;
                                    break;
                                } else {
                                    i11 = i13;
                                    int i39222222222 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i39222222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                            case 12:
                                bArr3 = bArr;
                                i14 = i2;
                                i9 = i32;
                                unsafe2 = unsafe3;
                                i13 = i31;
                                kp3Var2 = kp3Var;
                                if (i33 != 0) {
                                    i12 = i35;
                                    i11 = i13;
                                    int i392222222222 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i392222222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                } else {
                                    i22 = lp3.j(bArr3, i13, kp3Var2);
                                    int i40 = kp3Var2.a;
                                    er3 m2 = ps3Var2.m(i27);
                                    if (m2 == null || m2.a(i40)) {
                                        i12 = i35;
                                        unsafe2.putInt(obj3, j2, i40);
                                        i26 |= i37;
                                        bArr4 = bArr3;
                                        i23 = i12;
                                        kp3Var3 = kp3Var2;
                                        i24 = i9;
                                        unsafe3 = unsafe2;
                                        i21 = i14;
                                        break;
                                    } else {
                                        i12 = i35;
                                        E(obj3).h(i12, Long.valueOf(i40));
                                        bArr4 = bArr3;
                                        i23 = i12;
                                        kp3Var3 = kp3Var2;
                                        i24 = i9;
                                        unsafe3 = unsafe2;
                                        i21 = i14;
                                    }
                                }
                                break;
                            case 15:
                                i15 = i2;
                                i9 = i32;
                                unsafe2 = unsafe3;
                                kp3Var2 = kp3Var;
                                if (i33 == 0) {
                                    i22 = lp3.j(bArr, i31, kp3Var2);
                                    unsafe2.putInt(obj3, j2, fq3.a(kp3Var2.a));
                                    i26 |= i37;
                                    unsafe3 = unsafe2;
                                    bArr4 = bArr;
                                    i21 = i15;
                                    kp3Var3 = kp3Var2;
                                    i24 = i9;
                                    i23 = i35;
                                    break;
                                } else {
                                    i11 = i31;
                                    i12 = i35;
                                    int i3922222222222 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i3922222222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                            case 16:
                                i15 = i2;
                                i9 = i32;
                                i10 = i31;
                                if (i33 == 0) {
                                    int m3 = lp3.m(bArr, i10, kp3Var);
                                    kp3Var2 = kp3Var;
                                    Object obj4 = obj3;
                                    Unsafe unsafe4 = unsafe3;
                                    unsafe4.putLong(obj4, j2, fq3.b(kp3Var.b));
                                    obj3 = obj4;
                                    i26 |= i37;
                                    unsafe3 = unsafe4;
                                    bArr4 = bArr;
                                    i22 = m3;
                                    i21 = i15;
                                    kp3Var3 = kp3Var2;
                                    i24 = i9;
                                    i23 = i35;
                                    break;
                                } else {
                                    kp3Var2 = kp3Var;
                                    i11 = i10;
                                    unsafe2 = unsafe3;
                                    i12 = i35;
                                    int i39222222222222 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i39222222222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                            default:
                                if (i33 == 3) {
                                    int c = lp3.c(ps3Var2.n(i27), bArr, i31, i2, (i32 << 3) | 4, kp3Var);
                                    if ((i26 & i37) == 0) {
                                        unsafe3.putObject(obj3, j2, kp3Var.c);
                                    } else {
                                        unsafe3.putObject(obj3, j2, ir3.g(unsafe3.getObject(obj3, j2), kp3Var.c));
                                    }
                                    i26 |= i37;
                                    kp3Var3 = kp3Var;
                                    i21 = i2;
                                    i23 = i35;
                                    i22 = c;
                                    bArr4 = bArr;
                                    i24 = i32;
                                    break;
                                } else {
                                    i9 = i32;
                                    i10 = i31;
                                    kp3Var2 = kp3Var;
                                    i11 = i10;
                                    unsafe2 = unsafe3;
                                    i12 = i35;
                                    int i392222222222222 = i12;
                                    ps3Var = ps3Var2;
                                    i7 = i392222222222222;
                                    i4 = i3;
                                    obj2 = obj3;
                                    unsafe = unsafe2;
                                    kp3Var3 = kp3Var2;
                                    i6 = i11;
                                    i32 = i9;
                                    i5 = 1048575;
                                    break;
                                }
                        }
                    } else {
                        Unsafe unsafe5 = unsafe3;
                        kp3 kp3Var4 = kp3Var3;
                        if (j != 27) {
                            i35 = i35;
                            i16 = i31;
                            if (j <= 49) {
                                i17 = i25;
                                unsafe = unsafe5;
                                i5 = 1048575;
                                i19 = i26;
                                int P = ps3Var2.P(obj, bArr, i16, i2, i35, i32, i33, i27, i34, j, j2, kp3Var);
                                i18 = i32;
                                i20 = i27;
                                if (P != i16) {
                                    ps3Var2 = this;
                                    obj3 = obj;
                                    bArr4 = bArr;
                                    i21 = i2;
                                    kp3Var3 = kp3Var;
                                    i22 = P;
                                    i24 = i18;
                                    i27 = i20;
                                    i25 = i17;
                                    i26 = i19;
                                    unsafe3 = unsafe;
                                    i23 = i35;
                                } else {
                                    ps3Var = this;
                                    kp3Var3 = kp3Var;
                                    i6 = P;
                                    i32 = i18;
                                    i27 = i20;
                                    i25 = i17;
                                    i26 = i19;
                                    i7 = i35;
                                    obj2 = obj;
                                    i4 = i3;
                                }
                            } else {
                                i17 = i25;
                                unsafe = unsafe5;
                                i18 = i32;
                                i5 = 1048575;
                                i19 = i26;
                                i20 = i27;
                                if (j != 50) {
                                    i32 = i18;
                                    int N = N(obj, bArr, i16, i2, i35, i32, i33, i34, j, j2, i20, kp3Var);
                                    ps3Var = this;
                                    obj2 = obj;
                                    i7 = i35;
                                    kp3Var3 = kp3Var;
                                    if (N != i16) {
                                        bArr4 = bArr;
                                        i21 = i2;
                                        i22 = N;
                                        obj3 = obj2;
                                        i27 = i20;
                                        i25 = i17;
                                        i26 = i19;
                                        i24 = i32;
                                        i23 = i7;
                                        ps3Var2 = ps3Var;
                                        unsafe3 = unsafe;
                                    } else {
                                        i6 = N;
                                        i27 = i20;
                                        i25 = i17;
                                        i26 = i19;
                                        i4 = i3;
                                    }
                                } else if (i33 == 2) {
                                    int M = M(obj, bArr, i16, i2, i20, j2, kp3Var);
                                    if (M != i16) {
                                        ps3Var2 = this;
                                        obj3 = obj;
                                        bArr4 = bArr;
                                        i21 = i2;
                                        kp3Var3 = kp3Var;
                                        i22 = M;
                                        i24 = i18;
                                        i27 = i20;
                                        i25 = i17;
                                        i26 = i19;
                                        unsafe3 = unsafe;
                                        i23 = i35;
                                    } else {
                                        ps3Var = this;
                                        i4 = i3;
                                        kp3Var3 = kp3Var;
                                        i6 = M;
                                        i32 = i18;
                                        i27 = i20;
                                        i25 = i17;
                                        i26 = i19;
                                        i7 = i35;
                                        obj2 = obj;
                                    }
                                }
                            }
                        } else if (i33 == 2) {
                            hr3 hr3Var = (hr3) unsafe5.getObject(obj3, j2);
                            if (!hr3Var.c()) {
                                int size = hr3Var.size();
                                hr3Var = hr3Var.j(size == 0 ? 10 : size + size);
                                unsafe5.putObject(obj3, j2, hr3Var);
                            }
                            int e = lp3.e(ps3Var2.n(i27), i35, bArr, i31, i2, hr3Var, kp3Var4);
                            bArr4 = bArr;
                            i21 = i2;
                            kp3Var3 = kp3Var;
                            i22 = e;
                            unsafe3 = unsafe5;
                            i24 = i32;
                            i23 = i35;
                            obj3 = obj;
                        } else {
                            unsafe = unsafe5;
                            i35 = i35;
                            i17 = i25;
                            i16 = i31;
                            i18 = i32;
                            i5 = 1048575;
                            i19 = i26;
                            i20 = i27;
                        }
                        ps3Var = this;
                        i4 = i3;
                        kp3Var3 = kp3Var;
                        i6 = i16;
                        i32 = i18;
                        i27 = i20;
                        i25 = i17;
                        i26 = i19;
                        i7 = i35;
                        obj2 = obj;
                    }
                }
                if (i7 != i4 || i4 == 0) {
                    if (!ps3Var.f || (nq3Var = kp3Var3.d) == nq3.c) {
                        i8 = lp3.i(i7, bArr, i6, i2, E(obj2), kp3Var);
                        i21 = i2;
                    } else {
                        nq3Var.b(ps3Var.e, i32);
                        i8 = lp3.i(i7, bArr, i6, i2, E(obj2), kp3Var3);
                        i21 = i2;
                    }
                    i22 = i8;
                    bArr4 = bArr;
                    kp3Var3 = kp3Var;
                    i24 = i32;
                    obj3 = obj2;
                    i23 = i7;
                    ps3Var2 = ps3Var;
                    unsafe3 = unsafe;
                } else {
                    i21 = i2;
                    i23 = i7;
                    i22 = i6;
                }
            } else {
                i4 = i3;
                obj2 = obj3;
                unsafe = unsafe3;
                i5 = 1048575;
                ps3Var = ps3Var2;
            }
        }
        if (i25 != i5) {
            unsafe.putInt(obj2, i25, i26);
        }
        for (int i41 = ps3Var.i; i41 < ps3Var.j; i41++) {
            int i42 = ps3Var.h[i41];
            int i43 = ps3Var.a[i42];
            Object k = qt3.k(obj2, ps3Var.k(i42) & i5);
            if (k != null && ps3Var.m(i42) != null) {
                g03.a(ps3Var.o(i42));
                throw null;
            }
        }
        if (i4 == 0) {
            if (i22 != i21) {
                throw kr3.e();
            }
        } else if (i22 > i21 || i23 != i4) {
            throw kr3.e();
        }
        return i22;
    }

    @Override // defpackage.xs3
    public final void a(Object obj) {
        int i;
        int i2 = this.i;
        while (true) {
            i = this.j;
            if (i2 >= i) {
                break;
            }
            long k = k(this.h[i2]) & 1048575;
            Object k2 = qt3.k(obj, k);
            if (k2 != null) {
                ((gs3) k2).j();
                qt3.x(obj, k, k2);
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

    @Override // defpackage.xs3
    public final void b(Object obj, zt3 zt3Var) {
        if (!this.g) {
            u(obj, zt3Var);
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
                        zt3Var.t(i2, qt3.f(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (x(obj, i)) {
                        zt3Var.w(i2, qt3.g(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (x(obj, i)) {
                        zt3Var.i(i2, qt3.i(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (x(obj, i)) {
                        zt3Var.C(i2, qt3.i(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (x(obj, i)) {
                        zt3Var.r(i2, qt3.h(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (x(obj, i)) {
                        zt3Var.G(i2, qt3.i(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (x(obj, i)) {
                        zt3Var.e(i2, qt3.h(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (x(obj, i)) {
                        zt3Var.f(i2, qt3.B(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (x(obj, i)) {
                        C(i2, qt3.k(obj, k & 1048575), zt3Var);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (x(obj, i)) {
                        zt3Var.q(i2, qt3.k(obj, k & 1048575), n(i));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (x(obj, i)) {
                        zt3Var.F(i2, (bq3) qt3.k(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (x(obj, i)) {
                        zt3Var.b(i2, qt3.h(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (x(obj, i)) {
                        zt3Var.o(i2, qt3.h(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (x(obj, i)) {
                        zt3Var.v(i2, qt3.h(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (x(obj, i)) {
                        zt3Var.k(i2, qt3.i(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (x(obj, i)) {
                        zt3Var.g(i2, qt3.h(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (x(obj, i)) {
                        zt3Var.I(i2, qt3.i(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (x(obj, i)) {
                        zt3Var.a(i2, qt3.k(obj, k & 1048575), n(i));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zs3.j(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 19:
                    zs3.n(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 20:
                    zs3.q(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 21:
                    zs3.y(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 22:
                    zs3.p(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 23:
                    zs3.m(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 24:
                    zs3.l(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 25:
                    zs3.h(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 26:
                    zs3.w(i2, (List) qt3.k(obj, k & 1048575), zt3Var);
                    break;
                case 27:
                    zs3.r(i2, (List) qt3.k(obj, k & 1048575), zt3Var, n(i));
                    break;
                case 28:
                    zs3.i(i2, (List) qt3.k(obj, k & 1048575), zt3Var);
                    break;
                case 29:
                    zs3.x(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 30:
                    zs3.k(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 31:
                    zs3.s(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 32:
                    zs3.t(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 33:
                    zs3.u(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 34:
                    zs3.v(i2, (List) qt3.k(obj, k & 1048575), zt3Var, false);
                    break;
                case 35:
                    zs3.j(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 36:
                    zs3.n(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 37:
                    zs3.q(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 38:
                    zs3.y(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 39:
                    zs3.p(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 40:
                    zs3.m(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 41:
                    zs3.l(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 42:
                    zs3.h(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 43:
                    zs3.x(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 44:
                    zs3.k(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 45:
                    zs3.s(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 46:
                    zs3.t(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 47:
                    zs3.u(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 48:
                    zs3.v(i2, (List) qt3.k(obj, k & 1048575), zt3Var, true);
                    break;
                case 49:
                    zs3.o(i2, (List) qt3.k(obj, k & 1048575), zt3Var, n(i));
                    break;
                case 50:
                    v(zt3Var, i2, qt3.k(obj, k & 1048575), i);
                    break;
                case 51:
                    if (A(obj, i2, i)) {
                        zt3Var.t(i2, H(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (A(obj, i2, i)) {
                        zt3Var.w(i2, I(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (A(obj, i2, i)) {
                        zt3Var.i(i2, l(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (A(obj, i2, i)) {
                        zt3Var.C(i2, l(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (A(obj, i2, i)) {
                        zt3Var.r(i2, L(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (A(obj, i2, i)) {
                        zt3Var.G(i2, l(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (A(obj, i2, i)) {
                        zt3Var.e(i2, L(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (A(obj, i2, i)) {
                        zt3Var.f(i2, B(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (A(obj, i2, i)) {
                        C(i2, qt3.k(obj, k & 1048575), zt3Var);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (A(obj, i2, i)) {
                        zt3Var.q(i2, qt3.k(obj, k & 1048575), n(i));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (A(obj, i2, i)) {
                        zt3Var.F(i2, (bq3) qt3.k(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (A(obj, i2, i)) {
                        zt3Var.b(i2, L(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (A(obj, i2, i)) {
                        zt3Var.o(i2, L(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (A(obj, i2, i)) {
                        zt3Var.v(i2, L(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (A(obj, i2, i)) {
                        zt3Var.k(i2, l(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (A(obj, i2, i)) {
                        zt3Var.g(i2, L(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (A(obj, i2, i)) {
                        zt3Var.I(i2, l(obj, k & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (A(obj, i2, i)) {
                        zt3Var.a(i2, qt3.k(obj, k & 1048575), n(i));
                        break;
                    } else {
                        break;
                    }
            }
        }
        gt3 gt3Var = this.l;
        gt3Var.i(gt3Var.c(obj), zt3Var);
    }

    @Override // defpackage.xs3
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
                        if (j == 50 && !((gs3) qt3.k(obj, k & 1048575)).isEmpty()) {
                            g03.a(o(i2));
                            throw null;
                        }
                    }
                }
                List list = (List) qt3.k(obj, k & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    xs3 n = n(i2);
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

    @Override // defpackage.xs3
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
                    c = ir3.c(Double.doubleToLongBits(qt3.f(obj, j)));
                    i2 = i + c;
                    break;
                case 1:
                    i = i2 * 53;
                    c = Float.floatToIntBits(qt3.g(obj, j));
                    i2 = i + c;
                    break;
                case 2:
                    i = i2 * 53;
                    c = ir3.c(qt3.i(obj, j));
                    i2 = i + c;
                    break;
                case 3:
                    i = i2 * 53;
                    c = ir3.c(qt3.i(obj, j));
                    i2 = i + c;
                    break;
                case 4:
                    i = i2 * 53;
                    c = qt3.h(obj, j);
                    i2 = i + c;
                    break;
                case 5:
                    i = i2 * 53;
                    c = ir3.c(qt3.i(obj, j));
                    i2 = i + c;
                    break;
                case 6:
                    i = i2 * 53;
                    c = qt3.h(obj, j);
                    i2 = i + c;
                    break;
                case 7:
                    i = i2 * 53;
                    c = ir3.a(qt3.B(obj, j));
                    i2 = i + c;
                    break;
                case 8:
                    i = i2 * 53;
                    c = ((String) qt3.k(obj, j)).hashCode();
                    i2 = i + c;
                    break;
                case 9:
                    Object k2 = qt3.k(obj, j);
                    if (k2 != null) {
                        i5 = k2.hashCode();
                    }
                    i2 = (i2 * 53) + i5;
                    break;
                case 10:
                    i = i2 * 53;
                    c = qt3.k(obj, j).hashCode();
                    i2 = i + c;
                    break;
                case 11:
                    i = i2 * 53;
                    c = qt3.h(obj, j);
                    i2 = i + c;
                    break;
                case 12:
                    i = i2 * 53;
                    c = qt3.h(obj, j);
                    i2 = i + c;
                    break;
                case 13:
                    i = i2 * 53;
                    c = qt3.h(obj, j);
                    i2 = i + c;
                    break;
                case 14:
                    i = i2 * 53;
                    c = ir3.c(qt3.i(obj, j));
                    i2 = i + c;
                    break;
                case 15:
                    i = i2 * 53;
                    c = qt3.h(obj, j);
                    i2 = i + c;
                    break;
                case 16:
                    i = i2 * 53;
                    c = ir3.c(qt3.i(obj, j));
                    i2 = i + c;
                    break;
                case 17:
                    Object k3 = qt3.k(obj, j);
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
                    c = qt3.k(obj, j).hashCode();
                    i2 = i + c;
                    break;
                case 50:
                    i = i2 * 53;
                    c = qt3.k(obj, j).hashCode();
                    i2 = i + c;
                    break;
                case 51:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = ir3.c(Double.doubleToLongBits(H(obj, j)));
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
                        c = ir3.c(l(obj, j));
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = ir3.c(l(obj, j));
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
                        c = ir3.c(l(obj, j));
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
                        c = ir3.a(B(obj, j));
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = ((String) qt3.k(obj, j)).hashCode();
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = qt3.k(obj, j).hashCode();
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = qt3.k(obj, j).hashCode();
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
                        c = ir3.c(l(obj, j));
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
                        c = ir3.c(l(obj, j));
                        i2 = i + c;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        c = qt3.k(obj, j).hashCode();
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

    @Override // defpackage.xs3
    public final int e(Object obj) {
        return this.g ? K(obj) : J(obj);
    }

    @Override // defpackage.xs3
    public final void f(Object obj, Object obj2) {
        obj2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            int k = k(i);
            long j = 1048575 & k;
            int i2 = this.a[i];
            switch (j(k)) {
                case 0:
                    if (x(obj2, i)) {
                        qt3.t(obj, j, qt3.f(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (x(obj2, i)) {
                        qt3.u(obj, j, qt3.g(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (x(obj2, i)) {
                        qt3.w(obj, j, qt3.i(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (x(obj2, i)) {
                        qt3.w(obj, j, qt3.i(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (x(obj2, i)) {
                        qt3.v(obj, j, qt3.h(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (x(obj2, i)) {
                        qt3.w(obj, j, qt3.i(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (x(obj2, i)) {
                        qt3.v(obj, j, qt3.h(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (x(obj2, i)) {
                        qt3.r(obj, j, qt3.B(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (x(obj2, i)) {
                        qt3.x(obj, j, qt3.k(obj2, j));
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
                        qt3.x(obj, j, qt3.k(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (x(obj2, i)) {
                        qt3.v(obj, j, qt3.h(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (x(obj2, i)) {
                        qt3.v(obj, j, qt3.h(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (x(obj2, i)) {
                        qt3.v(obj, j, qt3.h(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (x(obj2, i)) {
                        qt3.w(obj, j, qt3.i(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (x(obj2, i)) {
                        qt3.v(obj, j, qt3.h(obj2, j));
                        s(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (x(obj2, i)) {
                        qt3.w(obj, j, qt3.i(obj2, j));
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
                    zs3.B(this.o, obj, obj2, j);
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
                        qt3.x(obj, j, qt3.k(obj2, j));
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
                        qt3.x(obj, j, qt3.k(obj2, j));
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
        zs3.f(this.l, obj, obj2);
        if (this.f) {
            zs3.e(this.m, obj, obj2);
        }
    }

    @Override // defpackage.xs3
    public final Object g() {
        return ((br3) this.e).y(4, null, null);
    }

    @Override // defpackage.xs3
    public final void h(Object obj, byte[] bArr, int i, int i2, kp3 kp3Var) {
        if (this.g) {
            O(obj, bArr, i, i2, kp3Var);
        } else {
            D(obj, bArr, i, i2, 0, kp3Var);
        }
    }

    @Override // defpackage.xs3
    public final boolean i(Object obj, Object obj2) {
        boolean z;
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int k = k(i);
            long j = k & 1048575;
            switch (j(k)) {
                case 0:
                    if (w(obj, obj2, i) && Double.doubleToLongBits(qt3.f(obj, j)) == Double.doubleToLongBits(qt3.f(obj2, j))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (w(obj, obj2, i) && Float.floatToIntBits(qt3.g(obj, j)) == Float.floatToIntBits(qt3.g(obj2, j))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (w(obj, obj2, i) && qt3.i(obj, j) == qt3.i(obj2, j)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (w(obj, obj2, i) && qt3.i(obj, j) == qt3.i(obj2, j)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (w(obj, obj2, i) && qt3.h(obj, j) == qt3.h(obj2, j)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (w(obj, obj2, i) && qt3.i(obj, j) == qt3.i(obj2, j)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (w(obj, obj2, i) && qt3.h(obj, j) == qt3.h(obj2, j)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (w(obj, obj2, i) && qt3.B(obj, j) == qt3.B(obj2, j)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (w(obj, obj2, i) && zs3.z(qt3.k(obj, j), qt3.k(obj2, j))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (w(obj, obj2, i) && zs3.z(qt3.k(obj, j), qt3.k(obj2, j))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (w(obj, obj2, i) && zs3.z(qt3.k(obj, j), qt3.k(obj2, j))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (w(obj, obj2, i) && qt3.h(obj, j) == qt3.h(obj2, j)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (w(obj, obj2, i) && qt3.h(obj, j) == qt3.h(obj2, j)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (w(obj, obj2, i) && qt3.h(obj, j) == qt3.h(obj2, j)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (w(obj, obj2, i) && qt3.i(obj, j) == qt3.i(obj2, j)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (w(obj, obj2, i) && qt3.h(obj, j) == qt3.h(obj2, j)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (w(obj, obj2, i) && qt3.i(obj, j) == qt3.i(obj2, j)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (w(obj, obj2, i) && zs3.z(qt3.k(obj, j), qt3.k(obj2, j))) {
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
                    z = zs3.z(qt3.k(obj, j), qt3.k(obj2, j));
                    break;
                case 50:
                    z = zs3.z(qt3.k(obj, j), qt3.k(obj2, j));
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
                    if (qt3.h(obj, S) == qt3.h(obj2, S) && zs3.z(qt3.k(obj, j), qt3.k(obj2, j))) {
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
