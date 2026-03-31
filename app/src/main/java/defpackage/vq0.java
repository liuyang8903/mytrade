package defpackage;

import defpackage.p02;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class vq0 {
    private final wq0 a = new wq0();
    private final no1 b = to1.b(false, 1, null);
    private int c = -1;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        Object m;
        Object n;
        /* synthetic */ Object o;
        int q;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return vq0.this.b(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends u80 {
        Object m;
        Object n;
        Object o;
        /* synthetic */ Object p;
        int r;

        b(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return vq0.this.c(null, this);
        }
    }

    public final p02.b a() {
        p02 p02Var = (p02) j20.V(this.a.b());
        if (p02Var != null && (p02Var instanceof p02.b)) {
            p02.b bVar = (p02.b) p02Var;
            if (bVar.f() == bd1.REFRESH) {
                return bVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0072 A[Catch: all -> 0x007e, TryCatch #0 {all -> 0x007e, blocks: (B:11:0x004e, B:12:0x006c, B:14:0x0072, B:16:0x007a, B:17:0x0080), top: B:10:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.s80 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof vq0.a
            if (r0 == 0) goto L13
            r0 = r9
            vq0$a r0 = (vq0.a) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            vq0$a r0 = new vq0$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.q
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r1 = r0.n
            no1 r1 = (defpackage.no1) r1
            java.lang.Object r0 = r0.m
            vq0 r0 = (defpackage.vq0) r0
            defpackage.bf2.b(r9)
            goto L4e
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L3a:
            defpackage.bf2.b(r9)
            no1 r9 = r8.b
            r0.m = r8
            r0.n = r9
            r0.q = r3
            java.lang.Object r0 = r9.g(r4, r0)
            if (r0 != r1) goto L4c
            return r1
        L4c:
            r0 = r8
            r1 = r9
        L4e:
            wq0 r9 = r0.a     // Catch: java.lang.Throwable -> L7e
            java.util.List r9 = r9.b()     // Catch: java.lang.Throwable -> L7e
            int r0 = r0.c     // Catch: java.lang.Throwable -> L7e
            int r2 = r9.size()     // Catch: java.lang.Throwable -> L7e
            int r0 = r0 - r2
            int r0 = r0 + r3
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7e
            r3 = 10
            int r3 = defpackage.j20.t(r9, r3)     // Catch: java.lang.Throwable -> L7e
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L7e
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L7e
            r3 = 0
        L6c:
            boolean r5 = r9.hasNext()     // Catch: java.lang.Throwable -> L7e
            if (r5 == 0) goto L8d
            java.lang.Object r5 = r9.next()     // Catch: java.lang.Throwable -> L7e
            int r6 = r3 + 1
            if (r3 >= 0) goto L80
            defpackage.j20.s()     // Catch: java.lang.Throwable -> L7e
            goto L80
        L7e:
            r9 = move-exception
            goto L91
        L80:
            p02 r5 = (defpackage.p02) r5     // Catch: java.lang.Throwable -> L7e
            v21 r7 = new v21     // Catch: java.lang.Throwable -> L7e
            int r3 = r3 + r0
            r7.<init>(r3, r5)     // Catch: java.lang.Throwable -> L7e
            r2.add(r7)     // Catch: java.lang.Throwable -> L7e
            r3 = r6
            goto L6c
        L8d:
            r1.e(r4)
            return r2
        L91:
            r1.e(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq0.b(s80):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.v21 r6, defpackage.s80 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof vq0.b
            if (r0 == 0) goto L13
            r0 = r7
            vq0$b r0 = (vq0.b) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            vq0$b r0 = new vq0$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.p
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.r
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.o
            no1 r6 = (defpackage.no1) r6
            java.lang.Object r1 = r0.n
            v21 r1 = (defpackage.v21) r1
            java.lang.Object r0 = r0.m
            vq0 r0 = (defpackage.vq0) r0
            defpackage.bf2.b(r7)
            r7 = r6
            r6 = r1
            goto L55
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            defpackage.bf2.b(r7)
            no1 r7 = r5.b
            r0.m = r5
            r0.n = r6
            r0.o = r7
            r0.r = r3
            java.lang.Object r0 = r7.g(r4, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r5
        L55:
            int r1 = r6.a()     // Catch: java.lang.Throwable -> L6e
            r0.c = r1     // Catch: java.lang.Throwable -> L6e
            wq0 r0 = r0.a     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r6 = r6.b()     // Catch: java.lang.Throwable -> L6e
            p02 r6 = (defpackage.p02) r6     // Catch: java.lang.Throwable -> L6e
            r0.a(r6)     // Catch: java.lang.Throwable -> L6e
            b83 r6 = defpackage.b83.a     // Catch: java.lang.Throwable -> L6e
            r7.e(r4)
            b83 r6 = defpackage.b83.a
            return r6
        L6e:
            r6 = move-exception
            r7.e(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq0.c(v21, s80):java.lang.Object");
    }
}
