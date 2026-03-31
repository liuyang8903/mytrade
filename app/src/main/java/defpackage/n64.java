package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class n64 implements ca4 {
    private final m64 a;

    private n64(m64 m64Var) {
        l74.f(m64Var, "output");
        this.a = m64Var;
        m64Var.a = this;
    }

    public static n64 K(m64 m64Var) {
        n64 n64Var = m64Var.a;
        return n64Var != null ? n64Var : new n64(m64Var);
    }

    @Override // defpackage.ca4
    public final void A(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void B(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.n(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void C(int i, long j) {
        this.a.v(i, j);
    }

    @Override // defpackage.ca4
    public final void D(int i) {
        this.a.s(i, 3);
    }

    @Override // defpackage.ca4
    public final void E(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void F(int i, e64 e64Var) {
        this.a.j(i, e64Var);
    }

    @Override // defpackage.ca4
    public final void G(int i, long j) {
        this.a.m(i, j);
    }

    @Override // defpackage.ca4
    public final void H(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                m64 m64Var = this.a;
                long longValue = ((Long) list.get(i2)).longValue();
                m64Var.v(i, (longValue >> 63) ^ (longValue + longValue));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += m64.b((longValue2 >> 63) ^ (longValue2 + longValue2));
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            m64 m64Var2 = this.a;
            long longValue3 = ((Long) list.get(i2)).longValue();
            m64Var2.w((longValue3 >> 63) ^ (longValue3 + longValue3));
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void I(int i, long j) {
        this.a.v(i, (j >> 63) ^ (j + j));
    }

    @Override // defpackage.ca4
    public final void J(int i) {
        this.a.s(i, 4);
    }

    @Override // defpackage.ca4
    public final void a(int i, Object obj, a94 a94Var) {
        m64 m64Var = this.a;
        m64Var.s(i, 3);
        a94Var.b((p84) obj, m64Var.a);
        m64Var.s(i, 4);
    }

    @Override // defpackage.ca4
    public final void b(int i, int i2) {
        this.a.t(i, i2);
    }

    @Override // defpackage.ca4
    public final void c(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.n(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void d(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.j(i, (e64) list.get(i2));
        }
    }

    @Override // defpackage.ca4
    public final void e(int i, int i2) {
        this.a.k(i, i2);
    }

    @Override // defpackage.ca4
    public final void f(int i, boolean z) {
        this.a.i(i, z);
    }

    @Override // defpackage.ca4
    public final void g(int i, int i2) {
        this.a.t(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // defpackage.ca4
    public final void h(int i, String str) {
        this.a.r(i, str);
    }

    @Override // defpackage.ca4
    public final void i(int i, long j) {
        this.a.v(i, j);
    }

    @Override // defpackage.ca4
    public final void j(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.i(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.h(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void k(int i, long j) {
        this.a.m(i, j);
    }

    @Override // defpackage.ca4
    public final void l(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.t(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += m64.a(((Integer) list.get(i4)).intValue());
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.u(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void m(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void n(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.o(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += m64.z(((Integer) list.get(i4)).intValue());
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.p(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void o(int i, int i2) {
        this.a.o(i, i2);
    }

    @Override // defpackage.ca4
    public final void p(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.o(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += m64.z(((Integer) list.get(i4)).intValue());
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.p(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void q(int i, Object obj, a94 a94Var) {
        Object obj2 = (p84) obj;
        j64 j64Var = (j64) this.a;
        j64Var.u((i << 3) | 2);
        k54 k54Var = (k54) obj2;
        int i2 = k54Var.i();
        if (i2 == -1) {
            i2 = a94Var.e(k54Var);
            k54Var.k(i2);
        }
        j64Var.u(i2);
        a94Var.b(obj2, j64Var.a);
    }

    @Override // defpackage.ca4
    public final void r(int i, int i2) {
        this.a.o(i, i2);
    }

    @Override // defpackage.ca4
    public final void s(int i, List list) {
        int i2 = 0;
        if (!(list instanceof q74)) {
            while (i2 < list.size()) {
                this.a.r(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        q74 q74Var = (q74) list;
        while (i2 < list.size()) {
            Object E = q74Var.E(i2);
            if (E instanceof String) {
                this.a.r(i, (String) E);
            } else {
                this.a.j(i, (e64) E);
            }
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void t(int i, double d) {
        this.a.m(i, Double.doubleToRawLongBits(d));
    }

    @Override // defpackage.ca4
    public final void u(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.n(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void v(int i, int i2) {
        this.a.k(i, i2);
    }

    @Override // defpackage.ca4
    public final void w(int i, float f) {
        this.a.k(i, Float.floatToRawIntBits(f));
    }

    @Override // defpackage.ca4
    public final void x(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                m64 m64Var = this.a;
                int intValue = ((Integer) list.get(i2)).intValue();
                m64Var.t(i, (intValue >> 31) ^ (intValue + intValue));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += m64.a((intValue2 >> 31) ^ (intValue2 + intValue2));
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            m64 m64Var2 = this.a;
            int intValue3 = ((Integer) list.get(i2)).intValue();
            m64Var2.u((intValue3 >> 31) ^ (intValue3 + intValue3));
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void y(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.v(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += m64.b(((Long) list.get(i4)).longValue());
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.w(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.ca4
    public final void z(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.v(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += m64.b(((Long) list.get(i4)).longValue());
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.w(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
