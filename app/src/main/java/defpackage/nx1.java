package defpackage;

import defpackage.b52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class nx1 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends p70 {
        Object p;
        Object q;
        /* synthetic */ Object r;
        int s;

        a(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.r = obj;
            this.s |= Integer.MIN_VALUE;
            return nx1.a(null, null, this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements lr0 {
        final /* synthetic */ wi n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(wi wiVar) {
            super(1);
            this.n = wiVar;
        }

        public final void a(Throwable th) {
            wi wiVar = this.n;
            b52.a aVar = b52.m;
            wiVar.i(b52.a(qu2.a));
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((Throwable) obj);
            return qu2.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.px1 r4, defpackage.jr0 r5, defpackage.n70 r6) {
        /*
            boolean r0 = r6 instanceof nx1.a
            if (r0 == 0) goto L13
            r0 = r6
            nx1$a r0 = (nx1.a) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            nx1$a r0 = new nx1$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.r
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.s
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r4 = r0.q
            r5 = r4
            jr0 r5 = (defpackage.jr0) r5
            java.lang.Object r4 = r0.p
            px1 r4 = (defpackage.px1) r4
            defpackage.g52.b(r6)     // Catch: java.lang.Throwable -> L32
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
            defpackage.g52.b(r6)
            z70 r6 = r0.e()
            t21$b r2 = defpackage.t21.d
            z70$b r6 = r6.b(r2)
            if (r6 != r4) goto L7f
            r0.p = r4     // Catch: java.lang.Throwable -> L32
            r0.q = r5     // Catch: java.lang.Throwable -> L32
            r0.s = r3     // Catch: java.lang.Throwable -> L32
            xi r6 = new xi     // Catch: java.lang.Throwable -> L32
            n70 r2 = defpackage.w11.b(r0)     // Catch: java.lang.Throwable -> L32
            r6.<init>(r2, r3)     // Catch: java.lang.Throwable -> L32
            r6.D()     // Catch: java.lang.Throwable -> L32
            nx1$b r2 = new nx1$b     // Catch: java.lang.Throwable -> L32
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L32
            r4.d(r2)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r4 = r6.z()     // Catch: java.lang.Throwable -> L32
            java.lang.Object r6 = defpackage.w11.c()     // Catch: java.lang.Throwable -> L32
            if (r4 != r6) goto L72
            defpackage.la0.c(r0)     // Catch: java.lang.Throwable -> L32
        L72:
            if (r4 != r1) goto L75
            return r1
        L75:
            r5.b()
            qu2 r4 = defpackage.qu2.a
            return r4
        L7b:
            r5.b()
            throw r4
        L7f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx1.a(px1, jr0, n70):java.lang.Object");
    }

    public static final k32 b(l80 l80Var, z70 z70Var, int i, jh jhVar, p80 p80Var, lr0 lr0Var, zr0 zr0Var) {
        ox1 ox1Var = new ox1(a80.e(l80Var, z70Var), xj.b(i, jhVar, null, 4, null));
        if (lr0Var != null) {
            ox1Var.c0(lr0Var);
        }
        ox1Var.W0(p80Var, ox1Var, zr0Var);
        return ox1Var;
    }

    public static final k32 c(l80 l80Var, z70 z70Var, int i, zr0 zr0Var) {
        return b(l80Var, z70Var, i, jh.SUSPEND, p80.DEFAULT, null, zr0Var);
    }

    public static /* synthetic */ k32 d(l80 l80Var, z70 z70Var, int i, jh jhVar, p80 p80Var, lr0 lr0Var, zr0 zr0Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z70Var = sh0.m;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            jhVar = jh.SUSPEND;
        }
        if ((i2 & 8) != 0) {
            p80Var = p80.DEFAULT;
        }
        if ((i2 & 16) != 0) {
            lr0Var = null;
        }
        lr0 lr0Var2 = lr0Var;
        return b(l80Var, z70Var, i, jhVar, p80Var, lr0Var2, zr0Var);
    }
}
