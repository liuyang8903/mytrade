package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class kq3 implements zt3 {
    private final jq3 a;

    private kq3(jq3 jq3Var) {
        ir3.f(jq3Var, "output");
        this.a = jq3Var;
        jq3Var.a = this;
    }

    public static kq3 K(jq3 jq3Var) {
        kq3 kq3Var = jq3Var.a;
        return kq3Var != null ? kq3Var : new kq3(jq3Var);
    }

    @Override // defpackage.zt3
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

    @Override // defpackage.zt3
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

    @Override // defpackage.zt3
    public final void C(int i, long j) {
        this.a.v(i, j);
    }

    @Override // defpackage.zt3
    public final void D(int i) {
        this.a.s(i, 3);
    }

    @Override // defpackage.zt3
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

    @Override // defpackage.zt3
    public final void F(int i, bq3 bq3Var) {
        this.a.j(i, bq3Var);
    }

    @Override // defpackage.zt3
    public final void G(int i, long j) {
        this.a.m(i, j);
    }

    @Override // defpackage.zt3
    public final void H(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jq3 jq3Var = this.a;
                long longValue = ((Long) list.get(i2)).longValue();
                jq3Var.v(i, (longValue >> 63) ^ (longValue + longValue));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += jq3.b((longValue2 >> 63) ^ (longValue2 + longValue2));
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            jq3 jq3Var2 = this.a;
            long longValue3 = ((Long) list.get(i2)).longValue();
            jq3Var2.w((longValue3 >> 63) ^ (longValue3 + longValue3));
            i2++;
        }
    }

    @Override // defpackage.zt3
    public final void I(int i, long j) {
        this.a.v(i, (j >> 63) ^ (j + j));
    }

    @Override // defpackage.zt3
    public final void J(int i) {
        this.a.s(i, 4);
    }

    @Override // defpackage.zt3
    public final void a(int i, Object obj, xs3 xs3Var) {
        jq3 jq3Var = this.a;
        jq3Var.s(i, 3);
        xs3Var.b((ms3) obj, jq3Var.a);
        jq3Var.s(i, 4);
    }

    @Override // defpackage.zt3
    public final void b(int i, int i2) {
        this.a.t(i, i2);
    }

    @Override // defpackage.zt3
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

    @Override // defpackage.zt3
    public final void d(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.j(i, (bq3) list.get(i2));
        }
    }

    @Override // defpackage.zt3
    public final void e(int i, int i2) {
        this.a.k(i, i2);
    }

    @Override // defpackage.zt3
    public final void f(int i, boolean z) {
        this.a.i(i, z);
    }

    @Override // defpackage.zt3
    public final void g(int i, int i2) {
        this.a.t(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // defpackage.zt3
    public final void h(int i, String str) {
        this.a.r(i, str);
    }

    @Override // defpackage.zt3
    public final void i(int i, long j) {
        this.a.v(i, j);
    }

    @Override // defpackage.zt3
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

    @Override // defpackage.zt3
    public final void k(int i, long j) {
        this.a.m(i, j);
    }

    @Override // defpackage.zt3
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
            i3 += jq3.a(((Integer) list.get(i4)).intValue());
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.u(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.zt3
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

    @Override // defpackage.zt3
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
            i3 += jq3.z(((Integer) list.get(i4)).intValue());
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.p(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.zt3
    public final void o(int i, int i2) {
        this.a.o(i, i2);
    }

    @Override // defpackage.zt3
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
            i3 += jq3.z(((Integer) list.get(i4)).intValue());
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.p(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // defpackage.zt3
    public final void q(int i, Object obj, xs3 xs3Var) {
        Object obj2 = (ms3) obj;
        gq3 gq3Var = (gq3) this.a;
        gq3Var.u((i << 3) | 2);
        hp3 hp3Var = (hp3) obj2;
        int j = hp3Var.j();
        if (j == -1) {
            j = xs3Var.e(hp3Var);
            hp3Var.l(j);
        }
        gq3Var.u(j);
        xs3Var.b(obj2, gq3Var.a);
    }

    @Override // defpackage.zt3
    public final void r(int i, int i2) {
        this.a.o(i, i2);
    }

    @Override // defpackage.zt3
    public final void s(int i, List list) {
        int i2 = 0;
        if (!(list instanceof nr3)) {
            while (i2 < list.size()) {
                this.a.r(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        nr3 nr3Var = (nr3) list;
        while (i2 < list.size()) {
            Object x = nr3Var.x(i2);
            if (x instanceof String) {
                this.a.r(i, (String) x);
            } else {
                this.a.j(i, (bq3) x);
            }
            i2++;
        }
    }

    @Override // defpackage.zt3
    public final void t(int i, double d) {
        this.a.m(i, Double.doubleToRawLongBits(d));
    }

    @Override // defpackage.zt3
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

    @Override // defpackage.zt3
    public final void v(int i, int i2) {
        this.a.k(i, i2);
    }

    @Override // defpackage.zt3
    public final void w(int i, float f) {
        this.a.k(i, Float.floatToRawIntBits(f));
    }

    @Override // defpackage.zt3
    public final void x(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                jq3 jq3Var = this.a;
                int intValue = ((Integer) list.get(i2)).intValue();
                jq3Var.t(i, (intValue >> 31) ^ (intValue + intValue));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += jq3.a((intValue2 >> 31) ^ (intValue2 + intValue2));
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            jq3 jq3Var2 = this.a;
            int intValue3 = ((Integer) list.get(i2)).intValue();
            jq3Var2.u((intValue3 >> 31) ^ (intValue3 + intValue3));
            i2++;
        }
    }

    @Override // defpackage.zt3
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
            i3 += jq3.b(((Long) list.get(i4)).longValue());
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.w(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // defpackage.zt3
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
            i3 += jq3.b(((Long) list.get(i4)).longValue());
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.w(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
