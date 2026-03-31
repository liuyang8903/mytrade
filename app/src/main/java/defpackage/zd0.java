package defpackage;

import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class zd0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        /* synthetic */ Object m;
        int n;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.n |= Integer.MIN_VALUE;
            return zd0.a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.s80 r4) {
        /*
            boolean r0 = r4 instanceof zd0.a
            if (r0 == 0) goto L13
            r0 = r4
            zd0$a r0 = (zd0.a) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            zd0$a r0 = new zd0$a
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.m
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2d:
            defpackage.bf2.b(r4)
            goto L52
        L31:
            defpackage.bf2.b(r4)
            r0.n = r3
            oj r4 = new oj
            s80 r2 = defpackage.l61.c(r0)
            r4.<init>(r2, r3)
            r4.E()
            java.lang.Object r4 = r4.x()
            java.lang.Object r2 = defpackage.l61.e()
            if (r4 != r2) goto L4f
            defpackage.jc0.c(r0)
        L4f:
            if (r4 != r1) goto L52
            return r1
        L52:
            r91 r4 = new r91
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd0.a(s80):java.lang.Object");
    }

    public static final Object b(long j, s80 s80Var) {
        if (j <= 0) {
            return b83.a;
        }
        oj ojVar = new oj(l61.c(s80Var), 1);
        ojVar.E();
        if (j < Long.MAX_VALUE) {
            c(ojVar.getContext()).E(j, ojVar);
        }
        Object x = ojVar.x();
        if (x == l61.e()) {
            jc0.c(s80Var);
        }
        return x == l61.e() ? x : b83.a;
    }

    public static final yd0 c(f90 f90Var) {
        f90.b c = f90Var.c(v80.b);
        yd0 yd0Var = c instanceof yd0 ? (yd0) c : null;
        return yd0Var == null ? sc0.a() : yd0Var;
    }

    public static final long d(long j) {
        boolean n = li0.n(j);
        if (n) {
            return li0.f(li0.o(j, ni0.n(999999L, pi0.n)));
        }
        if (n) {
            throw new yv1();
        }
        return 0L;
    }
}
