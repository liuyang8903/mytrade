package defpackage;

import defpackage.z70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class bc0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends p70 {
        /* synthetic */ Object p;
        int q;

        a(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.p = obj;
            this.q |= Integer.MIN_VALUE;
            return bc0.a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.n70 r4) {
        /*
            boolean r0 = r4 instanceof bc0.a
            if (r0 == 0) goto L13
            r0 = r4
            bc0$a r0 = (bc0.a) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            bc0$a r0 = new bc0$a
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.p
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.q
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2d:
            defpackage.g52.b(r4)
            goto L52
        L31:
            defpackage.g52.b(r4)
            r0.q = r3
            xi r4 = new xi
            n70 r2 = defpackage.w11.b(r0)
            r4.<init>(r2, r3)
            r4.D()
            java.lang.Object r4 = r4.z()
            java.lang.Object r2 = defpackage.w11.c()
            if (r4 != r2) goto L4f
            defpackage.la0.c(r0)
        L4f:
            if (r4 != r1) goto L52
            return r1
        L52:
            u41 r4 = new u41
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc0.a(n70):java.lang.Object");
    }

    public static final Object b(long j, n70 n70Var) {
        if (j <= 0) {
            return qu2.a;
        }
        xi xiVar = new xi(w11.b(n70Var), 1);
        xiVar.D();
        if (j < Long.MAX_VALUE) {
            c(xiVar.e()).x(j, xiVar);
        }
        Object z = xiVar.z();
        if (z == w11.c()) {
            la0.c(n70Var);
        }
        return z == w11.c() ? z : qu2.a;
    }

    public static final ac0 c(z70 z70Var) {
        z70.b b = z70Var.b(q70.b);
        ac0 ac0Var = b instanceof ac0 ? (ac0) b : null;
        return ac0Var == null ? ua0.a() : ac0Var;
    }
}
