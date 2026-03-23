package defpackage;

import defpackage.b52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class se2 extends v implements ii1, vn0, ns0 {
    private final int q;
    private final int r;
    private final jh s;
    private Object[] t;
    private long u;
    private long v;
    private int w;
    private int x;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a implements ke0 {
        public final se2 m;
        public long n;
        public final Object o;
        public final n70 p;

        public a(se2 se2Var, long j, Object obj, n70 n70Var) {
            this.m = se2Var;
            this.n = j;
            this.o = obj;
            this.p = n70Var;
        }

        @Override // defpackage.ke0
        public void h() {
            this.m.A(this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jh.values().length];
            try {
                iArr[jh.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jh.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[jh.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends p70 {
        Object p;
        Object q;
        Object r;
        Object s;
        /* synthetic */ Object t;
        int v;

        c(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            return se2.C(se2.this, null, this);
        }
    }

    public se2(int i, int i2, jh jhVar) {
        this.q = i;
        this.r = i2;
        this.s = jhVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(a aVar) {
        Object f;
        synchronized (this) {
            if (aVar.n < M()) {
                return;
            }
            Object[] objArr = this.t;
            v11.b(objArr);
            f = te2.f(objArr, aVar.n);
            if (f != aVar) {
                return;
            }
            te2.g(objArr, aVar.n, te2.a);
            B();
            qu2 qu2Var = qu2.a;
        }
    }

    private final void B() {
        Object f;
        if (this.r != 0 || this.x > 1) {
            Object[] objArr = this.t;
            v11.b(objArr);
            while (this.x > 0) {
                f = te2.f(objArr, (M() + R()) - 1);
                if (f != te2.a) {
                    return;
                }
                this.x--;
                te2.g(objArr, M() + R(), null);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|(3:(7:(1:(1:11)(2:41|42))(1:43)|12|13|14|15|(2:16|(3:28|29|(2:31|32)(2:33|27))(4:18|(1:20)|21|(1:23)(2:26|27)))|24)(4:44|45|46|47)|37|38)(5:53|54|55|(1:57)|60)|48|49|15|(3:16|(0)(0)|27)|24))|63|6|(0)(0)|48|49|15|(3:16|(0)(0)|27)|24) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c2, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c3, code lost:
    
        r5 = r8;
        r8 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0092, code lost:
    
        if (((defpackage.pj2) r9).b(r0) == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ java.lang.Object C(defpackage.se2 r8, defpackage.wn0 r9, defpackage.n70 r10) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se2.C(se2, wn0, n70):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        r0 = ((defpackage.v) r9).m;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void D(long r10) {
        /*
            r9 = this;
            int r0 = defpackage.v.e(r9)
            if (r0 == 0) goto L27
            x[] r0 = defpackage.v.f(r9)
            if (r0 == 0) goto L27
            int r1 = r0.length
            r2 = 0
        Le:
            if (r2 >= r1) goto L27
            r3 = r0[r2]
            if (r3 == 0) goto L24
            ue2 r3 = (defpackage.ue2) r3
            long r4 = r3.a
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 < 0) goto L24
            int r6 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r6 >= 0) goto L24
            r3.a = r10
        L24:
            int r2 = r2 + 1
            goto Le
        L27:
            r9.v = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se2.D(long):void");
    }

    private final void G() {
        Object[] objArr = this.t;
        v11.b(objArr);
        te2.g(objArr, M(), null);
        this.w--;
        long M = M() + 1;
        if (this.u < M) {
            this.u = M;
        }
        if (this.v < M) {
            D(M);
        }
    }

    static /* synthetic */ Object H(se2 se2Var, Object obj, n70 n70Var) {
        if (se2Var.l(obj)) {
            return qu2.a;
        }
        Object I = se2Var.I(obj, n70Var);
        return I == w11.c() ? I : qu2.a;
    }

    private final Object I(Object obj, n70 n70Var) {
        Throwable th;
        n70[] K;
        a aVar;
        xi xiVar = new xi(w11.b(n70Var), 1);
        xiVar.D();
        n70[] n70VarArr = w.a;
        synchronized (this) {
            try {
                if (T(obj)) {
                    try {
                        b52.a aVar2 = b52.m;
                        xiVar.i(b52.a(qu2.a));
                        K = K(n70VarArr);
                        aVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        aVar = new a(this, M() + R(), obj, xiVar);
                        J(aVar);
                        this.x++;
                        if (this.r == 0) {
                            n70VarArr = K(n70VarArr);
                        }
                        K = n70VarArr;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    zi.a(xiVar, aVar);
                }
                for (n70 n70Var2 : K) {
                    if (n70Var2 != null) {
                        b52.a aVar3 = b52.m;
                        n70Var2.i(b52.a(qu2.a));
                    }
                }
                Object z = xiVar.z();
                if (z == w11.c()) {
                    la0.c(n70Var);
                }
                return z == w11.c() ? z : qu2.a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(Object obj) {
        int R = R();
        Object[] objArr = this.t;
        if (objArr == null) {
            objArr = S(null, 0, 2);
        } else if (R >= objArr.length) {
            objArr = S(objArr, R, objArr.length * 2);
        }
        te2.g(objArr, M() + R, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0007, code lost:
    
        r1 = ((defpackage.v) r11).m;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.n70[] K(defpackage.n70[] r12) {
        /*
            r11 = this;
            int r0 = r12.length
            int r1 = defpackage.v.e(r11)
            if (r1 == 0) goto L48
            x[] r1 = defpackage.v.f(r11)
            if (r1 == 0) goto L48
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L48
            r4 = r1[r3]
            if (r4 == 0) goto L45
            ue2 r4 = (defpackage.ue2) r4
            n70 r5 = r4.b
            if (r5 != 0) goto L1c
            goto L45
        L1c:
            long r6 = r11.V(r4)
            r8 = 0
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto L45
            int r6 = r12.length
            if (r0 < r6) goto L3a
            int r6 = r12.length
            r7 = 2
            int r6 = r6 * 2
            int r6 = java.lang.Math.max(r7, r6)
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r6)
            java.lang.String r6 = "copyOf(this, newSize)"
            defpackage.v11.d(r12, r6)
        L3a:
            r6 = r12
            n70[] r6 = (defpackage.n70[]) r6
            int r7 = r0 + 1
            r6[r0] = r5
            r0 = 0
            r4.b = r0
            r0 = r7
        L45:
            int r3 = r3 + 1
            goto Lf
        L48:
            n70[] r12 = (defpackage.n70[]) r12
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se2.K(n70[]):n70[]");
    }

    private final long L() {
        return M() + this.w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long M() {
        return Math.min(this.v, this.u);
    }

    private final Object O(long j) {
        Object f;
        Object[] objArr = this.t;
        v11.b(objArr);
        f = te2.f(objArr, j);
        return f instanceof a ? ((a) f).o : f;
    }

    private final long P() {
        return M() + this.w + this.x;
    }

    private final int Q() {
        return (int) ((M() + this.w) - this.u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int R() {
        return this.w + this.x;
    }

    private final Object[] S(Object[] objArr, int i, int i2) {
        Object f;
        if (i2 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i2];
        this.t = objArr2;
        if (objArr != null) {
            long M = M();
            for (int i3 = 0; i3 < i; i3++) {
                long j = i3 + M;
                f = te2.f(objArr, j);
                te2.g(objArr2, j, f);
            }
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean T(Object obj) {
        if (m() == 0) {
            return U(obj);
        }
        if (this.w >= this.r && this.v <= this.u) {
            int i = b.a[this.s.ordinal()];
            if (i == 1) {
                return false;
            }
            if (i == 2) {
                return true;
            }
        }
        J(obj);
        int i2 = this.w + 1;
        this.w = i2;
        if (i2 > this.r) {
            G();
        }
        if (Q() > this.q) {
            X(this.u + 1, this.v, L(), P());
        }
        return true;
    }

    private final boolean U(Object obj) {
        if (this.q == 0) {
            return true;
        }
        J(obj);
        int i = this.w + 1;
        this.w = i;
        if (i > this.q) {
            G();
        }
        this.v = M() + this.w;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long V(ue2 ue2Var) {
        long j = ue2Var.a;
        if (j >= L() && (this.r > 0 || j > M() || this.x == 0)) {
            return -1L;
        }
        return j;
    }

    private final Object W(ue2 ue2Var) {
        Object obj;
        n70[] n70VarArr = w.a;
        synchronized (this) {
            try {
                long V = V(ue2Var);
                if (V < 0) {
                    obj = te2.a;
                } else {
                    long j = ue2Var.a;
                    Object O = O(V);
                    ue2Var.a = V + 1;
                    n70VarArr = Y(j);
                    obj = O;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (n70 n70Var : n70VarArr) {
            if (n70Var != null) {
                b52.a aVar = b52.m;
                n70Var.i(b52.a(qu2.a));
            }
        }
        return obj;
    }

    private final void X(long j, long j2, long j3, long j4) {
        long min = Math.min(j2, j);
        for (long M = M(); M < min; M++) {
            Object[] objArr = this.t;
            v11.b(objArr);
            te2.g(objArr, M, null);
        }
        this.u = j;
        this.v = j2;
        this.w = (int) (j3 - min);
        this.x = (int) (j4 - j3);
    }

    private final Object z(ue2 ue2Var, n70 n70Var) {
        xi xiVar = new xi(w11.b(n70Var), 1);
        xiVar.D();
        synchronized (this) {
            try {
                if (V(ue2Var) < 0) {
                    ue2Var.b = xiVar;
                } else {
                    b52.a aVar = b52.m;
                    xiVar.i(b52.a(qu2.a));
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object z = xiVar.z();
        if (z == w11.c()) {
            la0.c(n70Var);
        }
        return z == w11.c() ? z : qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.v
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public ue2 h() {
        return new ue2();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.v
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public ue2[] i(int i) {
        return new ue2[i];
    }

    protected final Object N() {
        Object f;
        Object[] objArr = this.t;
        v11.b(objArr);
        f = te2.f(objArr, (this.u + Q()) - 1);
        return f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        r5 = ((defpackage.v) r21).m;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.n70[] Y(long r22) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se2.Y(long):n70[]");
    }

    public final long Z() {
        long j = this.u;
        if (j < this.v) {
            this.v = j;
        }
        return j;
    }

    @Override // defpackage.ii1, defpackage.wn0
    public Object a(Object obj, n70 n70Var) {
        return H(this, obj, n70Var);
    }

    @Override // defpackage.re2, defpackage.vn0
    public Object b(wn0 wn0Var, n70 n70Var) {
        return C(this, wn0Var, n70Var);
    }

    @Override // defpackage.ns0
    public vn0 c(z70 z70Var, int i, jh jhVar) {
        return te2.e(this, z70Var, i, jhVar);
    }

    @Override // defpackage.ii1
    public void j() {
        synchronized (this) {
            try {
            } catch (Throwable th) {
                th = th;
            }
            try {
                X(L(), this.v, L(), P());
                qu2 qu2Var = qu2.a;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    @Override // defpackage.ii1
    public boolean l(Object obj) {
        int i;
        boolean z;
        n70[] n70VarArr = w.a;
        synchronized (this) {
            if (T(obj)) {
                n70VarArr = K(n70VarArr);
                z = true;
            } else {
                z = false;
            }
        }
        for (n70 n70Var : n70VarArr) {
            if (n70Var != null) {
                b52.a aVar = b52.m;
                n70Var.i(b52.a(qu2.a));
            }
        }
        return z;
    }
}
