package defpackage;

import defpackage.eh1;
import defpackage.kl3;
import defpackage.pg3;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class x10 implements kl3 {
    private final w10 a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[pg3.b.values().length];
            a = iArr;
            try {
                iArr[pg3.b.v.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[pg3.b.u.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[pg3.b.s.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[pg3.b.C.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[pg3.b.E.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[pg3.b.A.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[pg3.b.t.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[pg3.b.q.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[pg3.b.D.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[pg3.b.F.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[pg3.b.r.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[pg3.b.w.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private x10(w10 w10Var) {
        w10 w10Var2 = (w10) j61.b(w10Var, "output");
        this.a = w10Var2;
        w10Var2.a = this;
    }

    public static x10 P(w10 w10Var) {
        x10 x10Var = w10Var.a;
        return x10Var != null ? x10Var : new x10(w10Var);
    }

    private void Q(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.a0(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.d(((Boolean) list.get(i4)).booleanValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.b0(((Boolean) list.get(i2)).booleanValue());
            i2++;
        }
    }

    private void R(int i, boolean z, Object obj, eh1.a aVar) {
        this.a.M0(i, 2);
        this.a.O0(eh1.b(aVar, Boolean.valueOf(z), obj));
        eh1.e(this.a, aVar, Boolean.valueOf(z), obj);
    }

    private void S(int i, eh1.a aVar, Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = ((Integer) it.next()).intValue();
            i2++;
        }
        Arrays.sort(iArr);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            Object obj = map.get(Integer.valueOf(i4));
            this.a.M0(i, 2);
            this.a.O0(eh1.b(aVar, Integer.valueOf(i4), obj));
            eh1.e(this.a, aVar, Integer.valueOf(i4), obj);
        }
    }

    private void T(int i, eh1.a aVar, Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            jArr[i2] = ((Long) it.next()).longValue();
            i2++;
        }
        Arrays.sort(jArr);
        for (int i3 = 0; i3 < size; i3++) {
            long j = jArr[i3];
            Object obj = map.get(Long.valueOf(j));
            this.a.M0(i, 2);
            this.a.O0(eh1.b(aVar, Long.valueOf(j), obj));
            eh1.e(this.a, aVar, Long.valueOf(j), obj);
        }
    }

    private void U(int i, eh1.a aVar, Map map) {
        switch (a.a[aVar.a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    R(i, false, obj, aVar);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    R(i, true, obj2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                S(i, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                T(i, aVar, map);
                return;
            case 12:
                V(i, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.a);
        }
    }

    private void V(int i, eh1.a aVar, Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            strArr[i2] = (String) it.next();
            i2++;
        }
        Arrays.sort(strArr);
        for (int i3 = 0; i3 < size; i3++) {
            String str = strArr[i3];
            Object obj = map.get(str);
            this.a.M0(i, 2);
            this.a.O0(eh1.b(aVar, str, obj));
            eh1.e(this.a, aVar, str, obj);
        }
    }

    private void W(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.g0(i, ((Double) list.get(i2)).doubleValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.i(((Double) list.get(i4)).doubleValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.h0(((Double) list.get(i2)).doubleValue());
            i2++;
        }
    }

    private void X(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.i0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.k(((Integer) list.get(i4)).intValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.j0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    private void Y(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.m(((Integer) list.get(i4)).intValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.l0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    private void Z(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.o(((Long) list.get(i4)).longValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.n0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    private void a0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.o0(i, ((Float) list.get(i2)).floatValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.q(((Float) list.get(i4)).floatValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.p0(((Float) list.get(i2)).floatValue());
            i2++;
        }
    }

    private void b0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.u0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.v(((Integer) list.get(i4)).intValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.v0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    private void c0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.w0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.x(((Long) list.get(i4)).longValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.x0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    private void d0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.C0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.F(((Integer) list.get(i4)).intValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.D0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    private void e0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.E0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.H(((Long) list.get(i4)).longValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.F0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    private void g0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.I0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.L(((Long) list.get(i4)).longValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.J0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    private void i0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.P0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.S(((Long) list.get(i4)).longValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.Q0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.kl3
    public void A(int i, List list, ck2 ck2Var) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            a(i, list.get(i2), ck2Var);
        }
    }

    @Override // defpackage.kl3
    public void B(int i, List list, boolean z) {
        Q(i, list, z);
    }

    @Override // defpackage.kl3
    public void C(int i, List list, ck2 ck2Var) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            o(i, list.get(i2), ck2Var);
        }
    }

    @Override // defpackage.kl3
    public void D(int i, List list, boolean z) {
        h0(i, list, z);
    }

    @Override // defpackage.kl3
    public void E(int i, List list, boolean z) {
        g0(i, list, z);
    }

    @Override // defpackage.kl3
    public void F(int i, long j) {
        this.a.I0(i, j);
    }

    @Override // defpackage.kl3
    public void G(int i, float f) {
        this.a.o0(i, f);
    }

    @Override // defpackage.kl3
    public void H(int i) {
        this.a.M0(i, 4);
    }

    @Override // defpackage.kl3
    public void I(int i, List list, boolean z) {
        f0(i, list, z);
    }

    @Override // defpackage.kl3
    public void J(int i, int i2) {
        this.a.i0(i, i2);
    }

    @Override // defpackage.kl3
    public void K(int i, List list, boolean z) {
        c0(i, list, z);
    }

    @Override // defpackage.kl3
    public void L(int i, List list, boolean z) {
        X(i, list, z);
    }

    @Override // defpackage.kl3
    public void M(int i, List list, boolean z) {
        W(i, list, z);
    }

    @Override // defpackage.kl3
    public void N(int i, int i2) {
        this.a.G0(i, i2);
    }

    @Override // defpackage.kl3
    public void O(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.e0(i, (ni) list.get(i2));
        }
    }

    @Override // defpackage.kl3
    public void a(int i, Object obj, ck2 ck2Var) {
        this.a.y0(i, (dk1) obj, ck2Var);
    }

    @Override // defpackage.kl3
    public void b(int i, List list, boolean z) {
        a0(i, list, z);
    }

    @Override // defpackage.kl3
    public void c(int i, int i2) {
        this.a.N0(i, i2);
    }

    @Override // defpackage.kl3
    public final void d(int i, Object obj) {
        if (obj instanceof ni) {
            this.a.B0(i, (ni) obj);
        } else {
            this.a.A0(i, (dk1) obj);
        }
    }

    @Override // defpackage.kl3
    public void e(int i, ni niVar) {
        this.a.e0(i, niVar);
    }

    @Override // defpackage.kl3
    public void f(int i, int i2) {
        this.a.k0(i, i2);
    }

    public void f0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.G0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.J(((Integer) list.get(i4)).intValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.H0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.kl3
    public void g(int i, double d) {
        this.a.g0(i, d);
    }

    @Override // defpackage.kl3
    public void h(int i, List list, boolean z) {
        e0(i, list, z);
    }

    public void h0(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.N0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.M0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += w10.Q(((Integer) list.get(i4)).intValue());
        }
        this.a.O0(i3);
        while (i2 < list.size()) {
            this.a.O0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.kl3
    public void i(int i, List list, boolean z) {
        i0(i, list, z);
    }

    @Override // defpackage.kl3
    public void j(int i, long j) {
        this.a.m0(i, j);
    }

    @Override // defpackage.kl3
    public kl3.a k() {
        return kl3.a.ASCENDING;
    }

    @Override // defpackage.kl3
    public void l(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.K0(i, (String) list.get(i2));
        }
    }

    @Override // defpackage.kl3
    public void m(int i, String str) {
        this.a.K0(i, str);
    }

    @Override // defpackage.kl3
    public void n(int i, long j) {
        this.a.P0(i, j);
    }

    @Override // defpackage.kl3
    public void o(int i, Object obj, ck2 ck2Var) {
        this.a.r0(i, (dk1) obj, ck2Var);
    }

    @Override // defpackage.kl3
    public void p(int i, List list, boolean z) {
        b0(i, list, z);
    }

    @Override // defpackage.kl3
    public void q(int i, long j) {
        this.a.w0(i, j);
    }

    @Override // defpackage.kl3
    public void r(int i, boolean z) {
        this.a.a0(i, z);
    }

    @Override // defpackage.kl3
    public void s(int i, eh1.a aVar, Map map) {
        if (this.a.X()) {
            U(i, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.a.M0(i, 2);
            this.a.O0(eh1.b(aVar, entry.getKey(), entry.getValue()));
            eh1.e(this.a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // defpackage.kl3
    public void t(int i, int i2) {
        this.a.C0(i, i2);
    }

    @Override // defpackage.kl3
    public void u(int i) {
        this.a.M0(i, 3);
    }

    @Override // defpackage.kl3
    public void v(int i, int i2) {
        this.a.u0(i, i2);
    }

    @Override // defpackage.kl3
    public void w(int i, List list, boolean z) {
        Z(i, list, z);
    }

    @Override // defpackage.kl3
    public void x(int i, List list, boolean z) {
        d0(i, list, z);
    }

    @Override // defpackage.kl3
    public void y(int i, long j) {
        this.a.E0(i, j);
    }

    @Override // defpackage.kl3
    public void z(int i, List list, boolean z) {
        Y(i, list, z);
    }
}
