package defpackage;

import defpackage.kb2;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a20 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        Object q;
        Object r;
        int s;
        int t;
        int u;
        private /* synthetic */ Object v;
        final /* synthetic */ vn0[] w;
        final /* synthetic */ jr0 x;
        final /* synthetic */ bs0 y;
        final /* synthetic */ wn0 z;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: a20$a$a, reason: collision with other inner class name */
        static final class C0000a extends mk2 implements zr0 {
            int q;
            final /* synthetic */ vn0[] r;
            final /* synthetic */ int s;
            final /* synthetic */ AtomicInteger t;
            final /* synthetic */ mj u;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: a20$a$a$a, reason: collision with other inner class name */
            static final class C0001a implements wn0 {
                final /* synthetic */ mj m;
                final /* synthetic */ int n;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: a20$a$a$a$a, reason: collision with other inner class name */
                static final class C0002a extends p70 {
                    /* synthetic */ Object p;
                    int r;

                    C0002a(n70 n70Var) {
                        super(n70Var);
                    }

                    @Override // defpackage.cc
                    public final Object x(Object obj) {
                        this.p = obj;
                        this.r |= Integer.MIN_VALUE;
                        return C0001a.this.a(null, this);
                    }
                }

                C0001a(mj mjVar, int i) {
                    this.m = mjVar;
                    this.n = i;
                }

                /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
                
                    if (defpackage.k53.a(r0) != r1) goto L22;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
                
                    return r1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
                
                    if (r8.l(r2, r0) == r1) goto L21;
                 */
                /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                @Override // defpackage.wn0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object a(java.lang.Object r7, defpackage.n70 r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof a20.a.C0000a.C0001a.C0002a
                        if (r0 == 0) goto L13
                        r0 = r8
                        a20$a$a$a$a r0 = (a20.a.C0000a.C0001a.C0002a) r0
                        int r1 = r0.r
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.r = r1
                        goto L18
                    L13:
                        a20$a$a$a$a r0 = new a20$a$a$a$a
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.p
                        java.lang.Object r1 = defpackage.w11.c()
                        int r2 = r0.r
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L38
                        if (r2 == r4) goto L34
                        if (r2 != r3) goto L2c
                        defpackage.g52.b(r8)
                        goto L56
                    L2c:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L34:
                        defpackage.g52.b(r8)
                        goto L4d
                    L38:
                        defpackage.g52.b(r8)
                        mj r8 = r6.m
                        my0 r2 = new my0
                        int r5 = r6.n
                        r2.<init>(r5, r7)
                        r0.r = r4
                        java.lang.Object r7 = r8.l(r2, r0)
                        if (r7 != r1) goto L4d
                        goto L55
                    L4d:
                        r0.r = r3
                        java.lang.Object r7 = defpackage.k53.a(r0)
                        if (r7 != r1) goto L56
                    L55:
                        return r1
                    L56:
                        qu2 r7 = defpackage.qu2.a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: a20.a.C0000a.C0001a.a(java.lang.Object, n70):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0000a(vn0[] vn0VarArr, int i, AtomicInteger atomicInteger, mj mjVar, n70 n70Var) {
                super(2, n70Var);
                this.r = vn0VarArr;
                this.s = i;
                this.t = atomicInteger;
                this.u = mjVar;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((C0000a) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                return new C0000a(this.r, this.s, this.t, this.u, n70Var);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                AtomicInteger atomicInteger;
                Object c = w11.c();
                int i = this.q;
                try {
                    if (i == 0) {
                        g52.b(obj);
                        vn0[] vn0VarArr = this.r;
                        int i2 = this.s;
                        vn0 vn0Var = vn0VarArr[i2];
                        C0001a c0001a = new C0001a(this.u, i2);
                        this.q = 1;
                        if (vn0Var.b(c0001a, this) == c) {
                            return c;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        g52.b(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        kb2.a.a(this.u, null, 1, null);
                    }
                    return qu2.a;
                } finally {
                    if (this.t.decrementAndGet() == 0) {
                        kb2.a.a(this.u, null, 1, null);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(vn0[] vn0VarArr, jr0 jr0Var, bs0 bs0Var, wn0 wn0Var, n70 n70Var) {
            super(2, n70Var);
            this.w = vn0VarArr;
            this.x = jr0Var;
            this.y = bs0Var;
            this.z = wn0Var;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = new a(this.w, this.x, this.y, this.z, n70Var);
            aVar.v = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0105, code lost:
        
            if (r10.f(r11, r9, r21) == r1) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0125, code lost:
        
            if (r11.f(r12, r10, r21) == r1) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0128, code lost:
        
            if (r6 != 0) goto L44;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00c0 A[LOOP:0: B:18:0x00c0->B:33:?, LOOP_START, PHI: r6 r10
          0x00c0: PHI (r6v4 int) = (r6v3 int), (r6v5 int) binds: [B:15:0x00bb, B:33:?] A[DONT_GENERATE, DONT_INLINE]
          0x00c0: PHI (r10v5 my0) = (r10v4 my0), (r10v12 my0) binds: [B:15:0x00bb, B:33:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0105 -> B:10:0x0128). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0125 -> B:10:0x0128). Please report as a decompilation issue!!! */
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r22) {
            /*
                Method dump skipped, instructions count: 303
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: a20.a.x(java.lang.Object):java.lang.Object");
        }
    }

    public static final Object a(wn0 wn0Var, vn0[] vn0VarArr, jr0 jr0Var, bs0 bs0Var, n70 n70Var) {
        Object a2 = yn0.a(new a(vn0VarArr, jr0Var, bs0Var, wn0Var, null), n70Var);
        return a2 == w11.c() ? a2 : qu2.a;
    }
}
