package defpackage;

import defpackage.b43;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class iw2 implements b43, oc2 {
    private final cw2 a;
    private b43.a b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private final class a implements a43, oc2 {
        public a() {
        }

        @Override // defpackage.oc2
        public vg2 b() {
            return iw2.this.b();
        }

        @Override // defpackage.m32
        public Object c(String str, nv0 nv0Var, s80 s80Var) {
            return iw2.this.c(str, nv0Var, s80Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b43.a.values().length];
            try {
                iArr[b43.a.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b43.a.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b43.a.o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends u80 {
        Object m;
        Object n;
        /* synthetic */ Object o;
        int q;

        c(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return iw2.this.f(null, null, this);
        }
    }

    public iw2(cw2 cw2Var) {
        k61.e(cw2Var, "delegate");
        this.a = cw2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(b43.a r6, defpackage.bw0 r7, defpackage.s80 r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof iw2.c
            if (r0 == 0) goto L13
            r0 = r8
            iw2$c r0 = (iw2.c) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            iw2$c r0 = new iw2$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.q
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 != r4) goto L35
            java.lang.Object r6 = r0.n
            fw2 r6 = (defpackage.fw2) r6
            java.lang.Object r7 = r0.m
            iw2 r7 = (defpackage.iw2) r7
            defpackage.bf2.b(r8)     // Catch: java.lang.Throwable -> L32
            goto L85
        L32:
            r8 = move-exception
            goto L99
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            defpackage.bf2.b(r8)
            cw2 r8 = r5.a
            fw2 r8 = r8.b()
            boolean r2 = r8.a0()
            if (r2 != 0) goto L4e
            r5.b = r6
        L4e:
            int[] r2 = iw2.b.a
            int r6 = r6.ordinal()
            r6 = r2[r6]
            if (r6 == r4) goto L6c
            r2 = 2
            if (r6 == r2) goto L68
            r2 = 3
            if (r6 != r2) goto L62
            r8.i()
            goto L6f
        L62:
            yv1 r6 = new yv1
            r6.<init>()
            throw r6
        L68:
            r8.L()
            goto L6f
        L6c:
            r8.D()
        L6f:
            iw2$a r6 = new iw2$a     // Catch: java.lang.Throwable -> L94
            r6.<init>()     // Catch: java.lang.Throwable -> L94
            r0.m = r5     // Catch: java.lang.Throwable -> L94
            r0.n = r8     // Catch: java.lang.Throwable -> L94
            r0.q = r4     // Catch: java.lang.Throwable -> L94
            java.lang.Object r6 = r7.invoke(r6, r0)     // Catch: java.lang.Throwable -> L94
            if (r6 != r1) goto L81
            return r1
        L81:
            r7 = r8
            r8 = r6
            r6 = r7
            r7 = r5
        L85:
            r6.J()     // Catch: java.lang.Throwable -> L32
            r6.P()
            boolean r6 = r6.a0()
            if (r6 != 0) goto L93
            r7.b = r3
        L93:
            return r8
        L94:
            r6 = move-exception
            r7 = r8
            r8 = r6
            r6 = r7
            r7 = r5
        L99:
            r6.P()
            boolean r6 = r6.a0()
            if (r6 != 0) goto La4
            r7.b = r3
        La4:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw2.f(b43$a, bw0, s80):java.lang.Object");
    }

    @Override // defpackage.b43
    public Object a(s80 s80Var) {
        return qg.a(this.a.b().a0());
    }

    @Override // defpackage.oc2
    public vg2 b() {
        return this.a;
    }

    @Override // defpackage.m32
    public Object c(String str, nv0 nv0Var, s80 s80Var) {
        lw2 l0 = this.a.l0(str);
        try {
            Object invoke = nv0Var.invoke(l0);
            q9.a(l0, null);
            return invoke;
        } finally {
        }
    }

    @Override // defpackage.b43
    public Object d(b43.a aVar, bw0 bw0Var, s80 s80Var) {
        return f(aVar, bw0Var, s80Var);
    }
}
