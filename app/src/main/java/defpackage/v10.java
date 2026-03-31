package defpackage;

import defpackage.pg3;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class v10 implements wc2 {
    private final u10 a;
    private int b;
    private int c;
    private int d = 0;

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
                a[pg3.b.z.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[pg3.b.o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[pg3.b.B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[pg3.b.u.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[pg3.b.t.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[pg3.b.p.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[pg3.b.s.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[pg3.b.q.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[pg3.b.y.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[pg3.b.C.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[pg3.b.D.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[pg3.b.E.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[pg3.b.F.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[pg3.b.w.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[pg3.b.A.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[pg3.b.r.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private v10(u10 u10Var) {
        u10 u10Var2 = (u10) j61.b(u10Var, "input");
        this.a = u10Var2;
        u10Var2.d = this;
    }

    public static v10 O(u10 u10Var) {
        v10 v10Var = u10Var.d;
        return v10Var != null ? v10Var : new v10(u10Var);
    }

    private void P(Object obj, ck2 ck2Var, rn0 rn0Var) {
        int i = this.c;
        this.c = pg3.c(pg3.a(this.b), 4);
        try {
            ck2Var.d(obj, this, rn0Var);
            if (this.b == this.c) {
            } else {
                throw p61.h();
            }
        } finally {
            this.c = i;
        }
    }

    private void Q(Object obj, ck2 ck2Var, rn0 rn0Var) {
        int D = this.a.D();
        u10 u10Var = this.a;
        if (u10Var.a >= u10Var.b) {
            throw p61.i();
        }
        int m = u10Var.m(D);
        this.a.a++;
        ck2Var.d(obj, this, rn0Var);
        this.a.a(0);
        r5.a--;
        this.a.l(m);
    }

    private Object R(pg3.b bVar, Class cls, rn0 rn0Var) {
        switch (a.a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(h());
            case 2:
                return D();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(s());
            case 5:
                return Integer.valueOf(g());
            case 6:
                return Long.valueOf(c());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(F());
            case 9:
                return Long.valueOf(L());
            case 10:
                return U(cls, rn0Var);
            case 11:
                return Integer.valueOf(H());
            case 12:
                return Long.valueOf(l());
            case 13:
                return Integer.valueOf(w());
            case 14:
                return Long.valueOf(x());
            case 15:
                return M();
            case 16:
                return Integer.valueOf(n());
            case 17:
                return Long.valueOf(b());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private Object S(ck2 ck2Var, rn0 rn0Var) {
        Object h = ck2Var.h();
        P(h, ck2Var, rn0Var);
        ck2Var.b(h);
        return h;
    }

    private Object T(ck2 ck2Var, rn0 rn0Var) {
        Object h = ck2Var.h();
        Q(h, ck2Var, rn0Var);
        ck2Var.b(h);
        return h;
    }

    private void W(int i) {
        if (this.a.e() != i) {
            throw p61.m();
        }
    }

    private void X(int i) {
        if (pg3.b(this.b) != i) {
            throw p61.e();
        }
    }

    private void Y(int i) {
        if ((i & 3) != 0) {
            throw p61.h();
        }
    }

    private void Z(int i) {
        if ((i & 7) != 0) {
            throw p61.h();
        }
    }

    @Override // defpackage.wc2
    public int A() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = this.a.C();
        }
        int i2 = this.b;
        if (i2 == 0 || i2 == this.c) {
            return Integer.MAX_VALUE;
        }
        return pg3.a(i2);
    }

    @Override // defpackage.wc2
    public void B(List list) {
        V(list, false);
    }

    @Override // defpackage.wc2
    public void C(List list) {
        V(list, true);
    }

    @Override // defpackage.wc2
    public ni D() {
        X(2);
        return this.a.o();
    }

    @Override // defpackage.wc2
    public void E(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 2) {
            int D = this.a.D();
            Y(D);
            int e = this.a.e() + D;
            do {
                list.add(Float.valueOf(this.a.t()));
            } while (this.a.e() < e);
            return;
        }
        if (b != 5) {
            throw p61.e();
        }
        do {
            list.add(Float.valueOf(this.a.t()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.b);
        this.d = C;
    }

    @Override // defpackage.wc2
    public int F() {
        X(0);
        return this.a.u();
    }

    @Override // defpackage.wc2
    public boolean G() {
        int i;
        if (this.a.f() || (i = this.b) == this.c) {
            return false;
        }
        return this.a.F(i);
    }

    @Override // defpackage.wc2
    public int H() {
        X(5);
        return this.a.w();
    }

    @Override // defpackage.wc2
    public void I(List list) {
        int C;
        if (pg3.b(this.b) != 2) {
            throw p61.e();
        }
        do {
            list.add(D());
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.b);
        this.d = C;
    }

    @Override // defpackage.wc2
    public void J(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 1) {
            do {
                list.add(Double.valueOf(this.a.p()));
                if (this.a.f()) {
                    return;
                } else {
                    C = this.a.C();
                }
            } while (C == this.b);
            this.d = C;
            return;
        }
        if (b != 2) {
            throw p61.e();
        }
        int D = this.a.D();
        Z(D);
        int e = this.a.e() + D;
        do {
            list.add(Double.valueOf(this.a.p()));
        } while (this.a.e() < e);
    }

    @Override // defpackage.wc2
    public void K(List list, ck2 ck2Var, rn0 rn0Var) {
        int C;
        if (pg3.b(this.b) != 3) {
            throw p61.e();
        }
        int i = this.b;
        do {
            list.add(S(ck2Var, rn0Var));
            if (this.a.f() || this.d != 0) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == i);
        this.d = C;
    }

    @Override // defpackage.wc2
    public long L() {
        X(0);
        return this.a.v();
    }

    @Override // defpackage.wc2
    public String M() {
        X(2);
        return this.a.B();
    }

    @Override // defpackage.wc2
    public void N(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 1) {
            do {
                list.add(Long.valueOf(this.a.s()));
                if (this.a.f()) {
                    return;
                } else {
                    C = this.a.C();
                }
            } while (C == this.b);
            this.d = C;
            return;
        }
        if (b != 2) {
            throw p61.e();
        }
        int D = this.a.D();
        Z(D);
        int e = this.a.e() + D;
        do {
            list.add(Long.valueOf(this.a.s()));
        } while (this.a.e() < e);
    }

    public Object U(Class cls, rn0 rn0Var) {
        X(2);
        return T(q72.a().c(cls), rn0Var);
    }

    public void V(List list, boolean z) {
        int C;
        if (pg3.b(this.b) != 2) {
            throw p61.e();
        }
        do {
            list.add(z ? M() : z());
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.b);
        this.d = C;
    }

    @Override // defpackage.wc2
    public void a(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 0) {
            do {
                list.add(Integer.valueOf(this.a.y()));
                if (this.a.f()) {
                    return;
                } else {
                    C = this.a.C();
                }
            } while (C == this.b);
            this.d = C;
            return;
        }
        if (b != 2) {
            throw p61.e();
        }
        int e = this.a.e() + this.a.D();
        do {
            list.add(Integer.valueOf(this.a.y()));
        } while (this.a.e() < e);
        W(e);
    }

    @Override // defpackage.wc2
    public long b() {
        X(0);
        return this.a.E();
    }

    @Override // defpackage.wc2
    public long c() {
        X(1);
        return this.a.s();
    }

    @Override // defpackage.wc2
    public void d(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 2) {
            int D = this.a.D();
            Y(D);
            int e = this.a.e() + D;
            do {
                list.add(Integer.valueOf(this.a.w()));
            } while (this.a.e() < e);
            return;
        }
        if (b != 5) {
            throw p61.e();
        }
        do {
            list.add(Integer.valueOf(this.a.w()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.b);
        this.d = C;
    }

    @Override // defpackage.wc2
    public void e(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 0) {
            do {
                list.add(Long.valueOf(this.a.z()));
                if (this.a.f()) {
                    return;
                } else {
                    C = this.a.C();
                }
            } while (C == this.b);
            this.d = C;
            return;
        }
        if (b != 2) {
            throw p61.e();
        }
        int e = this.a.e() + this.a.D();
        do {
            list.add(Long.valueOf(this.a.z()));
        } while (this.a.e() < e);
        W(e);
    }

    @Override // defpackage.wc2
    public void f(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 0) {
            do {
                list.add(Integer.valueOf(this.a.D()));
                if (this.a.f()) {
                    return;
                } else {
                    C = this.a.C();
                }
            } while (C == this.b);
            this.d = C;
            return;
        }
        if (b != 2) {
            throw p61.e();
        }
        int e = this.a.e() + this.a.D();
        do {
            list.add(Integer.valueOf(this.a.D()));
        } while (this.a.e() < e);
        W(e);
    }

    @Override // defpackage.wc2
    public int g() {
        X(5);
        return this.a.r();
    }

    @Override // defpackage.wc2
    public boolean h() {
        X(0);
        return this.a.n();
    }

    @Override // defpackage.wc2
    public void i(List list, ck2 ck2Var, rn0 rn0Var) {
        int C;
        if (pg3.b(this.b) != 2) {
            throw p61.e();
        }
        int i = this.b;
        do {
            list.add(T(ck2Var, rn0Var));
            if (this.a.f() || this.d != 0) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == i);
        this.d = C;
    }

    @Override // defpackage.wc2
    public void j(Object obj, ck2 ck2Var, rn0 rn0Var) {
        X(2);
        Q(obj, ck2Var, rn0Var);
    }

    @Override // defpackage.wc2
    public void k(Object obj, ck2 ck2Var, rn0 rn0Var) {
        X(3);
        P(obj, ck2Var, rn0Var);
    }

    @Override // defpackage.wc2
    public long l() {
        X(1);
        return this.a.x();
    }

    @Override // defpackage.wc2
    public void m(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 0) {
            do {
                list.add(Long.valueOf(this.a.E()));
                if (this.a.f()) {
                    return;
                } else {
                    C = this.a.C();
                }
            } while (C == this.b);
            this.d = C;
            return;
        }
        if (b != 2) {
            throw p61.e();
        }
        int e = this.a.e() + this.a.D();
        do {
            list.add(Long.valueOf(this.a.E()));
        } while (this.a.e() < e);
        W(e);
    }

    @Override // defpackage.wc2
    public int n() {
        X(0);
        return this.a.D();
    }

    @Override // defpackage.wc2
    public void o(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 0) {
            do {
                list.add(Long.valueOf(this.a.v()));
                if (this.a.f()) {
                    return;
                } else {
                    C = this.a.C();
                }
            } while (C == this.b);
            this.d = C;
            return;
        }
        if (b != 2) {
            throw p61.e();
        }
        int e = this.a.e() + this.a.D();
        do {
            list.add(Long.valueOf(this.a.v()));
        } while (this.a.e() < e);
        W(e);
    }

    @Override // defpackage.wc2
    public void p(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 1) {
            do {
                list.add(Long.valueOf(this.a.x()));
                if (this.a.f()) {
                    return;
                } else {
                    C = this.a.C();
                }
            } while (C == this.b);
            this.d = C;
            return;
        }
        if (b != 2) {
            throw p61.e();
        }
        int D = this.a.D();
        Z(D);
        int e = this.a.e() + D;
        do {
            list.add(Long.valueOf(this.a.x()));
        } while (this.a.e() < e);
    }

    @Override // defpackage.wc2
    public void q(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 0) {
            do {
                list.add(Integer.valueOf(this.a.u()));
                if (this.a.f()) {
                    return;
                } else {
                    C = this.a.C();
                }
            } while (C == this.b);
            this.d = C;
            return;
        }
        if (b != 2) {
            throw p61.e();
        }
        int e = this.a.e() + this.a.D();
        do {
            list.add(Integer.valueOf(this.a.u()));
        } while (this.a.e() < e);
        W(e);
    }

    @Override // defpackage.wc2
    public void r(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 0) {
            do {
                list.add(Integer.valueOf(this.a.q()));
                if (this.a.f()) {
                    return;
                } else {
                    C = this.a.C();
                }
            } while (C == this.b);
            this.d = C;
            return;
        }
        if (b != 2) {
            throw p61.e();
        }
        int e = this.a.e() + this.a.D();
        do {
            list.add(Integer.valueOf(this.a.q()));
        } while (this.a.e() < e);
        W(e);
    }

    @Override // defpackage.wc2
    public double readDouble() {
        X(1);
        return this.a.p();
    }

    @Override // defpackage.wc2
    public float readFloat() {
        X(5);
        return this.a.t();
    }

    @Override // defpackage.wc2
    public int s() {
        X(0);
        return this.a.q();
    }

    @Override // defpackage.wc2
    public int t() {
        return this.b;
    }

    @Override // defpackage.wc2
    public void u(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 2) {
            int D = this.a.D();
            Y(D);
            int e = this.a.e() + D;
            do {
                list.add(Integer.valueOf(this.a.r()));
            } while (this.a.e() < e);
            return;
        }
        if (b != 5) {
            throw p61.e();
        }
        do {
            list.add(Integer.valueOf(this.a.r()));
            if (this.a.f()) {
                return;
            } else {
                C = this.a.C();
            }
        } while (C == this.b);
        this.d = C;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0061, code lost:
    
        r7.a.l(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0066, code lost:
    
        return;
     */
    @Override // defpackage.wc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(java.util.Map r8, eh1.a r9, defpackage.rn0 r10) {
        /*
            r7 = this;
            r0 = 2
            r7.X(r0)
            u10 r1 = r7.a
            int r1 = r1.D()
            u10 r2 = r7.a
            int r1 = r2.m(r1)
            java.lang.Object r2 = r9.b
            java.lang.Object r3 = r9.d
        L14:
            int r4 = r7.A()     // Catch: java.lang.Throwable -> L3a
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5e
            u10 r5 = r7.a     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.f()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L26
            goto L5e
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L49
            if (r4 == r0) goto L3c
            boolean r4 = r7.G()     // Catch: java.lang.Throwable -> L3a p61.a -> L51
            if (r4 == 0) goto L34
            goto L14
        L34:
            p61 r4 = new p61     // Catch: java.lang.Throwable -> L3a p61.a -> L51
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L3a p61.a -> L51
            throw r4     // Catch: java.lang.Throwable -> L3a p61.a -> L51
        L3a:
            r8 = move-exception
            goto L67
        L3c:
            pg3$b r4 = r9.c     // Catch: java.lang.Throwable -> L3a p61.a -> L51
            java.lang.Object r5 = r9.d     // Catch: java.lang.Throwable -> L3a p61.a -> L51
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L3a p61.a -> L51
            java.lang.Object r3 = r7.R(r4, r5, r10)     // Catch: java.lang.Throwable -> L3a p61.a -> L51
            goto L14
        L49:
            pg3$b r4 = r9.a     // Catch: java.lang.Throwable -> L3a p61.a -> L51
            r5 = 0
            java.lang.Object r2 = r7.R(r4, r5, r5)     // Catch: java.lang.Throwable -> L3a p61.a -> L51
            goto L14
        L51:
            boolean r4 = r7.G()     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L58
            goto L14
        L58:
            p61 r8 = new p61     // Catch: java.lang.Throwable -> L3a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L3a
            throw r8     // Catch: java.lang.Throwable -> L3a
        L5e:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L3a
            u10 r8 = r7.a
            r8.l(r1)
            return
        L67:
            u10 r9 = r7.a
            r9.l(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v10.v(java.util.Map, eh1$a, rn0):void");
    }

    @Override // defpackage.wc2
    public int w() {
        X(0);
        return this.a.y();
    }

    @Override // defpackage.wc2
    public long x() {
        X(0);
        return this.a.z();
    }

    @Override // defpackage.wc2
    public void y(List list) {
        int C;
        int b = pg3.b(this.b);
        if (b == 0) {
            do {
                list.add(Boolean.valueOf(this.a.n()));
                if (this.a.f()) {
                    return;
                } else {
                    C = this.a.C();
                }
            } while (C == this.b);
            this.d = C;
            return;
        }
        if (b != 2) {
            throw p61.e();
        }
        int e = this.a.e() + this.a.D();
        do {
            list.add(Boolean.valueOf(this.a.n()));
        } while (this.a.e() < e);
        W(e);
    }

    @Override // defpackage.wc2
    public String z() {
        X(2);
        return this.a.A();
    }
}
