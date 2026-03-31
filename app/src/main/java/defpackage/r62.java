package defpackage;

import defpackage.we2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class r62 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        Object m;
        Object n;
        /* synthetic */ Object o;
        int p;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.p |= Integer.MIN_VALUE;
            return r62.a(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b implements nv0 {
        final /* synthetic */ mj m;

        b(mj mjVar) {
            this.m = mjVar;
        }

        public final void a(Throwable th) {
            mj mjVar = this.m;
            we2.a aVar = we2.n;
            mjVar.resumeWith(we2.b(b83.a));
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return b83.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.t62 r4, defpackage.lv0 r5, defpackage.s80 r6) {
        /*
            boolean r0 = r6 instanceof r62.a
            if (r0 == 0) goto L13
            r0 = r6
            r62$a r0 = (r62.a) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            r62$a r0 = new r62$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.p
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r4 = r0.n
            r5 = r4
            lv0 r5 = (defpackage.lv0) r5
            java.lang.Object r4 = r0.m
            t62 r4 = (defpackage.t62) r4
            defpackage.bf2.b(r6)     // Catch: java.lang.Throwable -> L32
            goto L75
        L32:
            r4 = move-exception
            goto L7b
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            defpackage.bf2.b(r6)
            f90 r6 = r0.getContext()
            p71$b r2 = defpackage.p71.d
            f90$b r6 = r6.c(r2)
            if (r6 != r4) goto L7f
            r0.m = r4     // Catch: java.lang.Throwable -> L32
            r0.n = r5     // Catch: java.lang.Throwable -> L32
            r0.p = r3     // Catch: java.lang.Throwable -> L32
            oj r6 = new oj     // Catch: java.lang.Throwable -> L32
            s80 r2 = defpackage.l61.c(r0)     // Catch: java.lang.Throwable -> L32
            r6.<init>(r2, r3)     // Catch: java.lang.Throwable -> L32
            r6.E()     // Catch: java.lang.Throwable -> L32
            r62$b r2 = new r62$b     // Catch: java.lang.Throwable -> L32
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L32
            r4.a(r2)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r4 = r6.x()     // Catch: java.lang.Throwable -> L32
            java.lang.Object r6 = defpackage.l61.e()     // Catch: java.lang.Throwable -> L32
            if (r4 != r6) goto L72
            defpackage.jc0.c(r0)     // Catch: java.lang.Throwable -> L32
        L72:
            if (r4 != r1) goto L75
            return r1
        L75:
            r5.invoke()
            b83 r4 = defpackage.b83.a
            return r4
        L7b:
            r5.invoke()
            throw r4
        L7f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r62.a(t62, lv0, s80):java.lang.Object");
    }

    public static final ad2 b(w90 w90Var, f90 f90Var, int i, th thVar, aa0 aa0Var, nv0 nv0Var, bw0 bw0Var) {
        s62 s62Var = new s62(j90.k(w90Var, f90Var), pk.b(i, thVar, null, 4, null));
        if (nv0Var != null) {
            s62Var.h0(nv0Var);
        }
        s62Var.Y0(aa0Var, s62Var, bw0Var);
        return s62Var;
    }

    public static final ad2 c(w90 w90Var, f90 f90Var, int i, bw0 bw0Var) {
        return b(w90Var, f90Var, i, th.m, aa0.m, null, bw0Var);
    }

    public static /* synthetic */ ad2 d(w90 w90Var, f90 f90Var, int i, th thVar, aa0 aa0Var, nv0 nv0Var, bw0 bw0Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f90Var = fk0.m;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            thVar = th.m;
        }
        if ((i2 & 8) != 0) {
            aa0Var = aa0.m;
        }
        if ((i2 & 16) != 0) {
            nv0Var = null;
        }
        nv0 nv0Var2 = nv0Var;
        return b(w90Var, f90Var, i, thVar, aa0Var, nv0Var2, bw0Var);
    }
}
