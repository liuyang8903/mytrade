package defpackage;

import defpackage.o60;
import defpackage.v60;
import defpackage.zc;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class sf0 {
    private static zc.a a = new zc.a();
    private static int b = 0;
    private static int c = 0;

    private static boolean a(int i, v60 v60Var) {
        v60.b bVar;
        v60.b bVar2;
        v60.b B = v60Var.B();
        v60.b R = v60Var.R();
        w60 w60Var = v60Var.L() != null ? (w60) v60Var.L() : null;
        if (w60Var != null) {
            w60Var.B();
            v60.b bVar3 = v60.b.FIXED;
        }
        if (w60Var != null) {
            w60Var.R();
            v60.b bVar4 = v60.b.FIXED;
        }
        v60.b bVar5 = v60.b.FIXED;
        boolean z = B == bVar5 || v60Var.l0() || B == v60.b.WRAP_CONTENT || (B == (bVar2 = v60.b.MATCH_CONSTRAINT) && v60Var.v == 0 && v60Var.e0 == 0.0f && v60Var.Y(0)) || (B == bVar2 && v60Var.v == 1 && v60Var.b0(0, v60Var.U()));
        boolean z2 = R == bVar5 || v60Var.m0() || R == v60.b.WRAP_CONTENT || (R == (bVar = v60.b.MATCH_CONSTRAINT) && v60Var.w == 0 && v60Var.e0 == 0.0f && v60Var.Y(1)) || (B == bVar && v60Var.w == 1 && v60Var.b0(1, v60Var.y()));
        if (v60Var.e0 <= 0.0f || !(z || z2)) {
            return z && z2;
        }
        return true;
    }

    private static void b(int i, v60 v60Var, zc.b bVar, boolean z) {
        o60 o60Var;
        o60 o60Var2;
        o60 o60Var3;
        o60 o60Var4;
        o60 o60Var5;
        if (v60Var.e0()) {
            return;
        }
        b++;
        if (!(v60Var instanceof w60) && v60Var.k0()) {
            int i2 = i + 1;
            if (a(i2, v60Var)) {
                w60.N1(i2, v60Var, bVar, new zc.a(), zc.a.k);
            }
        }
        o60 p = v60Var.p(o60.b.LEFT);
        o60 p2 = v60Var.p(o60.b.RIGHT);
        int e = p.e();
        int e2 = p2.e();
        if (p.d() != null && p.n()) {
            Iterator it = p.d().iterator();
            while (it.hasNext()) {
                o60 o60Var6 = (o60) it.next();
                v60 v60Var2 = o60Var6.d;
                int i3 = i + 1;
                boolean a2 = a(i3, v60Var2);
                if (v60Var2.k0() && a2) {
                    w60.N1(i3, v60Var2, bVar, new zc.a(), zc.a.k);
                }
                v60.b B = v60Var2.B();
                v60.b bVar2 = v60.b.MATCH_CONSTRAINT;
                if (B != bVar2 || a2) {
                    if (!v60Var2.k0()) {
                        o60 o60Var7 = v60Var2.P;
                        if (o60Var6 == o60Var7 && v60Var2.R.f == null) {
                            int f = o60Var7.f() + e;
                            v60Var2.A0(f, v60Var2.U() + f);
                            b(i3, v60Var2, bVar, z);
                        } else {
                            o60 o60Var8 = v60Var2.R;
                            if (o60Var6 == o60Var8 && o60Var7.f == null) {
                                int f2 = e - o60Var8.f();
                                v60Var2.A0(f2 - v60Var2.U(), f2);
                                b(i3, v60Var2, bVar, z);
                            } else if (o60Var6 == o60Var7 && (o60Var3 = o60Var8.f) != null && o60Var3.n() && !v60Var2.g0()) {
                                d(i3, bVar, v60Var2, z);
                            }
                        }
                    }
                } else if (v60Var2.B() == bVar2 && v60Var2.z >= 0 && v60Var2.y >= 0 && (v60Var2.T() == 8 || (v60Var2.v == 0 && v60Var2.w() == 0.0f))) {
                    if (!v60Var2.g0() && !v60Var2.j0() && ((o60Var6 == v60Var2.P && (o60Var5 = v60Var2.R.f) != null && o60Var5.n()) || (o60Var6 == v60Var2.R && (o60Var4 = v60Var2.P.f) != null && o60Var4.n()))) {
                        if (!v60Var2.g0()) {
                            e(i3, v60Var, bVar, v60Var2, z);
                        }
                    }
                }
            }
        }
        if (v60Var instanceof ry0) {
            return;
        }
        if (p2.d() != null && p2.n()) {
            Iterator it2 = p2.d().iterator();
            while (it2.hasNext()) {
                o60 o60Var9 = (o60) it2.next();
                v60 v60Var3 = o60Var9.d;
                int i4 = i + 1;
                boolean a3 = a(i4, v60Var3);
                if (v60Var3.k0() && a3) {
                    w60.N1(i4, v60Var3, bVar, new zc.a(), zc.a.k);
                }
                boolean z2 = (o60Var9 == v60Var3.P && (o60Var2 = v60Var3.R.f) != null && o60Var2.n()) || (o60Var9 == v60Var3.R && (o60Var = v60Var3.P.f) != null && o60Var.n());
                v60.b B2 = v60Var3.B();
                v60.b bVar3 = v60.b.MATCH_CONSTRAINT;
                if (B2 != bVar3 || a3) {
                    if (!v60Var3.k0()) {
                        o60 o60Var10 = v60Var3.P;
                        if (o60Var9 == o60Var10 && v60Var3.R.f == null) {
                            int f3 = o60Var10.f() + e2;
                            v60Var3.A0(f3, v60Var3.U() + f3);
                            b(i4, v60Var3, bVar, z);
                        } else {
                            o60 o60Var11 = v60Var3.R;
                            if (o60Var9 == o60Var11 && o60Var10.f == null) {
                                int f4 = e2 - o60Var11.f();
                                v60Var3.A0(f4 - v60Var3.U(), f4);
                                b(i4, v60Var3, bVar, z);
                            } else if (z2 && !v60Var3.g0()) {
                                d(i4, bVar, v60Var3, z);
                            }
                        }
                    }
                } else if (v60Var3.B() == bVar3 && v60Var3.z >= 0 && v60Var3.y >= 0 && (v60Var3.T() == 8 || (v60Var3.v == 0 && v60Var3.w() == 0.0f))) {
                    if (!v60Var3.g0() && !v60Var3.j0() && z2 && !v60Var3.g0()) {
                        e(i4, v60Var, bVar, v60Var3, z);
                    }
                }
            }
        }
        v60Var.o0();
    }

    private static void c(int i, xb xbVar, zc.b bVar, int i2, boolean z) {
        if (xbVar.o1()) {
            if (i2 == 0) {
                b(i + 1, xbVar, bVar, z);
            } else {
                i(i + 1, xbVar, bVar);
            }
        }
    }

    private static void d(int i, zc.b bVar, v60 v60Var, boolean z) {
        float z2 = v60Var.z();
        int e = v60Var.P.f.e();
        int e2 = v60Var.R.f.e();
        int f = v60Var.P.f() + e;
        int f2 = e2 - v60Var.R.f();
        if (e == e2) {
            z2 = 0.5f;
        } else {
            e = f;
            e2 = f2;
        }
        int U = v60Var.U();
        int i2 = (e2 - e) - U;
        if (e > e2) {
            i2 = (e - e2) - U;
        }
        int i3 = ((int) (i2 > 0 ? (z2 * i2) + 0.5f : z2 * i2)) + e;
        int i4 = i3 + U;
        if (e > e2) {
            i4 = i3 - U;
        }
        v60Var.A0(i3, i4);
        b(i + 1, v60Var, bVar, z);
    }

    private static void e(int i, v60 v60Var, zc.b bVar, v60 v60Var2, boolean z) {
        float z2 = v60Var2.z();
        int e = v60Var2.P.f.e() + v60Var2.P.f();
        int e2 = v60Var2.R.f.e() - v60Var2.R.f();
        if (e2 >= e) {
            int U = v60Var2.U();
            if (v60Var2.T() != 8) {
                int i2 = v60Var2.v;
                if (i2 == 2) {
                    U = (int) (v60Var2.z() * 0.5f * (v60Var instanceof w60 ? v60Var.U() : v60Var.L().U()));
                } else if (i2 == 0) {
                    U = e2 - e;
                }
                U = Math.max(v60Var2.y, U);
                int i3 = v60Var2.z;
                if (i3 > 0) {
                    U = Math.min(i3, U);
                }
            }
            int i4 = e + ((int) ((z2 * ((e2 - e) - U)) + 0.5f));
            v60Var2.A0(i4, U + i4);
            b(i + 1, v60Var2, bVar, z);
        }
    }

    private static void f(int i, zc.b bVar, v60 v60Var) {
        float P = v60Var.P();
        int e = v60Var.Q.f.e();
        int e2 = v60Var.S.f.e();
        int f = v60Var.Q.f() + e;
        int f2 = e2 - v60Var.S.f();
        if (e == e2) {
            P = 0.5f;
        } else {
            e = f;
            e2 = f2;
        }
        int y = v60Var.y();
        int i2 = (e2 - e) - y;
        if (e > e2) {
            i2 = (e - e2) - y;
        }
        int i3 = (int) (i2 > 0 ? (P * i2) + 0.5f : P * i2);
        int i4 = e + i3;
        int i5 = i4 + y;
        if (e > e2) {
            i4 = e - i3;
            i5 = i4 - y;
        }
        v60Var.D0(i4, i5);
        i(i + 1, v60Var, bVar);
    }

    private static void g(int i, v60 v60Var, zc.b bVar, v60 v60Var2) {
        float P = v60Var2.P();
        int e = v60Var2.Q.f.e() + v60Var2.Q.f();
        int e2 = v60Var2.S.f.e() - v60Var2.S.f();
        if (e2 >= e) {
            int y = v60Var2.y();
            if (v60Var2.T() != 8) {
                int i2 = v60Var2.w;
                if (i2 == 2) {
                    y = (int) (P * 0.5f * (v60Var instanceof w60 ? v60Var.y() : v60Var.L().y()));
                } else if (i2 == 0) {
                    y = e2 - e;
                }
                y = Math.max(v60Var2.B, y);
                int i3 = v60Var2.C;
                if (i3 > 0) {
                    y = Math.min(i3, y);
                }
            }
            int i4 = e + ((int) ((P * ((e2 - e) - y)) + 0.5f));
            v60Var2.D0(i4, y + i4);
            i(i + 1, v60Var2, bVar);
        }
    }

    public static void h(w60 w60Var, zc.b bVar) {
        v60.b B = w60Var.B();
        v60.b R = w60Var.R();
        b = 0;
        c = 0;
        w60Var.t0();
        ArrayList m1 = w60Var.m1();
        int size = m1.size();
        for (int i = 0; i < size; i++) {
            ((v60) m1.get(i)).t0();
        }
        boolean K1 = w60Var.K1();
        if (B == v60.b.FIXED) {
            w60Var.A0(0, w60Var.U());
        } else {
            w60Var.B0(0);
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            v60 v60Var = (v60) m1.get(i2);
            if (v60Var instanceof ry0) {
                ry0 ry0Var = (ry0) v60Var;
                if (ry0Var.n1() == 1) {
                    if (ry0Var.o1() != -1) {
                        ry0Var.r1(ry0Var.o1());
                    } else if (ry0Var.p1() != -1 && w60Var.l0()) {
                        ry0Var.r1(w60Var.U() - ry0Var.p1());
                    } else if (w60Var.l0()) {
                        ry0Var.r1((int) ((ry0Var.q1() * w60Var.U()) + 0.5f));
                    }
                    z = true;
                }
            } else if ((v60Var instanceof xb) && ((xb) v60Var).s1() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                v60 v60Var2 = (v60) m1.get(i3);
                if (v60Var2 instanceof ry0) {
                    ry0 ry0Var2 = (ry0) v60Var2;
                    if (ry0Var2.n1() == 1) {
                        b(0, ry0Var2, bVar, K1);
                    }
                }
            }
        }
        b(0, w60Var, bVar, K1);
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                v60 v60Var3 = (v60) m1.get(i4);
                if (v60Var3 instanceof xb) {
                    xb xbVar = (xb) v60Var3;
                    if (xbVar.s1() == 0) {
                        c(0, xbVar, bVar, 0, K1);
                    }
                }
            }
        }
        if (R == v60.b.FIXED) {
            w60Var.D0(0, w60Var.y());
        } else {
            w60Var.C0(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            v60 v60Var4 = (v60) m1.get(i5);
            if (v60Var4 instanceof ry0) {
                ry0 ry0Var3 = (ry0) v60Var4;
                if (ry0Var3.n1() == 0) {
                    if (ry0Var3.o1() != -1) {
                        ry0Var3.r1(ry0Var3.o1());
                    } else if (ry0Var3.p1() != -1 && w60Var.m0()) {
                        ry0Var3.r1(w60Var.y() - ry0Var3.p1());
                    } else if (w60Var.m0()) {
                        ry0Var3.r1((int) ((ry0Var3.q1() * w60Var.y()) + 0.5f));
                    }
                    z3 = true;
                }
            } else if ((v60Var4 instanceof xb) && ((xb) v60Var4).s1() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                v60 v60Var5 = (v60) m1.get(i6);
                if (v60Var5 instanceof ry0) {
                    ry0 ry0Var4 = (ry0) v60Var5;
                    if (ry0Var4.n1() == 0) {
                        i(1, ry0Var4, bVar);
                    }
                }
            }
        }
        i(0, w60Var, bVar);
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                v60 v60Var6 = (v60) m1.get(i7);
                if (v60Var6 instanceof xb) {
                    xb xbVar2 = (xb) v60Var6;
                    if (xbVar2.s1() == 1) {
                        c(0, xbVar2, bVar, 1, K1);
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            v60 v60Var7 = (v60) m1.get(i8);
            if (v60Var7.k0() && a(0, v60Var7)) {
                w60.N1(0, v60Var7, bVar, a, zc.a.k);
                if (!(v60Var7 instanceof ry0)) {
                    b(0, v60Var7, bVar, K1);
                    i(0, v60Var7, bVar);
                } else if (((ry0) v60Var7).n1() == 0) {
                    i(0, v60Var7, bVar);
                } else {
                    b(0, v60Var7, bVar, K1);
                }
            }
        }
    }

    private static void i(int i, v60 v60Var, zc.b bVar) {
        o60 o60Var;
        o60 o60Var2;
        o60 o60Var3;
        o60 o60Var4;
        o60 o60Var5;
        if (v60Var.n0()) {
            return;
        }
        c++;
        if (!(v60Var instanceof w60) && v60Var.k0()) {
            int i2 = i + 1;
            if (a(i2, v60Var)) {
                w60.N1(i2, v60Var, bVar, new zc.a(), zc.a.k);
            }
        }
        o60 p = v60Var.p(o60.b.TOP);
        o60 p2 = v60Var.p(o60.b.BOTTOM);
        int e = p.e();
        int e2 = p2.e();
        if (p.d() != null && p.n()) {
            Iterator it = p.d().iterator();
            while (it.hasNext()) {
                o60 o60Var6 = (o60) it.next();
                v60 v60Var2 = o60Var6.d;
                int i3 = i + 1;
                boolean a2 = a(i3, v60Var2);
                if (v60Var2.k0() && a2) {
                    w60.N1(i3, v60Var2, bVar, new zc.a(), zc.a.k);
                }
                v60.b R = v60Var2.R();
                v60.b bVar2 = v60.b.MATCH_CONSTRAINT;
                if (R != bVar2 || a2) {
                    if (!v60Var2.k0()) {
                        o60 o60Var7 = v60Var2.Q;
                        if (o60Var6 == o60Var7 && v60Var2.S.f == null) {
                            int f = o60Var7.f() + e;
                            v60Var2.D0(f, v60Var2.y() + f);
                            i(i3, v60Var2, bVar);
                        } else {
                            o60 o60Var8 = v60Var2.S;
                            if (o60Var6 == o60Var8 && o60Var8.f == null) {
                                int f2 = e - o60Var8.f();
                                v60Var2.D0(f2 - v60Var2.y(), f2);
                                i(i3, v60Var2, bVar);
                            } else if (o60Var6 == o60Var7 && (o60Var3 = o60Var8.f) != null && o60Var3.n()) {
                                f(i3, bVar, v60Var2);
                            }
                        }
                    }
                } else if (v60Var2.R() == bVar2 && v60Var2.C >= 0 && v60Var2.B >= 0 && (v60Var2.T() == 8 || (v60Var2.w == 0 && v60Var2.w() == 0.0f))) {
                    if (!v60Var2.i0() && !v60Var2.j0() && ((o60Var6 == v60Var2.Q && (o60Var5 = v60Var2.S.f) != null && o60Var5.n()) || (o60Var6 == v60Var2.S && (o60Var4 = v60Var2.Q.f) != null && o60Var4.n()))) {
                        if (!v60Var2.i0()) {
                            g(i3, v60Var, bVar, v60Var2);
                        }
                    }
                }
            }
        }
        if (v60Var instanceof ry0) {
            return;
        }
        if (p2.d() != null && p2.n()) {
            Iterator it2 = p2.d().iterator();
            while (it2.hasNext()) {
                o60 o60Var9 = (o60) it2.next();
                v60 v60Var3 = o60Var9.d;
                int i4 = i + 1;
                boolean a3 = a(i4, v60Var3);
                if (v60Var3.k0() && a3) {
                    w60.N1(i4, v60Var3, bVar, new zc.a(), zc.a.k);
                }
                boolean z = (o60Var9 == v60Var3.Q && (o60Var2 = v60Var3.S.f) != null && o60Var2.n()) || (o60Var9 == v60Var3.S && (o60Var = v60Var3.Q.f) != null && o60Var.n());
                v60.b R2 = v60Var3.R();
                v60.b bVar3 = v60.b.MATCH_CONSTRAINT;
                if (R2 != bVar3 || a3) {
                    if (!v60Var3.k0()) {
                        o60 o60Var10 = v60Var3.Q;
                        if (o60Var9 == o60Var10 && v60Var3.S.f == null) {
                            int f3 = o60Var10.f() + e2;
                            v60Var3.D0(f3, v60Var3.y() + f3);
                            i(i4, v60Var3, bVar);
                        } else {
                            o60 o60Var11 = v60Var3.S;
                            if (o60Var9 == o60Var11 && o60Var10.f == null) {
                                int f4 = e2 - o60Var11.f();
                                v60Var3.D0(f4 - v60Var3.y(), f4);
                                i(i4, v60Var3, bVar);
                            } else if (z && !v60Var3.i0()) {
                                f(i4, bVar, v60Var3);
                            }
                        }
                    }
                } else if (v60Var3.R() == bVar3 && v60Var3.C >= 0 && v60Var3.B >= 0 && (v60Var3.T() == 8 || (v60Var3.w == 0 && v60Var3.w() == 0.0f))) {
                    if (!v60Var3.i0() && !v60Var3.j0() && z && !v60Var3.i0()) {
                        g(i4, v60Var, bVar, v60Var3);
                    }
                }
            }
        }
        o60 p3 = v60Var.p(o60.b.BASELINE);
        if (p3.d() != null && p3.n()) {
            int e3 = p3.e();
            Iterator it3 = p3.d().iterator();
            while (it3.hasNext()) {
                o60 o60Var12 = (o60) it3.next();
                v60 v60Var4 = o60Var12.d;
                int i5 = i + 1;
                boolean a4 = a(i5, v60Var4);
                if (v60Var4.k0() && a4) {
                    w60.N1(i5, v60Var4, bVar, new zc.a(), zc.a.k);
                }
                if (v60Var4.R() != v60.b.MATCH_CONSTRAINT || a4) {
                    if (!v60Var4.k0() && o60Var12 == v60Var4.T) {
                        v60Var4.z0(o60Var12.f() + e3);
                        i(i5, v60Var4, bVar);
                    }
                }
            }
        }
        v60Var.p0();
    }
}
