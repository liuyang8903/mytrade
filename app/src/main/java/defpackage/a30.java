package defpackage;

import defpackage.jm2;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class a30 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        Object n;
        Object o;
        int p;
        int q;
        int r;
        private /* synthetic */ Object s;
        final /* synthetic */ nr0[] t;
        final /* synthetic */ lv0 u;
        final /* synthetic */ dw0 v;
        final /* synthetic */ or0 w;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: a30$a$a, reason: collision with other inner class name */
        static final class C0001a extends nw2 implements bw0 {
            int n;
            final /* synthetic */ nr0[] o;
            final /* synthetic */ int p;
            final /* synthetic */ AtomicInteger q;
            final /* synthetic */ ek r;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: a30$a$a$a, reason: collision with other inner class name */
            static final class C0002a implements or0 {
                final /* synthetic */ ek m;
                final /* synthetic */ int n;

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                /* renamed from: a30$a$a$a$a, reason: collision with other inner class name */
                static final class C0003a extends u80 {
                    /* synthetic */ Object m;
                    int o;

                    C0003a(s80 s80Var) {
                        super(s80Var);
                    }

                    @Override // defpackage.hc
                    public final Object invokeSuspend(Object obj) {
                        this.m = obj;
                        this.o |= Integer.MIN_VALUE;
                        return C0002a.this.a(null, this);
                    }
                }

                C0002a(ek ekVar, int i) {
                    this.m = ekVar;
                    this.n = i;
                }

                /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
                
                    if (defpackage.ol3.a(r0) != r1) goto L22;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
                
                    return r1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
                
                    if (r8.g(r2, r0) == r1) goto L21;
                 */
                /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                @Override // defpackage.or0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object a(java.lang.Object r7, defpackage.s80 r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof a30.a.C0001a.C0002a.C0003a
                        if (r0 == 0) goto L13
                        r0 = r8
                        a30$a$a$a$a r0 = (a30.a.C0001a.C0002a.C0003a) r0
                        int r1 = r0.o
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.o = r1
                        goto L18
                    L13:
                        a30$a$a$a$a r0 = new a30$a$a$a$a
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.m
                        java.lang.Object r1 = defpackage.l61.e()
                        int r2 = r0.o
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L38
                        if (r2 == r4) goto L34
                        if (r2 != r3) goto L2c
                        defpackage.bf2.b(r8)
                        goto L56
                    L2c:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L34:
                        defpackage.bf2.b(r8)
                        goto L4d
                    L38:
                        defpackage.bf2.b(r8)
                        ek r8 = r6.m
                        v21 r2 = new v21
                        int r5 = r6.n
                        r2.<init>(r5, r7)
                        r0.o = r4
                        java.lang.Object r7 = r8.g(r2, r0)
                        if (r7 != r1) goto L4d
                        goto L55
                    L4d:
                        r0.o = r3
                        java.lang.Object r7 = defpackage.ol3.a(r0)
                        if (r7 != r1) goto L56
                    L55:
                        return r1
                    L56:
                        b83 r7 = defpackage.b83.a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: a30.a.C0001a.C0002a.a(java.lang.Object, s80):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0001a(nr0[] nr0VarArr, int i, AtomicInteger atomicInteger, ek ekVar, s80 s80Var) {
                super(2, s80Var);
                this.o = nr0VarArr;
                this.p = i;
                this.q = atomicInteger;
                this.r = ekVar;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new C0001a(this.o, this.p, this.q, this.r, s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                AtomicInteger atomicInteger;
                Object e = l61.e();
                int i = this.n;
                try {
                    if (i == 0) {
                        bf2.b(obj);
                        nr0[] nr0VarArr = this.o;
                        int i2 = this.p;
                        nr0 nr0Var = nr0VarArr[i2];
                        C0002a c0002a = new C0002a(this.r, i2);
                        this.n = 1;
                        if (nr0Var.b(c0002a, this) == e) {
                            return e;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bf2.b(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        jm2.a.a(this.r, null, 1, null);
                    }
                    return b83.a;
                } finally {
                    if (this.q.decrementAndGet() == 0) {
                        jm2.a.a(this.r, null, 1, null);
                    }
                }
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((C0001a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(nr0[] nr0VarArr, lv0 lv0Var, dw0 dw0Var, or0 or0Var, s80 s80Var) {
            super(2, s80Var);
            this.t = nr0VarArr;
            this.u = lv0Var;
            this.v = dw0Var;
            this.w = or0Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = new a(this.t, this.u, this.v, this.w, s80Var);
            aVar.s = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0106, code lost:
        
            if (r10.b(r11, r9, r21) == r1) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0126, code lost:
        
            if (r11.b(r12, r10, r21) == r1) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0129, code lost:
        
            if (r6 != 0) goto L44;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x00af  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00c1 A[LOOP:0: B:18:0x00c1->B:33:?, LOOP_START, PHI: r6 r10
          0x00c1: PHI (r6v4 int) = (r6v3 int), (r6v5 int) binds: [B:15:0x00bc, B:33:?] A[DONT_GENERATE, DONT_INLINE]
          0x00c1: PHI (r10v5 v21) = (r10v4 v21), (r10v12 v21) binds: [B:15:0x00bc, B:33:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0106 -> B:10:0x0129). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0126 -> B:10:0x0129). Please report as a decompilation issue!!! */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instructions count: 304
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: a30.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final Object a(or0 or0Var, nr0[] nr0VarArr, lv0 lv0Var, dw0 dw0Var, s80 s80Var) {
        Object a2 = qr0.a(new a(nr0VarArr, lv0Var, dw0Var, or0Var, null), s80Var);
        return a2 == l61.e() ? a2 : b83.a;
    }
}
