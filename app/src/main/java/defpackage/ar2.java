package defpackage;

import defpackage.rk;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ar2 {
    private final w90 a;
    private final bw0 b;
    private final ek c;
    private final x8 d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements nv0 {
        final /* synthetic */ nv0 m;
        final /* synthetic */ ar2 n;
        final /* synthetic */ bw0 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(nv0 nv0Var, ar2 ar2Var, bw0 bw0Var) {
            super(1);
            this.m = nv0Var;
            this.n = ar2Var;
            this.o = bw0Var;
        }

        public final void a(Throwable th) {
            b83 b83Var;
            this.m.invoke(th);
            this.n.c.m(th);
            do {
                Object f = rk.f(this.n.c.h());
                if (f != null) {
                    this.o.invoke(f, th);
                    b83Var = b83.a;
                } else {
                    b83Var = null;
                }
            } while (b83Var != null);
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        Object n;
        int o;

        b(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return ar2.this.new b(s80Var);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x005a, code lost:
        
            if (r1.invoke(r6, r5) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x005c, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x004e, code lost:
        
            if (r6 != r0) goto L15;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x005a -> B:6:0x005d). Please report as a decompilation issue!!! */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r5.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.bf2.b(r6)
                goto L5d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.n
                bw0 r1 = (defpackage.bw0) r1
                defpackage.bf2.b(r6)
                goto L51
            L22:
                defpackage.bf2.b(r6)
                ar2 r6 = defpackage.ar2.this
                x8 r6 = defpackage.ar2.c(r6)
                int r6 = r6.b()
                if (r6 <= 0) goto L6c
            L31:
                ar2 r6 = defpackage.ar2.this
                w90 r6 = defpackage.ar2.d(r6)
                defpackage.x90.e(r6)
                ar2 r6 = defpackage.ar2.this
                bw0 r1 = defpackage.ar2.a(r6)
                ar2 r6 = defpackage.ar2.this
                ek r6 = defpackage.ar2.b(r6)
                r5.n = r1
                r5.o = r3
                java.lang.Object r6 = r6.o(r5)
                if (r6 != r0) goto L51
                goto L5c
            L51:
                r4 = 0
                r5.n = r4
                r5.o = r2
                java.lang.Object r6 = r1.invoke(r6, r5)
                if (r6 != r0) goto L5d
            L5c:
                return r0
            L5d:
                ar2 r6 = defpackage.ar2.this
                x8 r6 = defpackage.ar2.c(r6)
                int r6 = r6.a()
                if (r6 != 0) goto L31
                b83 r6 = defpackage.b83.a
                return r6
            L6c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "Check failed."
                r6.<init>(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ar2.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public ar2(w90 w90Var, nv0 nv0Var, bw0 bw0Var, bw0 bw0Var2) {
        k61.e(w90Var, "scope");
        k61.e(nv0Var, "onComplete");
        k61.e(bw0Var, "onUndeliveredElement");
        k61.e(bw0Var2, "consumeMessage");
        this.a = w90Var;
        this.b = bw0Var2;
        this.c = pk.b(Integer.MAX_VALUE, null, null, 6, null);
        this.d = new x8(0);
        p71 p71Var = (p71) w90Var.E().c(p71.d);
        if (p71Var != null) {
            p71Var.h0(new a(nv0Var, this, bw0Var));
        }
    }

    public final void e(Object obj) {
        Object r = this.c.r(obj);
        if (r instanceof rk.a) {
            Throwable e = rk.e(r);
            if (e != null) {
                throw e;
            }
            throw new t10("Channel was closed normally");
        }
        if (!rk.i(r)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.d.c() == 0) {
            ci.b(this.a, null, null, new b(null), 3, null);
        }
    }
}
