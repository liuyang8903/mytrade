package defpackage;

import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class vp2 extends y implements lo1, nr0, pw0 {
    private final int q;
    private final int r;
    private final th s;
    private Object[] t;
    private long u;
    private long v;
    private int w;
    private int x;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a implements og0 {
        public final vp2 m;
        public long n;
        public final Object o;
        public final s80 p;

        public a(vp2 vp2Var, long j, Object obj, s80 s80Var) {
            this.m = vp2Var;
            this.n = j;
            this.o = obj;
            this.p = s80Var;
        }

        @Override // defpackage.og0
        public void f() {
            this.m.A(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[th.values().length];
            try {
                iArr[th.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[th.o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[th.n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends u80 {
        Object m;
        Object n;
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        c(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return vp2.C(vp2.this, null, this);
        }
    }

    public vp2(int i, int i2, th thVar) {
        this.q = i;
        this.r = i2;
        this.s = thVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(a aVar) {
        Object f;
        synchronized (this) {
            if (aVar.n < M()) {
                return;
            }
            Object[] objArr = this.t;
            k61.b(objArr);
            f = wp2.f(objArr, aVar.n);
            if (f != aVar) {
                return;
            }
            wp2.g(objArr, aVar.n, wp2.a);
            B();
            b83 b83Var = b83.a;
        }
    }

    private final void B() {
        Object f;
        if (this.r != 0 || this.x > 1) {
            Object[] objArr = this.t;
            k61.b(objArr);
            while (this.x > 0) {
                f = wp2.f(objArr, (M() + R()) - 1);
                if (f != wp2.a) {
                    return;
                }
                this.x--;
                wp2.g(objArr, M() + R(), null);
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
    
        if (((defpackage.ov2) r9).b(r0) == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ java.lang.Object C(defpackage.vp2 r8, defpackage.or0 r9, defpackage.s80 r10) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp2.C(vp2, or0, s80):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        r0 = ((defpackage.y) r8).m;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void D(long r9) {
        /*
            r8 = this;
            int r0 = defpackage.y.f(r8)
            if (r0 == 0) goto L27
            a0[] r0 = defpackage.y.h(r8)
            if (r0 == 0) goto L27
            int r1 = r0.length
            r2 = 0
        Le:
            if (r2 >= r1) goto L27
            r3 = r0[r2]
            if (r3 == 0) goto L24
            xp2 r3 = (defpackage.xp2) r3
            long r4 = r3.a
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 < 0) goto L24
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 >= 0) goto L24
            r3.a = r9
        L24:
            int r2 = r2 + 1
            goto Le
        L27:
            r8.v = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp2.D(long):void");
    }

    private final void G() {
        Object[] objArr = this.t;
        k61.b(objArr);
        wp2.g(objArr, M(), null);
        this.w--;
        long M = M() + 1;
        if (this.u < M) {
            this.u = M;
        }
        if (this.v < M) {
            D(M);
        }
    }

    static /* synthetic */ Object H(vp2 vp2Var, Object obj, s80 s80Var) {
        if (vp2Var.g(obj)) {
            return b83.a;
        }
        Object I = vp2Var.I(obj, s80Var);
        return I == l61.e() ? I : b83.a;
    }

    private final Object I(Object obj, s80 s80Var) {
        Throwable th;
        s80[] K;
        a aVar;
        oj ojVar = new oj(l61.c(s80Var), 1);
        ojVar.E();
        s80[] s80VarArr = z.a;
        synchronized (this) {
            try {
                if (T(obj)) {
                    try {
                        we2.a aVar2 = we2.n;
                        ojVar.resumeWith(we2.b(b83.a));
                        K = K(s80VarArr);
                        aVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        aVar = new a(this, M() + R(), obj, ojVar);
                        J(aVar);
                        this.x++;
                        if (this.r == 0) {
                            s80VarArr = K(s80VarArr);
                        }
                        K = s80VarArr;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    qj.a(ojVar, aVar);
                }
                for (s80 s80Var2 : K) {
                    if (s80Var2 != null) {
                        we2.a aVar3 = we2.n;
                        s80Var2.resumeWith(we2.b(b83.a));
                    }
                }
                Object x = ojVar.x();
                if (x == l61.e()) {
                    jc0.c(s80Var);
                }
                return x == l61.e() ? x : b83.a;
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
        wp2.g(objArr, M() + R, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0007, code lost:
    
        r1 = ((defpackage.y) r10).m;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.s80[] K(defpackage.s80[] r11) {
        /*
            r10 = this;
            int r0 = r11.length
            int r1 = defpackage.y.f(r10)
            if (r1 == 0) goto L47
            a0[] r1 = defpackage.y.h(r10)
            if (r1 == 0) goto L47
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L47
            r4 = r1[r3]
            if (r4 == 0) goto L44
            xp2 r4 = (defpackage.xp2) r4
            s80 r5 = r4.b
            if (r5 != 0) goto L1c
            goto L44
        L1c:
            long r6 = r10.V(r4)
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 < 0) goto L44
            int r6 = r11.length
            if (r0 < r6) goto L39
            int r6 = r11.length
            r7 = 2
            int r6 = r6 * r7
            int r6 = java.lang.Math.max(r7, r6)
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r6)
            java.lang.String r6 = "copyOf(...)"
            defpackage.k61.d(r11, r6)
        L39:
            r6 = r11
            s80[] r6 = (defpackage.s80[]) r6
            int r7 = r0 + 1
            r6[r0] = r5
            r0 = 0
            r4.b = r0
            r0 = r7
        L44:
            int r3 = r3 + 1
            goto Lf
        L47:
            s80[] r11 = (defpackage.s80[]) r11
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp2.K(s80[]):s80[]");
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
        k61.b(objArr);
        f = wp2.f(objArr, j);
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
                f = wp2.f(objArr, j);
                wp2.g(objArr2, j, f);
            }
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean T(Object obj) {
        if (n() == 0) {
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
            if (i != 3) {
                throw new yv1();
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
    public final long V(xp2 xp2Var) {
        long j = xp2Var.a;
        if (j >= L() && (this.r > 0 || j > M() || this.x == 0)) {
            return -1L;
        }
        return j;
    }

    private final Object W(xp2 xp2Var) {
        Object obj;
        s80[] s80VarArr = z.a;
        synchronized (this) {
            try {
                long V = V(xp2Var);
                if (V < 0) {
                    obj = wp2.a;
                } else {
                    long j = xp2Var.a;
                    Object O = O(V);
                    xp2Var.a = V + 1;
                    s80VarArr = Y(j);
                    obj = O;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (s80 s80Var : s80VarArr) {
            if (s80Var != null) {
                we2.a aVar = we2.n;
                s80Var.resumeWith(we2.b(b83.a));
            }
        }
        return obj;
    }

    private final void X(long j, long j2, long j3, long j4) {
        long min = Math.min(j2, j);
        for (long M = M(); M < min; M++) {
            Object[] objArr = this.t;
            k61.b(objArr);
            wp2.g(objArr, M, null);
        }
        this.u = j;
        this.v = j2;
        this.w = (int) (j3 - min);
        this.x = (int) (j4 - j3);
    }

    private final Object z(xp2 xp2Var, s80 s80Var) {
        oj ojVar = new oj(l61.c(s80Var), 1);
        ojVar.E();
        synchronized (this) {
            try {
                if (V(xp2Var) < 0) {
                    xp2Var.b = ojVar;
                } else {
                    we2.a aVar = we2.n;
                    ojVar.resumeWith(we2.b(b83.a));
                }
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object x = ojVar.x();
        if (x == l61.e()) {
            jc0.c(s80Var);
        }
        return x == l61.e() ? x : b83.a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.y
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public xp2 k() {
        return new xp2();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.y
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public xp2[] l(int i) {
        return new xp2[i];
    }

    protected final Object N() {
        Object f;
        Object[] objArr = this.t;
        k61.b(objArr);
        f = wp2.f(objArr, (this.u + Q()) - 1);
        return f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        r5 = ((defpackage.y) r21).m;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.s80[] Y(long r22) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp2.Y(long):s80[]");
    }

    public final long Z() {
        long j = this.u;
        if (j < this.v) {
            this.v = j;
        }
        return j;
    }

    @Override // defpackage.lo1, defpackage.or0
    public Object a(Object obj, s80 s80Var) {
        return H(this, obj, s80Var);
    }

    @Override // defpackage.up2, defpackage.nr0
    public Object b(or0 or0Var, s80 s80Var) {
        return C(this, or0Var, s80Var);
    }

    @Override // defpackage.pw0
    public nr0 d(f90 f90Var, int i, th thVar) {
        return wp2.e(this, f90Var, i, thVar);
    }

    @Override // defpackage.lo1
    public void e() {
        synchronized (this) {
            try {
            } catch (Throwable th) {
                th = th;
            }
            try {
                X(L(), this.v, L(), P());
                b83 b83Var = b83.a;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    @Override // defpackage.lo1
    public boolean g(Object obj) {
        int i;
        boolean z;
        s80[] s80VarArr = z.a;
        synchronized (this) {
            if (T(obj)) {
                s80VarArr = K(s80VarArr);
                z = true;
            } else {
                z = false;
            }
        }
        for (s80 s80Var : s80VarArr) {
            if (s80Var != null) {
                we2.a aVar = we2.n;
                s80Var.resumeWith(we2.b(b83.a));
            }
        }
        return z;
    }
}
