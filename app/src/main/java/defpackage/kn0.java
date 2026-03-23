package defpackage;

import defpackage.ps1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class kn0 {
    private final ln0 a = new ln0();
    private final ki1 b = mi1.b(false, 1, null);
    private int c = -1;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends p70 {
        Object p;
        Object q;
        /* synthetic */ Object r;
        int t;

        a(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return kn0.this.b(this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends p70 {
        Object p;
        Object q;
        Object r;
        /* synthetic */ Object s;
        int u;

        b(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            return kn0.this.c(null, this);
        }
    }

    public final ps1.b a() {
        ps1 ps1Var = (ps1) j10.Q(this.a.b());
        if (ps1Var != null && (ps1Var instanceof ps1.b)) {
            ps1.b bVar = (ps1.b) ps1Var;
            if (bVar.f() == y71.REFRESH) {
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
    public final java.lang.Object b(defpackage.n70 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof kn0.a
            if (r0 == 0) goto L13
            r0 = r9
            kn0$a r0 = (kn0.a) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            kn0$a r0 = new kn0$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.r
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.t
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r1 = r0.q
            ki1 r1 = (defpackage.ki1) r1
            java.lang.Object r0 = r0.p
            kn0 r0 = (defpackage.kn0) r0
            defpackage.g52.b(r9)
            goto L4e
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L3a:
            defpackage.g52.b(r9)
            ki1 r9 = r8.b
            r0.p = r8
            r0.q = r9
            r0.t = r3
            java.lang.Object r0 = r9.b(r4, r0)
            if (r0 != r1) goto L4c
            return r1
        L4c:
            r0 = r8
            r1 = r9
        L4e:
            ln0 r9 = r0.a     // Catch: java.lang.Throwable -> L7e
            java.util.List r9 = r9.b()     // Catch: java.lang.Throwable -> L7e
            int r0 = r0.c     // Catch: java.lang.Throwable -> L7e
            int r2 = r9.size()     // Catch: java.lang.Throwable -> L7e
            int r0 = r0 - r2
            int r0 = r0 + r3
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7e
            r3 = 10
            int r3 = defpackage.j10.q(r9, r3)     // Catch: java.lang.Throwable -> L7e
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L7e
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L7e
            r3 = 0
        L6c:
            boolean r5 = r9.hasNext()     // Catch: java.lang.Throwable -> L7e
            if (r5 == 0) goto L8d
            java.lang.Object r5 = r9.next()     // Catch: java.lang.Throwable -> L7e
            int r6 = r3 + 1
            if (r3 >= 0) goto L80
            defpackage.j10.p()     // Catch: java.lang.Throwable -> L7e
            goto L80
        L7e:
            r9 = move-exception
            goto L91
        L80:
            ps1 r5 = (defpackage.ps1) r5     // Catch: java.lang.Throwable -> L7e
            my0 r7 = new my0     // Catch: java.lang.Throwable -> L7e
            int r3 = r3 + r0
            r7.<init>(r3, r5)     // Catch: java.lang.Throwable -> L7e
            r2.add(r7)     // Catch: java.lang.Throwable -> L7e
            r3 = r6
            goto L6c
        L8d:
            r1.a(r4)
            return r2
        L91:
            r1.a(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kn0.b(n70):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.my0 r6, defpackage.n70 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kn0.b
            if (r0 == 0) goto L13
            r0 = r7
            kn0$b r0 = (kn0.b) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            kn0$b r0 = new kn0$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.s
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.u
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.r
            ki1 r6 = (defpackage.ki1) r6
            java.lang.Object r1 = r0.q
            my0 r1 = (defpackage.my0) r1
            java.lang.Object r0 = r0.p
            kn0 r0 = (defpackage.kn0) r0
            defpackage.g52.b(r7)
            r7 = r6
            r6 = r1
            goto L55
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            defpackage.g52.b(r7)
            ki1 r7 = r5.b
            r0.p = r5
            r0.q = r6
            r0.r = r7
            r0.u = r3
            java.lang.Object r0 = r7.b(r4, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r5
        L55:
            int r1 = r6.a()     // Catch: java.lang.Throwable -> L6e
            r0.c = r1     // Catch: java.lang.Throwable -> L6e
            ln0 r0 = r0.a     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r6 = r6.b()     // Catch: java.lang.Throwable -> L6e
            ps1 r6 = (defpackage.ps1) r6     // Catch: java.lang.Throwable -> L6e
            r0.a(r6)     // Catch: java.lang.Throwable -> L6e
            qu2 r6 = defpackage.qu2.a     // Catch: java.lang.Throwable -> L6e
            r7.a(r4)
            qu2 r6 = defpackage.qu2.a
            return r6
        L6e:
            r6 = move-exception
            r7.a(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kn0.c(my0, n70):java.lang.Object");
    }
}
