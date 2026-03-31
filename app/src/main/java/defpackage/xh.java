package defpackage;

import defpackage.we2;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class xh implements ek {
    private static final /* synthetic */ AtomicLongFieldUpdater p = AtomicLongFieldUpdater.newUpdater(xh.class, "sendersAndCloseStatus$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater q = AtomicLongFieldUpdater.newUpdater(xh.class, "receivers$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(xh.class, "bufferEnd$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater s = AtomicLongFieldUpdater.newUpdater(xh.class, "completedExpandBuffersAndPauseFlag$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater t = AtomicReferenceFieldUpdater.newUpdater(xh.class, Object.class, "sendSegment$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater u = AtomicReferenceFieldUpdater.newUpdater(xh.class, Object.class, "receiveSegment$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater v = AtomicReferenceFieldUpdater.newUpdater(xh.class, Object.class, "bufferEndSegment$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater w = AtomicReferenceFieldUpdater.newUpdater(xh.class, Object.class, "_closeCause$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater x = AtomicReferenceFieldUpdater.newUpdater(xh.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private final int m;
    public final nv0 n;
    private final dw0 o;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private final class a implements ok, nd3 {
        private Object m;
        private oj n;

        public a() {
            sw2 sw2Var;
            sw2Var = yh.p;
            this.m = sw2Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x00a4, code lost:
        
            if (r12 != null) goto L39;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final java.lang.Object f(defpackage.tk r10, int r11, long r12, defpackage.s80 r14) {
            /*
                r9 = this;
                xh r0 = defpackage.xh.this
                s80 r1 = defpackage.l61.c(r14)
                oj r6 = defpackage.qj.b(r1)
                d(r9, r6)     // Catch: java.lang.Throwable -> Ld6
                r5 = r9
                r1 = r10
                r2 = r11
                r3 = r12
                java.lang.Object r10 = defpackage.xh.G(r0, r1, r2, r3, r5)     // Catch: java.lang.Throwable -> L20
                sw2 r11 = defpackage.yh.r()     // Catch: java.lang.Throwable -> L20
                if (r10 != r11) goto L24
                defpackage.xh.D(r0, r9, r1, r2)     // Catch: java.lang.Throwable -> L20
                goto Lc8
            L20:
                r0 = move-exception
            L21:
                r10 = r0
                goto Lda
            L24:
                sw2 r11 = defpackage.yh.h()     // Catch: java.lang.Throwable -> L20
                r12 = 1
                r13 = 0
                if (r10 != r11) goto Lb3
                long r10 = r0.n0()     // Catch: java.lang.Throwable -> L20
                int r10 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
                if (r10 >= 0) goto L37
                r1.c()     // Catch: java.lang.Throwable -> L20
            L37:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = defpackage.xh.q()     // Catch: java.lang.Throwable -> L20
                java.lang.Object r10 = r10.get(r0)     // Catch: java.lang.Throwable -> L20
                tk r10 = (defpackage.tk) r10     // Catch: java.lang.Throwable -> L20
            L41:
                boolean r11 = r0.v0()     // Catch: java.lang.Throwable -> L20
                if (r11 == 0) goto L4c
                c(r9)     // Catch: java.lang.Throwable -> L20
                goto Lc8
            L4c:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r11 = defpackage.xh.t()     // Catch: java.lang.Throwable -> L20
                long r3 = r11.getAndIncrement(r0)     // Catch: java.lang.Throwable -> L20
                int r11 = defpackage.yh.b     // Catch: java.lang.Throwable -> L20
                long r1 = (long) r11     // Catch: java.lang.Throwable -> L20
                long r1 = r3 / r1
                long r7 = (long) r11     // Catch: java.lang.Throwable -> L20
                long r7 = r3 % r7
                int r11 = (int) r7     // Catch: java.lang.Throwable -> L20
                long r7 = r10.c     // Catch: java.lang.Throwable -> L20
                int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
                if (r7 == 0) goto L6c
                tk r1 = defpackage.xh.l(r0, r1, r10)     // Catch: java.lang.Throwable -> L20
                if (r1 != 0) goto L6a
                goto L41
            L6a:
                r2 = r11
                goto L6e
            L6c:
                r1 = r10
                goto L6a
            L6e:
                java.lang.Object r10 = defpackage.xh.G(r0, r1, r2, r3, r5)     // Catch: java.lang.Throwable -> L20
                sw2 r11 = defpackage.yh.r()     // Catch: java.lang.Throwable -> L20
                if (r10 != r11) goto L7c
                defpackage.xh.D(r0, r9, r1, r2)     // Catch: java.lang.Throwable -> L20
                goto Lc8
            L7c:
                sw2 r11 = defpackage.yh.h()     // Catch: java.lang.Throwable -> L20
                if (r10 != r11) goto L8f
                long r10 = r0.n0()     // Catch: java.lang.Throwable -> L20
                int r10 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
                if (r10 >= 0) goto L8d
                r1.c()     // Catch: java.lang.Throwable -> L20
            L8d:
                r10 = r1
                goto L41
            L8f:
                sw2 r11 = defpackage.yh.s()     // Catch: java.lang.Throwable -> L20
                if (r10 == r11) goto Lab
                r1.c()     // Catch: java.lang.Throwable -> L20
                e(r9, r10)     // Catch: java.lang.Throwable -> L20
                d(r9, r13)     // Catch: java.lang.Throwable -> L20
                java.lang.Boolean r11 = defpackage.qg.a(r12)     // Catch: java.lang.Throwable -> L20
                nv0 r12 = r0.n     // Catch: java.lang.Throwable -> L20
                if (r12 == 0) goto Lc5
            La6:
                dw0 r13 = defpackage.xh.i(r0, r12, r10)     // Catch: java.lang.Throwable -> L20
                goto Lc5
            Lab:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L20
                java.lang.String r11 = "unexpected"
                r10.<init>(r11)     // Catch: java.lang.Throwable -> L20
                throw r10     // Catch: java.lang.Throwable -> L20
            Lb3:
                r1.c()     // Catch: java.lang.Throwable -> L20
                e(r9, r10)     // Catch: java.lang.Throwable -> L20
                d(r9, r13)     // Catch: java.lang.Throwable -> L20
                java.lang.Boolean r11 = defpackage.qg.a(r12)     // Catch: java.lang.Throwable -> L20
                nv0 r12 = r0.n     // Catch: java.lang.Throwable -> L20
                if (r12 == 0) goto Lc5
                goto La6
            Lc5:
                r6.n(r11, r13)     // Catch: java.lang.Throwable -> L20
            Lc8:
                java.lang.Object r10 = r6.x()
                java.lang.Object r11 = defpackage.l61.e()
                if (r10 != r11) goto Ld5
                defpackage.jc0.c(r14)
            Ld5:
                return r10
            Ld6:
                r0 = move-exception
                r5 = r9
                goto L21
            Lda:
                r6.N()
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: xh.a.f(tk, int, long, s80):java.lang.Object");
        }

        private final boolean g() {
            this.m = yh.z();
            Throwable d0 = xh.this.d0();
            if (d0 == null) {
                return false;
            }
            throw ns2.a(d0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            oj ojVar = this.n;
            k61.b(ojVar);
            this.n = null;
            this.m = yh.z();
            Throwable d0 = xh.this.d0();
            if (d0 == null) {
                we2.a aVar = we2.n;
                ojVar.resumeWith(we2.b(Boolean.FALSE));
            } else {
                we2.a aVar2 = we2.n;
                ojVar.resumeWith(we2.b(bf2.a(d0)));
            }
        }

        @Override // defpackage.nd3
        public void a(ql2 ql2Var, int i) {
            oj ojVar = this.n;
            if (ojVar != null) {
                ojVar.a(ql2Var, i);
            }
        }

        @Override // defpackage.ok
        public Object b(s80 s80Var) {
            sw2 sw2Var;
            tk tkVar;
            sw2 sw2Var2;
            sw2 sw2Var3;
            sw2 sw2Var4;
            Object obj = this.m;
            sw2Var = yh.p;
            boolean z = true;
            if (obj == sw2Var || this.m == yh.z()) {
                xh xhVar = xh.this;
                tk tkVar2 = (tk) xh.h0().get(xhVar);
                while (!xhVar.v0()) {
                    long andIncrement = xh.i0().getAndIncrement(xhVar);
                    int i = yh.b;
                    long j = andIncrement / i;
                    int i2 = (int) (andIncrement % i);
                    if (tkVar2.c != j) {
                        tkVar = xhVar.Y(j, tkVar2);
                        if (tkVar == null) {
                            continue;
                        }
                    } else {
                        tkVar = tkVar2;
                    }
                    Object i1 = xhVar.i1(tkVar, i2, andIncrement, null);
                    sw2Var2 = yh.m;
                    if (i1 == sw2Var2) {
                        throw new IllegalStateException("unreachable");
                    }
                    sw2Var3 = yh.o;
                    if (i1 != sw2Var3) {
                        sw2Var4 = yh.n;
                        if (i1 == sw2Var4) {
                            return f(tkVar, i2, andIncrement, s80Var);
                        }
                        tkVar.c();
                        this.m = i1;
                        return qg.a(z);
                    }
                    if (andIncrement < xhVar.n0()) {
                        tkVar.c();
                    }
                    tkVar2 = tkVar;
                }
                z = g();
            }
            return qg.a(z);
        }

        public final boolean i(Object obj) {
            boolean B;
            oj ojVar = this.n;
            k61.b(ojVar);
            this.n = null;
            this.m = obj;
            Boolean bool = Boolean.TRUE;
            xh xhVar = xh.this;
            nv0 nv0Var = xhVar.n;
            B = yh.B(ojVar, bool, nv0Var != null ? xhVar.I(nv0Var, obj) : null);
            return B;
        }

        public final void j() {
            oj ojVar = this.n;
            k61.b(ojVar);
            this.n = null;
            this.m = yh.z();
            Throwable d0 = xh.this.d0();
            if (d0 == null) {
                we2.a aVar = we2.n;
                ojVar.resumeWith(we2.b(Boolean.FALSE));
            } else {
                we2.a aVar2 = we2.n;
                ojVar.resumeWith(we2.b(bf2.a(d0)));
            }
        }

        @Override // defpackage.ok
        public Object next() {
            sw2 sw2Var;
            sw2 sw2Var2;
            Object obj = this.m;
            sw2Var = yh.p;
            if (obj == sw2Var) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            sw2Var2 = yh.p;
            this.m = sw2Var2;
            if (obj != yh.z()) {
                return obj;
            }
            throw ns2.a(xh.this.g0());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class b extends ow0 implements dw0 {
        b(Object obj) {
            super(3, obj, xh.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // defpackage.dw0
        public /* bridge */ /* synthetic */ Object b(Object obj, Object obj2, Object obj3) {
            k((Throwable) obj, obj2, (f90) obj3);
            return b83.a;
        }

        public final void k(Throwable th, Object obj, f90 f90Var) {
            ((xh) this.n).G0(th, obj, f90Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class c extends ow0 implements dw0 {
        c(Object obj) {
            super(3, obj, xh.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // defpackage.dw0
        public /* bridge */ /* synthetic */ Object b(Object obj, Object obj2, Object obj3) {
            k((Throwable) obj, ((rk) obj2).k(), (f90) obj3);
            return b83.a;
        }

        public final void k(Throwable th, Object obj, f90 f90Var) {
            ((xh) this.n).F0(th, obj, f90Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends u80 {
        /* synthetic */ Object m;
        int o;

        d(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= Integer.MIN_VALUE;
            Object T0 = xh.T0(xh.this, this);
            return T0 == l61.e() ? T0 : rk.b(T0);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class e extends u80 {
        Object m;
        Object n;
        int o;
        long p;
        /* synthetic */ Object q;
        int s;

        e(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            Object U0 = xh.this.U0(null, 0, 0L, this);
            return U0 == l61.e() ? U0 : rk.b(U0);
        }
    }

    public xh(int i, nv0 nv0Var) {
        long A;
        sw2 sw2Var;
        this.m = i;
        this.n = nv0Var;
        if (i < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i + ", should be >=0").toString());
        }
        A = yh.A(i);
        this.bufferEnd$volatile = A;
        this.completedExpandBuffersAndPauseFlag$volatile = b0();
        tk tkVar = new tk(0L, null, this, 3);
        this.sendSegment$volatile = tkVar;
        this.receiveSegment$volatile = tkVar;
        if (z0()) {
            tkVar = yh.a;
            k61.c(tkVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = tkVar;
        this.o = nv0Var != null ? new dw0() { // from class: uh
            @Override // defpackage.dw0
            public final Object b(Object obj, Object obj2, Object obj3) {
                dw0 O0;
                xh xhVar = xh.this;
                he3.a(obj);
                O0 = xh.O0(xhVar, null, obj2, obj3);
                return O0;
            }
        } : null;
        sw2Var = yh.s;
        this._closeCause$volatile = sw2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        r8 = (defpackage.tk) r8.h();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final long A0(defpackage.tk r8) {
        /*
            r7 = this;
        L0:
            int r0 = defpackage.yh.b
            int r0 = r0 + (-1)
        L4:
            r1 = -1
            r3 = -1
            if (r3 >= r0) goto L3c
            long r3 = r8.c
            int r5 = defpackage.yh.b
            long r5 = (long) r5
            long r3 = r3 * r5
            long r5 = (long) r0
            long r3 = r3 + r5
            long r5 = r7.j0()
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 >= 0) goto L1a
            return r1
        L1a:
            java.lang.Object r1 = r8.B(r0)
            if (r1 == 0) goto L2c
            sw2 r2 = defpackage.yh.k()
            if (r1 != r2) goto L27
            goto L2c
        L27:
            sw2 r2 = defpackage.yh.d
            if (r1 != r2) goto L39
            return r3
        L2c:
            sw2 r2 = defpackage.yh.z()
            boolean r1 = r8.v(r0, r1, r2)
            if (r1 == 0) goto L1a
            r8.t()
        L39:
            int r0 = r0 + (-1)
            goto L4
        L3c:
            p50 r8 = r8.h()
            tk r8 = (defpackage.tk) r8
            if (r8 != 0) goto L0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh.A0(tk):long");
    }

    private final void B0() {
        long j;
        long w2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p;
        do {
            j = atomicLongFieldUpdater.get(this);
            if (((int) (j >> 60)) != 0) {
                return;
            } else {
                w2 = yh.w(1152921504606846975L & j, 1);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, w2));
    }

    private final void C0() {
        long j;
        long w2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p;
        do {
            j = atomicLongFieldUpdater.get(this);
            w2 = yh.w(1152921504606846975L & j, 3);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, w2));
    }

    private final void D0() {
        long j;
        long w2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p;
        do {
            j = atomicLongFieldUpdater.get(this);
            int i = (int) (j >> 60);
            if (i == 0) {
                w2 = yh.w(1152921504606846975L & j, 2);
            } else if (i != 1) {
                return;
            } else {
                w2 = yh.w(1152921504606846975L & j, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, w2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void E0(long r5, defpackage.tk r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            p50 r0 = r7.f()
            tk r0 = (defpackage.tk) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.k()
            if (r5 == 0) goto L22
            p50 r5 = r7.f()
            tk r5 = (defpackage.tk) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = c0()
        L26:
            java.lang.Object r6 = r5.get(r4)
            ql2 r6 = (defpackage.ql2) r6
            long r0 = r6.c
            long r2 = r7.c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L35
            return
        L35:
            boolean r0 = r7.u()
            if (r0 != 0) goto L3c
            goto L11
        L3c:
            boolean r0 = defpackage.x.a(r5, r4, r6, r7)
            if (r0 == 0) goto L4c
            boolean r5 = r6.p()
            if (r5 == 0) goto L4b
            r6.n()
        L4b:
            return
        L4c:
            boolean r6 = r7.p()
            if (r6 == 0) goto L26
            r7.n()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh.E0(long, tk):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F0(Throwable th, Object obj, f90 f90Var) {
        nv0 nv0Var = this.n;
        k61.b(nv0Var);
        Object f = rk.f(obj);
        k61.b(f);
        az1.a(nv0Var, f, f90Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G0(Throwable th, Object obj, f90 f90Var) {
        nv0 nv0Var = this.n;
        k61.b(nv0Var);
        az1.a(nv0Var, obj, f90Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dw0 I(final nv0 nv0Var, final Object obj) {
        return new dw0() { // from class: vh
            @Override // defpackage.dw0
            public final Object b(Object obj2, Object obj3, Object obj4) {
                b83 K;
                K = xh.K(nv0.this, obj, (Throwable) obj2, obj3, (f90) obj4);
                return K;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I0(mj mjVar) {
        we2.a aVar = we2.n;
        mjVar.resumeWith(we2.b(rk.b(rk.b.a(d0()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a91 J(nv0 nv0Var) {
        return new b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J0(mj mjVar) {
        we2.a aVar = we2.n;
        mjVar.resumeWith(we2.b(bf2.a(g0())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 K(nv0 nv0Var, Object obj, Throwable th, Object obj2, f90 f90Var) {
        az1.a(nv0Var, obj, f90Var);
        return b83.a;
    }

    private final Object K0(Object obj, s80 s80Var) {
        p73 c2;
        oj ojVar = new oj(l61.c(s80Var), 1);
        ojVar.E();
        nv0 nv0Var = this.n;
        if (nv0Var == null || (c2 = az1.c(nv0Var, obj, null, 2, null)) == null) {
            Throwable k0 = k0();
            we2.a aVar = we2.n;
            ojVar.resumeWith(we2.b(bf2.a(k0)));
        } else {
            nm0.a(c2, k0());
            we2.a aVar2 = we2.n;
            ojVar.resumeWith(we2.b(bf2.a(c2)));
        }
        Object x2 = ojVar.x();
        if (x2 == l61.e()) {
            jc0.c(s80Var);
        }
        return x2 == l61.e() ? x2 : b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a91 L(nv0 nv0Var) {
        return new c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L0(Object obj, mj mjVar) {
        nv0 nv0Var = this.n;
        if (nv0Var != null) {
            az1.a(nv0Var, obj, mjVar.getContext());
        }
        Throwable k0 = k0();
        we2.a aVar = we2.n;
        mjVar.resumeWith(we2.b(bf2.a(k0)));
    }

    private final boolean M(long j) {
        return j < b0() || j < j0() + ((long) this.m);
    }

    private final void O(tk tkVar, long j) {
        sw2 sw2Var;
        Object b2 = e51.b(null, 1, null);
        loop0: while (tkVar != null) {
            for (int i = yh.b - 1; -1 < i; i--) {
                if ((tkVar.c * yh.b) + i < j) {
                    break loop0;
                }
                while (true) {
                    Object B = tkVar.B(i);
                    if (B != null) {
                        sw2Var = yh.e;
                        if (B != sw2Var) {
                            if (!(B instanceof od3)) {
                                if (!(B instanceof nd3)) {
                                    break;
                                }
                                if (tkVar.v(i, B, yh.z())) {
                                    b2 = e51.c(b2, B);
                                    tkVar.C(i, true);
                                    break;
                                }
                            } else {
                                if (tkVar.v(i, B, yh.z())) {
                                    b2 = e51.c(b2, ((od3) B).a);
                                    tkVar.C(i, true);
                                    break;
                                }
                            }
                        }
                    }
                    if (tkVar.v(i, B, yh.z())) {
                        tkVar.t();
                        break;
                    }
                }
            }
            tkVar = (tk) tkVar.h();
        }
        if (b2 != null) {
            if (!(b2 instanceof ArrayList)) {
                X0((nd3) b2);
                return;
            }
            k61.c(b2, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) b2;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                X0((nd3) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dw0 O0(final xh xhVar, final sl2 sl2Var, Object obj, final Object obj2) {
        return new dw0(obj2, xhVar, sl2Var) { // from class: wh
            public final /* synthetic */ Object m;
            public final /* synthetic */ xh n;

            @Override // defpackage.dw0
            public final Object b(Object obj3, Object obj4, Object obj5) {
                b83 P0;
                P0 = xh.P0(this.m, this.n, null, (Throwable) obj3, obj4, (f90) obj5);
                return P0;
            }
        };
    }

    private final tk P() {
        Object obj = v.get(this);
        tk tkVar = (tk) t.get(this);
        if (tkVar.c > ((tk) obj).c) {
            obj = tkVar;
        }
        tk tkVar2 = (tk) u.get(this);
        if (tkVar2.c > ((tk) obj).c) {
            obj = tkVar2;
        }
        return (tk) o50.b((p50) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 P0(Object obj, xh xhVar, sl2 sl2Var, Throwable th, Object obj2, f90 f90Var) {
        if (obj != yh.z()) {
            az1.a(xhVar.n, obj, sl2Var.getContext());
        }
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0(nd3 nd3Var, tk tkVar, int i) {
        N0();
        nd3Var.a(tkVar, i);
    }

    private final void R(long j) {
        W0(T(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R0(nd3 nd3Var, tk tkVar, int i) {
        nd3Var.a(tkVar, i + yh.b);
    }

    static /* synthetic */ Object S0(xh xhVar, s80 s80Var) {
        tk tkVar;
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3;
        tk tkVar2 = (tk) h0().get(xhVar);
        while (!xhVar.v0()) {
            long andIncrement = i0().getAndIncrement(xhVar);
            int i = yh.b;
            long j = andIncrement / i;
            int i2 = (int) (andIncrement % i);
            if (tkVar2.c != j) {
                tk Y = xhVar.Y(j, tkVar2);
                if (Y == null) {
                    continue;
                } else {
                    tkVar = Y;
                }
            } else {
                tkVar = tkVar2;
            }
            xh xhVar2 = xhVar;
            Object i1 = xhVar2.i1(tkVar, i2, andIncrement, null);
            sw2Var = yh.m;
            if (i1 == sw2Var) {
                throw new IllegalStateException("unexpected");
            }
            sw2Var2 = yh.o;
            if (i1 != sw2Var2) {
                sw2Var3 = yh.n;
                if (i1 == sw2Var3) {
                    return xhVar2.V0(tkVar, i2, andIncrement, s80Var);
                }
                tkVar.c();
                return i1;
            }
            if (andIncrement < xhVar2.n0()) {
                tkVar.c();
            }
            xhVar = xhVar2;
            tkVar2 = tkVar;
        }
        throw ns2.a(xhVar.g0());
    }

    private final tk T(long j) {
        tk P = P();
        if (y0()) {
            long A0 = A0(P);
            if (A0 != -1) {
                V(A0);
            }
        }
        O(P, j);
        return P;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ java.lang.Object T0(defpackage.xh r13, defpackage.s80 r14) {
        /*
            boolean r0 = r14 instanceof xh.d
            if (r0 == 0) goto L14
            r0 = r14
            xh$d r0 = (xh.d) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.o = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            xh$d r0 = new xh$d
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.m
            java.lang.Object r0 = defpackage.l61.e()
            int r1 = r6.o
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            defpackage.bf2.b(r14)
            rk r14 = (defpackage.rk) r14
            java.lang.Object r13 = r14.k()
            return r13
        L31:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L39:
            defpackage.bf2.b(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = q()
            java.lang.Object r14 = r14.get(r13)
            tk r14 = (defpackage.tk) r14
        L46:
            boolean r1 = r13.v0()
            if (r1 == 0) goto L57
            rk$b r14 = defpackage.rk.b
            java.lang.Throwable r13 = r13.d0()
            java.lang.Object r13 = r14.a(r13)
            return r13
        L57:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = t()
            long r4 = r1.getAndIncrement(r13)
            int r1 = defpackage.yh.b
            long r7 = (long) r1
            long r7 = r4 / r7
            long r9 = (long) r1
            long r9 = r4 % r9
            int r3 = (int) r9
            long r9 = r14.c
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L77
            tk r1 = l(r13, r7, r14)
            if (r1 != 0) goto L75
            goto L46
        L75:
            r8 = r1
            goto L78
        L77:
            r8 = r14
        L78:
            r12 = 0
            r7 = r13
            r9 = r3
            r10 = r4
            java.lang.Object r13 = G(r7, r8, r9, r10, r12)
            r1 = r7
            sw2 r14 = defpackage.yh.r()
            if (r13 == r14) goto Lb6
            sw2 r14 = defpackage.yh.h()
            if (r13 != r14) goto L9b
            long r13 = r1.n0()
            int r13 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r13 >= 0) goto L98
            r8.c()
        L98:
            r13 = r1
            r14 = r8
            goto L46
        L9b:
            sw2 r14 = defpackage.yh.s()
            if (r13 != r14) goto Lac
            r6.o = r2
            r2 = r8
            java.lang.Object r13 = r1.U0(r2, r3, r4, r6)
            if (r13 != r0) goto Lab
            return r0
        Lab:
            return r13
        Lac:
            r8.c()
            rk$b r14 = defpackage.rk.b
            java.lang.Object r13 = r14.c(r13)
            return r13
        Lb6:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh.T0(xh, s80):java.lang.Object");
    }

    private final void U() {
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object U0(defpackage.tk r11, int r12, long r13, defpackage.s80 r15) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh.U0(tk, int, long, s80):java.lang.Object");
    }

    private final Object V0(tk tkVar, int i, long j, s80 s80Var) {
        sw2 sw2Var;
        sw2 sw2Var2;
        tk tkVar2;
        sw2 sw2Var3;
        sw2 sw2Var4;
        sw2 sw2Var5;
        oj b2 = qj.b(l61.c(s80Var));
        try {
            Object i1 = i1(tkVar, i, j, b2);
            sw2Var = yh.m;
            if (i1 == sw2Var) {
                Q0(b2, tkVar, i);
            } else {
                sw2Var2 = yh.o;
                a91 a91Var = null;
                a91Var = null;
                if (i1 == sw2Var2) {
                    if (j < n0()) {
                        tkVar.c();
                    }
                    tk tkVar3 = (tk) h0().get(this);
                    while (true) {
                        if (v0()) {
                            J0(b2);
                            break;
                        }
                        long andIncrement = i0().getAndIncrement(this);
                        int i2 = yh.b;
                        long j2 = andIncrement / i2;
                        int i3 = (int) (andIncrement % i2);
                        if (tkVar3.c != j2) {
                            tk Y = Y(j2, tkVar3);
                            if (Y != null) {
                                tkVar2 = Y;
                            }
                        } else {
                            tkVar2 = tkVar3;
                        }
                        i1 = i1(tkVar2, i3, andIncrement, b2);
                        tk tkVar4 = tkVar2;
                        sw2Var3 = yh.m;
                        if (i1 == sw2Var3) {
                            oj ojVar = dy1.a(b2) ? b2 : null;
                            if (ojVar != null) {
                                Q0(ojVar, tkVar4, i3);
                            }
                        } else {
                            sw2Var4 = yh.o;
                            if (i1 == sw2Var4) {
                                if (andIncrement < n0()) {
                                    tkVar4.c();
                                }
                                tkVar3 = tkVar4;
                            } else {
                                sw2Var5 = yh.n;
                                if (i1 == sw2Var5) {
                                    throw new IllegalStateException("unexpected");
                                }
                                tkVar4.c();
                                nv0 nv0Var = this.n;
                                if (nv0Var != null) {
                                    a91Var = J(nv0Var);
                                }
                            }
                        }
                    }
                } else {
                    tkVar.c();
                    nv0 nv0Var2 = this.n;
                    if (nv0Var2 != null) {
                        a91Var = J(nv0Var2);
                    }
                }
                b2.n(i1, (dw0) a91Var);
            }
            Object x2 = b2.x();
            if (x2 == l61.e()) {
                jc0.c(s80Var);
            }
            return x2;
        } catch (Throwable th) {
            b2.N();
            throw th;
        }
    }

    private final void W() {
        if (z0()) {
            return;
        }
        tk tkVar = (tk) v.get(this);
        while (true) {
            long andIncrement = r.getAndIncrement(this);
            int i = yh.b;
            long j = andIncrement / i;
            if (n0() <= andIncrement) {
                if (tkVar.c < j && tkVar.f() != null) {
                    E0(j, tkVar);
                }
                r0(this, 0L, 1, null);
                return;
            }
            if (tkVar.c != j) {
                tk X = X(j, tkVar, andIncrement);
                if (X == null) {
                    continue;
                } else {
                    tkVar = X;
                }
            }
            if (g1(tkVar, (int) (andIncrement % i), andIncrement)) {
                r0(this, 0L, 1, null);
                return;
            }
            r0(this, 0L, 1, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x00b3, code lost:
    
        r12 = (defpackage.tk) r12.h();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void W0(defpackage.tk r12) {
        /*
            r11 = this;
            nv0 r0 = r11.n
            r1 = 0
            r2 = 1
            java.lang.Object r3 = defpackage.e51.b(r1, r2, r1)
        L8:
            int r4 = defpackage.yh.b
            int r4 = r4 - r2
        Lb:
            r5 = -1
            if (r5 >= r4) goto Lb3
            long r6 = r12.c
            int r8 = defpackage.yh.b
            long r8 = (long) r8
            long r6 = r6 * r8
            long r8 = (long) r4
            long r6 = r6 + r8
        L16:
            java.lang.Object r8 = r12.B(r4)
            sw2 r9 = defpackage.yh.f()
            if (r8 == r9) goto Lbb
            sw2 r9 = defpackage.yh.d
            if (r8 != r9) goto L48
            long r9 = r11.j0()
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 < 0) goto Lbb
            sw2 r9 = defpackage.yh.z()
            boolean r8 = r12.v(r4, r8, r9)
            if (r8 == 0) goto L16
            if (r0 == 0) goto L40
            java.lang.Object r5 = r12.A(r4)
            p73 r1 = defpackage.az1.b(r0, r5, r1)
        L40:
            r12.w(r4)
            r12.t()
            goto Laf
        L48:
            sw2 r9 = defpackage.yh.k()
            if (r8 == r9) goto La2
            if (r8 != 0) goto L51
            goto La2
        L51:
            boolean r9 = r8 instanceof defpackage.nd3
            if (r9 != 0) goto L6e
            boolean r9 = r8 instanceof defpackage.od3
            if (r9 == 0) goto L5a
            goto L6e
        L5a:
            sw2 r9 = defpackage.yh.p()
            if (r8 == r9) goto Lbb
            sw2 r9 = defpackage.yh.q()
            if (r8 != r9) goto L67
            goto Lbb
        L67:
            sw2 r9 = defpackage.yh.p()
            if (r8 == r9) goto L16
            goto Laf
        L6e:
            long r9 = r11.j0()
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 < 0) goto Lbb
            boolean r9 = r8 instanceof defpackage.od3
            if (r9 == 0) goto L80
            r9 = r8
            od3 r9 = (defpackage.od3) r9
            nd3 r9 = r9.a
            goto L83
        L80:
            r9 = r8
            nd3 r9 = (defpackage.nd3) r9
        L83:
            sw2 r10 = defpackage.yh.z()
            boolean r8 = r12.v(r4, r8, r10)
            if (r8 == 0) goto L16
            if (r0 == 0) goto L97
            java.lang.Object r5 = r12.A(r4)
            p73 r1 = defpackage.az1.b(r0, r5, r1)
        L97:
            java.lang.Object r3 = defpackage.e51.c(r3, r9)
            r12.w(r4)
            r12.t()
            goto Laf
        La2:
            sw2 r9 = defpackage.yh.z()
            boolean r8 = r12.v(r4, r8, r9)
            if (r8 == 0) goto L16
            r12.t()
        Laf:
            int r4 = r4 + (-1)
            goto Lb
        Lb3:
            p50 r12 = r12.h()
            tk r12 = (defpackage.tk) r12
            if (r12 != 0) goto L8
        Lbb:
            if (r3 == 0) goto Le1
            boolean r12 = r3 instanceof java.util.ArrayList
            if (r12 != 0) goto Lc7
            nd3 r3 = (defpackage.nd3) r3
            r11.Y0(r3)
            goto Le1
        Lc7:
            java.lang.String r12 = "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>"
            defpackage.k61.c(r3, r12)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r12 = r3.size()
            int r12 = r12 - r2
        Ld3:
            if (r5 >= r12) goto Le1
            java.lang.Object r0 = r3.get(r12)
            nd3 r0 = (defpackage.nd3) r0
            r11.Y0(r0)
            int r12 = r12 + (-1)
            goto Ld3
        Le1:
            if (r1 != 0) goto Le4
            return
        Le4:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh.W0(tk):void");
    }

    private final tk X(long j, tk tkVar, long j2) {
        Object c2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = v;
        bw0 bw0Var = (bw0) yh.y();
        loop0: while (true) {
            c2 = o50.c(tkVar, j, bw0Var);
            if (!rl2.c(c2)) {
                ql2 b2 = rl2.b(c2);
                while (true) {
                    ql2 ql2Var = (ql2) atomicReferenceFieldUpdater.get(this);
                    if (ql2Var.c >= b2.c) {
                        break loop0;
                    }
                    if (!b2.u()) {
                        break;
                    }
                    if (x.a(atomicReferenceFieldUpdater, this, ql2Var, b2)) {
                        if (ql2Var.p()) {
                            ql2Var.n();
                        }
                    } else if (b2.p()) {
                        b2.n();
                    }
                }
            } else {
                break;
            }
        }
        if (rl2.c(c2)) {
            U();
            E0(j, tkVar);
            r0(this, 0L, 1, null);
            return null;
        }
        tk tkVar2 = (tk) rl2.b(c2);
        if (tkVar2.c <= j) {
            return tkVar2;
        }
        long j3 = tkVar2.c;
        int i = yh.b;
        if (r.compareAndSet(this, j2 + 1, j3 * i)) {
            q0((tkVar2.c * i) - j2);
        } else {
            r0(this, 0L, 1, null);
        }
        return null;
    }

    private final void X0(nd3 nd3Var) {
        Z0(nd3Var, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final tk Y(long j, tk tkVar) {
        Object c2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u;
        bw0 bw0Var = (bw0) yh.y();
        loop0: while (true) {
            c2 = o50.c(tkVar, j, bw0Var);
            if (!rl2.c(c2)) {
                ql2 b2 = rl2.b(c2);
                while (true) {
                    ql2 ql2Var = (ql2) atomicReferenceFieldUpdater.get(this);
                    if (ql2Var.c >= b2.c) {
                        break loop0;
                    }
                    if (!b2.u()) {
                        break;
                    }
                    if (x.a(atomicReferenceFieldUpdater, this, ql2Var, b2)) {
                        if (ql2Var.p()) {
                            ql2Var.n();
                        }
                    } else if (b2.p()) {
                        b2.n();
                    }
                }
            } else {
                break;
            }
        }
        if (rl2.c(c2)) {
            U();
            if (tkVar.c * yh.b < n0()) {
                tkVar.c();
            }
            return null;
        }
        tk tkVar2 = (tk) rl2.b(c2);
        if (!z0() && j <= b0() / yh.b) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = v;
            while (true) {
                ql2 ql2Var2 = (ql2) atomicReferenceFieldUpdater2.get(this);
                if (ql2Var2.c >= tkVar2.c || !tkVar2.u()) {
                    break;
                }
                if (x.a(atomicReferenceFieldUpdater2, this, ql2Var2, tkVar2)) {
                    if (ql2Var2.p()) {
                        ql2Var2.n();
                    }
                } else if (tkVar2.p()) {
                    tkVar2.n();
                }
            }
        }
        long j2 = tkVar2.c;
        if (j2 <= j) {
            return tkVar2;
        }
        int i = yh.b;
        m1(j2 * i);
        if (tkVar2.c * i < n0()) {
            tkVar2.c();
        }
        return null;
    }

    private final void Y0(nd3 nd3Var) {
        Z0(nd3Var, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final tk Z(long j, tk tkVar) {
        Object c2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t;
        bw0 bw0Var = (bw0) yh.y();
        loop0: while (true) {
            c2 = o50.c(tkVar, j, bw0Var);
            if (!rl2.c(c2)) {
                ql2 b2 = rl2.b(c2);
                while (true) {
                    ql2 ql2Var = (ql2) atomicReferenceFieldUpdater.get(this);
                    if (ql2Var.c >= b2.c) {
                        break loop0;
                    }
                    if (!b2.u()) {
                        break;
                    }
                    if (x.a(atomicReferenceFieldUpdater, this, ql2Var, b2)) {
                        if (ql2Var.p()) {
                            ql2Var.n();
                        }
                    } else if (b2.p()) {
                        b2.n();
                    }
                }
            } else {
                break;
            }
        }
        if (rl2.c(c2)) {
            U();
            if (tkVar.c * yh.b < j0()) {
                tkVar.c();
            }
            return null;
        }
        tk tkVar2 = (tk) rl2.b(c2);
        long j2 = tkVar2.c;
        if (j2 <= j) {
            return tkVar2;
        }
        int i = yh.b;
        n1(j2 * i);
        if (tkVar2.c * i < j0()) {
            tkVar2.c();
        }
        return null;
    }

    private final void Z0(nd3 nd3Var, boolean z) {
        if (nd3Var instanceof mj) {
            s80 s80Var = (s80) nd3Var;
            we2.a aVar = we2.n;
            s80Var.resumeWith(we2.b(bf2.a(z ? g0() : k0())));
        } else if (nd3Var instanceof zc2) {
            oj ojVar = ((zc2) nd3Var).m;
            we2.a aVar2 = we2.n;
            ojVar.resumeWith(we2.b(rk.b(rk.b.a(d0()))));
        } else {
            if (nd3Var instanceof a) {
                ((a) nd3Var).j();
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + nd3Var).toString());
        }
    }

    static /* synthetic */ Object a1(xh xhVar, Object obj, s80 s80Var) {
        tk tkVar;
        tk tkVar2 = (tk) l0().get(xhVar);
        while (true) {
            long andIncrement = m0().getAndIncrement(xhVar);
            long j = andIncrement & 1152921504606846975L;
            boolean x0 = xhVar.x0(andIncrement);
            int i = yh.b;
            long j2 = j / i;
            int i2 = (int) (j % i);
            if (tkVar2.c != j2) {
                tk Z = xhVar.Z(j2, tkVar2);
                if (Z != null) {
                    tkVar = Z;
                } else if (x0) {
                    Object K0 = xhVar.K0(obj, s80Var);
                    if (K0 == l61.e()) {
                        return K0;
                    }
                }
            } else {
                tkVar = tkVar2;
            }
            xh xhVar2 = xhVar;
            Object obj2 = obj;
            int k1 = xhVar2.k1(tkVar, i2, obj2, j, null, x0);
            if (k1 == 0) {
                tkVar.c();
                break;
            }
            if (k1 == 1) {
                break;
            }
            if (k1 != 2) {
                if (k1 == 3) {
                    Object b1 = xhVar2.b1(tkVar, i2, obj2, j, s80Var);
                    if (b1 == l61.e()) {
                        return b1;
                    }
                } else if (k1 != 4) {
                    if (k1 == 5) {
                        tkVar.c();
                    }
                    xhVar = xhVar2;
                    tkVar2 = tkVar;
                    obj = obj2;
                } else {
                    if (j < xhVar2.j0()) {
                        tkVar.c();
                    }
                    Object K02 = xhVar2.K0(obj2, s80Var);
                    if (K02 == l61.e()) {
                        return K02;
                    }
                }
            } else if (x0) {
                tkVar.t();
                Object K03 = xhVar2.K0(obj2, s80Var);
                if (K03 == l61.e()) {
                    return K03;
                }
            }
        }
        return b83.a;
    }

    private final long b0() {
        return r.get(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0101 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object b1(defpackage.tk r17, int r18, java.lang.Object r19, long r20, defpackage.s80 r22) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh.b1(tk, int, java.lang.Object, long, s80):java.lang.Object");
    }

    private final boolean c1(long j) {
        if (x0(j)) {
            return false;
        }
        return !M(j & 1152921504606846975L);
    }

    private final boolean d1(Object obj, Object obj2) {
        boolean B;
        boolean B2;
        if (obj instanceof zc2) {
            k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            oj ojVar = ((zc2) obj).m;
            rk b2 = rk.b(rk.b.c(obj2));
            nv0 nv0Var = this.n;
            B2 = yh.B(ojVar, b2, (dw0) (nv0Var != null ? L(nv0Var) : null));
            return B2;
        }
        if (obj instanceof a) {
            k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(obj2);
        }
        if (!(obj instanceof mj)) {
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
        mj mjVar = (mj) obj;
        nv0 nv0Var2 = this.n;
        B = yh.B(mjVar, obj2, (dw0) (nv0Var2 != null ? J(nv0Var2) : null));
        return B;
    }

    private final boolean e1(Object obj, tk tkVar, int i) {
        if (obj instanceof mj) {
            k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return yh.C((mj) obj, b83.a, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable g0() {
        Throwable d0 = d0();
        return d0 == null ? new s10("Channel was closed") : d0;
    }

    private final boolean g1(tk tkVar, int i, long j) {
        sw2 sw2Var;
        sw2 sw2Var2;
        Object B = tkVar.B(i);
        if ((B instanceof nd3) && j >= q.get(this)) {
            sw2Var = yh.g;
            if (tkVar.v(i, B, sw2Var)) {
                if (e1(B, tkVar, i)) {
                    tkVar.F(i, yh.d);
                    return true;
                }
                sw2Var2 = yh.j;
                tkVar.F(i, sw2Var2);
                tkVar.C(i, false);
                return false;
            }
        }
        return h1(tkVar, i, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater h0() {
        return u;
    }

    private final boolean h1(tk tkVar, int i, long j) {
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3;
        sw2 sw2Var4;
        sw2 sw2Var5;
        sw2 sw2Var6;
        sw2 sw2Var7;
        sw2 sw2Var8;
        while (true) {
            Object B = tkVar.B(i);
            if (!(B instanceof nd3)) {
                sw2Var3 = yh.j;
                if (B != sw2Var3) {
                    if (B != null) {
                        if (B != yh.d) {
                            sw2Var5 = yh.h;
                            if (B == sw2Var5) {
                                break;
                            }
                            sw2Var6 = yh.i;
                            if (B == sw2Var6) {
                                break;
                            }
                            sw2Var7 = yh.k;
                            if (B == sw2Var7 || B == yh.z()) {
                                return true;
                            }
                            sw2Var8 = yh.f;
                            if (B != sw2Var8) {
                                throw new IllegalStateException(("Unexpected cell state: " + B).toString());
                            }
                        } else {
                            return true;
                        }
                    } else {
                        sw2Var4 = yh.e;
                        if (tkVar.v(i, B, sw2Var4)) {
                            return true;
                        }
                    }
                } else {
                    return false;
                }
            } else if (j >= q.get(this)) {
                sw2Var = yh.g;
                if (tkVar.v(i, B, sw2Var)) {
                    if (e1(B, tkVar, i)) {
                        tkVar.F(i, yh.d);
                        return true;
                    }
                    sw2Var2 = yh.j;
                    tkVar.F(i, sw2Var2);
                    tkVar.C(i, false);
                    return false;
                }
            } else if (tkVar.v(i, B, new od3((nd3) B))) {
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater i0() {
        return q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object i1(tk tkVar, int i, long j, Object obj) {
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3;
        Object B = tkVar.B(i);
        if (B == null) {
            if (j >= (p.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    sw2Var3 = yh.n;
                    return sw2Var3;
                }
                if (tkVar.v(i, B, obj)) {
                    W();
                    sw2Var2 = yh.m;
                    return sw2Var2;
                }
            }
        } else if (B == yh.d) {
            sw2Var = yh.i;
            if (tkVar.v(i, B, sw2Var)) {
                W();
                return tkVar.D(i);
            }
        }
        return j1(tkVar, i, j, obj);
    }

    private final Object j1(tk tkVar, int i, long j, Object obj) {
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3;
        sw2 sw2Var4;
        sw2 sw2Var5;
        sw2 sw2Var6;
        sw2 sw2Var7;
        sw2 sw2Var8;
        sw2 sw2Var9;
        sw2 sw2Var10;
        sw2 sw2Var11;
        sw2 sw2Var12;
        sw2 sw2Var13;
        sw2 sw2Var14;
        sw2 sw2Var15;
        sw2 sw2Var16;
        while (true) {
            Object B = tkVar.B(i);
            if (B != null) {
                sw2Var5 = yh.e;
                if (B != sw2Var5) {
                    if (B == yh.d) {
                        sw2Var6 = yh.i;
                        if (tkVar.v(i, B, sw2Var6)) {
                            W();
                            return tkVar.D(i);
                        }
                    } else {
                        sw2Var7 = yh.j;
                        if (B == sw2Var7) {
                            sw2Var8 = yh.o;
                            return sw2Var8;
                        }
                        sw2Var9 = yh.h;
                        if (B == sw2Var9) {
                            sw2Var10 = yh.o;
                            return sw2Var10;
                        }
                        if (B == yh.z()) {
                            W();
                            sw2Var11 = yh.o;
                            return sw2Var11;
                        }
                        sw2Var12 = yh.g;
                        if (B != sw2Var12) {
                            sw2Var13 = yh.f;
                            if (tkVar.v(i, B, sw2Var13)) {
                                boolean z = B instanceof od3;
                                if (z) {
                                    B = ((od3) B).a;
                                }
                                if (e1(B, tkVar, i)) {
                                    sw2Var16 = yh.i;
                                    tkVar.F(i, sw2Var16);
                                    W();
                                    return tkVar.D(i);
                                }
                                sw2Var14 = yh.j;
                                tkVar.F(i, sw2Var14);
                                tkVar.C(i, false);
                                if (z) {
                                    W();
                                }
                                sw2Var15 = yh.o;
                                return sw2Var15;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            if (j < (p.get(this) & 1152921504606846975L)) {
                sw2Var = yh.h;
                if (tkVar.v(i, B, sw2Var)) {
                    W();
                    sw2Var2 = yh.o;
                    return sw2Var2;
                }
            } else {
                if (obj == null) {
                    sw2Var3 = yh.n;
                    return sw2Var3;
                }
                if (tkVar.v(i, B, obj)) {
                    W();
                    sw2Var4 = yh.m;
                    return sw2Var4;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int k1(tk tkVar, int i, Object obj, long j, Object obj2, boolean z) {
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3;
        tkVar.G(i, obj);
        if (z) {
            return l1(tkVar, i, obj, j, obj2, z);
        }
        Object B = tkVar.B(i);
        if (B == null) {
            if (M(j)) {
                if (tkVar.v(i, null, yh.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (tkVar.v(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (B instanceof nd3) {
            tkVar.w(i);
            if (d1(B, obj)) {
                sw2Var3 = yh.i;
                tkVar.F(i, sw2Var3);
                M0();
                return 0;
            }
            sw2Var = yh.k;
            Object x2 = tkVar.x(i, sw2Var);
            sw2Var2 = yh.k;
            if (x2 == sw2Var2) {
                return 5;
            }
            tkVar.C(i, true);
            return 5;
        }
        return l1(tkVar, i, obj, j, obj2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater l0() {
        return t;
    }

    private final int l1(tk tkVar, int i, Object obj, long j, Object obj2, boolean z) {
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3;
        sw2 sw2Var4;
        sw2 sw2Var5;
        sw2 sw2Var6;
        sw2 sw2Var7;
        while (true) {
            Object B = tkVar.B(i);
            if (B != null) {
                sw2Var2 = yh.e;
                if (B != sw2Var2) {
                    sw2Var3 = yh.k;
                    if (B == sw2Var3) {
                        tkVar.w(i);
                        return 5;
                    }
                    sw2Var4 = yh.h;
                    if (B == sw2Var4) {
                        tkVar.w(i);
                        return 5;
                    }
                    if (B == yh.z()) {
                        tkVar.w(i);
                        U();
                        return 4;
                    }
                    tkVar.w(i);
                    if (B instanceof od3) {
                        B = ((od3) B).a;
                    }
                    if (d1(B, obj)) {
                        sw2Var7 = yh.i;
                        tkVar.F(i, sw2Var7);
                        M0();
                        return 0;
                    }
                    sw2Var5 = yh.k;
                    Object x2 = tkVar.x(i, sw2Var5);
                    sw2Var6 = yh.k;
                    if (x2 != sw2Var6) {
                        tkVar.C(i, true);
                    }
                    return 5;
                }
                if (tkVar.v(i, B, yh.d)) {
                    return 1;
                }
            } else if (!M(j) || z) {
                if (z) {
                    sw2Var = yh.j;
                    if (tkVar.v(i, null, sw2Var)) {
                        tkVar.C(i, false);
                        return 4;
                    }
                } else {
                    if (obj2 == null) {
                        return 3;
                    }
                    if (tkVar.v(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (tkVar.v(i, null, yh.d)) {
                return 1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater m0() {
        return p;
    }

    private final void m1(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = q;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if (j2 >= j) {
                return;
            }
            long j3 = j;
            if (q.compareAndSet(this, j2, j3)) {
                return;
            } else {
                j = j3;
            }
        }
    }

    private final void n1(long j) {
        long j2;
        long w2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            long j3 = 1152921504606846975L & j2;
            if (j3 >= j) {
                return;
            } else {
                w2 = yh.w(j3, (int) (j2 >> 60));
            }
        } while (!p.compareAndSet(this, j2, w2));
    }

    private final void q0(long j) {
        if ((s.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((s.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    static /* synthetic */ void r0(xh xhVar, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i & 1) != 0) {
            j = 1;
        }
        xhVar.q0(j);
    }

    private final void s0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!x.a(atomicReferenceFieldUpdater, this, obj, obj == null ? yh.q : yh.r));
        if (obj == null) {
            return;
        }
        ((nv0) obj).invoke(d0());
    }

    private final boolean t0(tk tkVar, int i, long j) {
        Object B;
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3;
        sw2 sw2Var4;
        sw2 sw2Var5;
        sw2 sw2Var6;
        sw2 sw2Var7;
        do {
            B = tkVar.B(i);
            if (B != null) {
                sw2Var2 = yh.e;
                if (B != sw2Var2) {
                    if (B == yh.d) {
                        return true;
                    }
                    sw2Var3 = yh.j;
                    if (B == sw2Var3 || B == yh.z()) {
                        return false;
                    }
                    sw2Var4 = yh.i;
                    if (B == sw2Var4) {
                        return false;
                    }
                    sw2Var5 = yh.h;
                    if (B == sw2Var5) {
                        return false;
                    }
                    sw2Var6 = yh.g;
                    if (B == sw2Var6) {
                        return true;
                    }
                    sw2Var7 = yh.f;
                    return B != sw2Var7 && j == j0();
                }
            }
            sw2Var = yh.h;
        } while (!tkVar.v(i, B, sw2Var));
        W();
        return false;
    }

    private final boolean u0(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i == 0 || i == 1) {
            return false;
        }
        if (i == 2) {
            T(j & 1152921504606846975L);
            return (z && p0()) ? false : true;
        }
        if (i == 3) {
            R(j & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i).toString());
    }

    private final boolean w0(long j) {
        return u0(j, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean x0(long j) {
        return u0(j, false);
    }

    private final boolean z0() {
        long b0 = b0();
        return b0 == 0 || b0 == Long.MAX_VALUE;
    }

    public boolean N(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return Q(th, true);
    }

    protected boolean Q(Throwable th, boolean z) {
        sw2 sw2Var;
        if (z) {
            B0();
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = w;
        sw2Var = yh.s;
        boolean a2 = x.a(atomicReferenceFieldUpdater, this, sw2Var, th);
        if (z) {
            C0();
        } else {
            D0();
        }
        U();
        H0();
        if (a2) {
            s0();
        }
        return a2;
    }

    protected final void V(long j) {
        tk tkVar;
        sw2 sw2Var;
        p73 c2;
        tk tkVar2 = (tk) u.get(this);
        while (true) {
            long j2 = q.get(this);
            if (j < Math.max(this.m + j2, b0())) {
                return;
            }
            if (q.compareAndSet(this, j2, 1 + j2)) {
                int i = yh.b;
                long j3 = j2 / i;
                int i2 = (int) (j2 % i);
                if (tkVar2.c != j3) {
                    tkVar = Y(j3, tkVar2);
                    if (tkVar == null) {
                        continue;
                    }
                } else {
                    tkVar = tkVar2;
                }
                Object i1 = i1(tkVar, i2, j2, null);
                sw2Var = yh.o;
                if (i1 != sw2Var) {
                    tkVar.c();
                    nv0 nv0Var = this.n;
                    if (nv0Var != null && (c2 = az1.c(nv0Var, i1, null, 2, null)) != null) {
                        throw c2;
                    }
                } else if (j2 < n0()) {
                    tkVar.c();
                }
                tkVar2 = tkVar;
            }
        }
    }

    @Override // defpackage.jm2
    public void a(nv0 nv0Var) {
        sw2 sw2Var;
        sw2 sw2Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        sw2 sw2Var3;
        sw2 sw2Var4;
        if (x.a(x, this, null, nv0Var)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = x;
        do {
            Object obj = atomicReferenceFieldUpdater2.get(this);
            sw2Var = yh.q;
            if (obj != sw2Var) {
                sw2Var2 = yh.r;
                if (obj == sw2Var2) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            atomicReferenceFieldUpdater = x;
            sw2Var3 = yh.q;
            sw2Var4 = yh.r;
        } while (!x.a(atomicReferenceFieldUpdater, this, sw2Var3, sw2Var4));
        nv0Var.invoke(d0());
    }

    @Override // defpackage.ad2
    public Object d(s80 s80Var) {
        return T0(this, s80Var);
    }

    protected final Throwable d0() {
        return (Throwable) w.get(this);
    }

    @Override // defpackage.ad2
    public final void e(CancellationException cancellationException) {
        N(cancellationException);
    }

    protected final Object f1(Object obj) {
        tk tkVar;
        int i;
        xh xhVar;
        Object obj2 = yh.d;
        tk tkVar2 = (tk) l0().get(this);
        while (true) {
            long andIncrement = m0().getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean x0 = x0(andIncrement);
            int i2 = yh.b;
            long j2 = j / i2;
            int i3 = (int) (j % i2);
            if (tkVar2.c != j2) {
                tkVar = Z(j2, tkVar2);
                if (tkVar != null) {
                    xhVar = this;
                    i = i3;
                } else if (x0) {
                    return rk.b.a(k0());
                }
            } else {
                tkVar = tkVar2;
                i = i3;
                xhVar = this;
            }
            Object obj3 = obj;
            int k1 = xhVar.k1(tkVar, i, obj3, j, obj2, x0);
            tkVar2 = tkVar;
            if (k1 == 0) {
                tkVar2.c();
                return rk.b.c(b83.a);
            }
            if (k1 == 1) {
                return rk.b.c(b83.a);
            }
            if (k1 == 2) {
                if (x0) {
                    tkVar2.t();
                    return rk.b.a(k0());
                }
                nd3 nd3Var = obj2 instanceof nd3 ? (nd3) obj2 : null;
                if (nd3Var != null) {
                    R0(nd3Var, tkVar2, i);
                }
                V((tkVar2.c * i2) + i);
                return rk.b.c(b83.a);
            }
            if (k1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (k1 == 4) {
                if (j < j0()) {
                    tkVar2.c();
                }
                return rk.b.a(k0());
            }
            if (k1 == 5) {
                tkVar2.c();
            }
            obj = obj3;
        }
    }

    @Override // defpackage.jm2
    public Object g(Object obj, s80 s80Var) {
        return a1(this, obj, s80Var);
    }

    @Override // defpackage.ad2
    public Object h() {
        Object obj;
        tk tkVar;
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3;
        long j = q.get(this);
        long j2 = p.get(this);
        if (w0(j2)) {
            return rk.b.a(d0());
        }
        if (j >= (j2 & 1152921504606846975L)) {
            return rk.b.b();
        }
        obj = yh.k;
        tk tkVar2 = (tk) h0().get(this);
        while (!v0()) {
            long andIncrement = i0().getAndIncrement(this);
            int i = yh.b;
            long j3 = andIncrement / i;
            int i2 = (int) (andIncrement % i);
            if (tkVar2.c != j3) {
                tkVar = Y(j3, tkVar2);
                if (tkVar == null) {
                    continue;
                }
            } else {
                tkVar = tkVar2;
            }
            Object i1 = i1(tkVar, i2, andIncrement, obj);
            sw2Var = yh.m;
            if (i1 == sw2Var) {
                nd3 nd3Var = obj instanceof nd3 ? (nd3) obj : null;
                if (nd3Var != null) {
                    Q0(nd3Var, tkVar, i2);
                }
                o1(andIncrement);
                tkVar.t();
                return rk.b.b();
            }
            sw2Var2 = yh.o;
            if (i1 != sw2Var2) {
                sw2Var3 = yh.n;
                if (i1 == sw2Var3) {
                    throw new IllegalStateException("unexpected");
                }
                tkVar.c();
                return rk.b.c(i1);
            }
            if (andIncrement < n0()) {
                tkVar.c();
            }
            tkVar2 = tkVar;
        }
        return rk.b.a(d0());
    }

    @Override // defpackage.ad2
    public ok iterator() {
        return new a();
    }

    public final long j0() {
        return q.get(this);
    }

    protected final Throwable k0() {
        Throwable d0 = d0();
        return d0 == null ? new t10("Channel was closed") : d0;
    }

    @Override // defpackage.jm2
    public boolean m(Throwable th) {
        return Q(th, false);
    }

    public final long n0() {
        return p.get(this) & 1152921504606846975L;
    }

    @Override // defpackage.ad2
    public Object o(s80 s80Var) {
        return S0(this, s80Var);
    }

    public final void o1(long j) {
        int i;
        long v2;
        long v3;
        long v4;
        xh xhVar = this;
        if (xhVar.z0()) {
            return;
        }
        while (xhVar.b0() <= j) {
            xhVar = this;
        }
        i = yh.c;
        for (int i2 = 0; i2 < i; i2++) {
            long b0 = xhVar.b0();
            if (b0 == (4611686018427387903L & s.get(xhVar)) && b0 == xhVar.b0()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = s;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(xhVar);
            v2 = yh.v(j2 & 4611686018427387903L, true);
            if (atomicLongFieldUpdater.compareAndSet(xhVar, j2, v2)) {
                break;
            } else {
                xhVar = this;
            }
        }
        while (true) {
            long b02 = xhVar.b0();
            long j3 = s.get(xhVar);
            long j4 = j3 & 4611686018427387903L;
            boolean z = (4611686018427387904L & j3) != 0;
            if (b02 == j4 && b02 == xhVar.b0()) {
                break;
            }
            if (z) {
                xhVar = this;
            } else {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = s;
                v3 = yh.v(j4, true);
                xhVar = this;
                atomicLongFieldUpdater2.compareAndSet(xhVar, j3, v3);
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater3 = s;
        while (true) {
            long j5 = atomicLongFieldUpdater3.get(xhVar);
            v4 = yh.v(j5 & 4611686018427387903L, false);
            boolean compareAndSet = atomicLongFieldUpdater3.compareAndSet(xhVar, j5, v4);
            AtomicLongFieldUpdater atomicLongFieldUpdater4 = atomicLongFieldUpdater3;
            if (compareAndSet) {
                return;
            }
            atomicLongFieldUpdater3 = atomicLongFieldUpdater4;
            xhVar = this;
        }
    }

    public final boolean p0() {
        while (true) {
            tk tkVar = (tk) u.get(this);
            long j0 = j0();
            if (n0() <= j0) {
                return false;
            }
            int i = yh.b;
            long j = j0 / i;
            if (tkVar.c == j || (tkVar = Y(j, tkVar)) != null) {
                tkVar.c();
                if (t0(tkVar, (int) (j0 % i), j0)) {
                    return true;
                }
                q.compareAndSet(this, j0, 1 + j0);
            } else if (((tk) u.get(this)).c < j) {
                return false;
            }
        }
    }

    @Override // defpackage.jm2
    public Object r(Object obj) {
        Object obj2;
        tk tkVar;
        long j;
        xh xhVar;
        if (c1(p.get(this))) {
            return rk.b.b();
        }
        obj2 = yh.j;
        tk tkVar2 = (tk) l0().get(this);
        while (true) {
            long andIncrement = m0().getAndIncrement(this);
            long j2 = 1152921504606846975L & andIncrement;
            boolean x0 = x0(andIncrement);
            int i = yh.b;
            long j3 = j2 / i;
            int i2 = (int) (j2 % i);
            if (tkVar2.c != j3) {
                tkVar = Z(j3, tkVar2);
                if (tkVar != null) {
                    xhVar = this;
                    j = j2;
                } else if (x0) {
                    return rk.b.a(k0());
                }
            } else {
                tkVar = tkVar2;
                j = j2;
                xhVar = this;
            }
            Object obj3 = obj;
            int k1 = xhVar.k1(tkVar, i2, obj3, j, obj2, x0);
            tkVar2 = tkVar;
            if (k1 == 0) {
                tkVar2.c();
                return rk.b.c(b83.a);
            }
            if (k1 == 1) {
                return rk.b.c(b83.a);
            }
            if (k1 == 2) {
                if (x0) {
                    tkVar2.t();
                    return rk.b.a(k0());
                }
                nd3 nd3Var = obj2 instanceof nd3 ? (nd3) obj2 : null;
                if (nd3Var != null) {
                    R0(nd3Var, tkVar2, i2);
                }
                tkVar2.t();
                return rk.b.b();
            }
            if (k1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (k1 == 4) {
                if (j < j0()) {
                    tkVar2.c();
                }
                return rk.b.a(k0());
            }
            if (k1 == 5) {
                tkVar2.c();
            }
            obj = obj3;
        }
    }

    @Override // defpackage.jm2
    public boolean s() {
        return x0(p.get(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01bb, code lost:
    
        r16 = r7;
        r3 = (defpackage.tk) r3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01c4, code lost:
    
        if (r3 != null) goto L82;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh.toString():java.lang.String");
    }

    public boolean v0() {
        return w0(p.get(this));
    }

    protected boolean y0() {
        return false;
    }

    protected void H0() {
    }

    protected void M0() {
    }

    protected void N0() {
    }
}
