package defpackage;

import android.database.SQLException;
import defpackage.b43;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class n32 implements b43, oc2 {
    private final l60 a;
    private final boolean b;
    private final v7 c;
    private final AtomicBoolean d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private final class a implements ci2 {
        private final ci2 m;
        private final long n;
        final /* synthetic */ n32 o;

        public a(n32 n32Var, ci2 ci2Var) {
            k61.e(ci2Var, "delegate");
            this.o = n32Var;
            this.m = ci2Var;
            this.n = l13.b();
        }

        @Override // defpackage.ci2
        public /* synthetic */ boolean F(int i) {
            return bi2.a(this, i);
        }

        @Override // defpackage.ci2
        public void I(int i, String str) {
            k61.e(str, "value");
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                this.m.I(i, str);
            } else {
                ug2.b(21, "Attempted to use statement on a different thread");
                throw new r91();
            }
        }

        @Override // defpackage.ci2
        public String Q(int i) {
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                return this.m.Q(i);
            }
            ug2.b(21, "Attempted to use statement on a different thread");
            throw new r91();
        }

        @Override // defpackage.ci2
        public void a(int i, long j) {
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                this.m.a(i, j);
            } else {
                ug2.b(21, "Attempted to use statement on a different thread");
                throw new r91();
            }
        }

        @Override // defpackage.ci2, java.lang.AutoCloseable
        public void close() {
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                this.m.close();
            } else {
                ug2.b(21, "Attempted to use statement on a different thread");
                throw new r91();
            }
        }

        @Override // defpackage.ci2
        public void d(int i, byte[] bArr) {
            k61.e(bArr, "value");
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                this.m.d(i, bArr);
            } else {
                ug2.b(21, "Attempted to use statement on a different thread");
                throw new r91();
            }
        }

        @Override // defpackage.ci2
        public void f(int i) {
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                this.m.f(i);
            } else {
                ug2.b(21, "Attempted to use statement on a different thread");
                throw new r91();
            }
        }

        @Override // defpackage.ci2
        public byte[] getBlob(int i) {
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                return this.m.getBlob(i);
            }
            ug2.b(21, "Attempted to use statement on a different thread");
            throw new r91();
        }

        @Override // defpackage.ci2
        public int getColumnCount() {
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                return this.m.getColumnCount();
            }
            ug2.b(21, "Attempted to use statement on a different thread");
            throw new r91();
        }

        @Override // defpackage.ci2
        public String getColumnName(int i) {
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                return this.m.getColumnName(i);
            }
            ug2.b(21, "Attempted to use statement on a different thread");
            throw new r91();
        }

        @Override // defpackage.ci2
        public long getLong(int i) {
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                return this.m.getLong(i);
            }
            ug2.b(21, "Attempted to use statement on a different thread");
            throw new r91();
        }

        @Override // defpackage.ci2
        public boolean isNull(int i) {
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                return this.m.isNull(i);
            }
            ug2.b(21, "Attempted to use statement on a different thread");
            throw new r91();
        }

        @Override // defpackage.ci2
        public boolean k0() {
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                return this.m.k0();
            }
            ug2.b(21, "Attempted to use statement on a different thread");
            throw new r91();
        }

        @Override // defpackage.ci2
        public void reset() {
            if (this.o.m()) {
                ug2.b(21, "Statement is recycled");
                throw new r91();
            }
            if (this.n == l13.b()) {
                this.m.reset();
            } else {
                ug2.b(21, "Attempted to use statement on a different thread");
                throw new r91();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private final class b implements a43, oc2 {
        public b() {
        }

        @Override // defpackage.oc2
        public vg2 b() {
            return n32.this.b();
        }

        @Override // defpackage.m32
        public Object c(String str, nv0 nv0Var, s80 s80Var) {
            return n32.this.c(str, nv0Var, s80Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class c {
        private final int a;
        private boolean b;

        public c(int i, boolean z) {
            this.a = i;
            this.b = z;
        }

        public final int a() {
            return this.a;
        }

        public final boolean b() {
            return this.b;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class d {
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
    static final class e extends u80 {
        Object m;
        Object n;
        Object o;
        /* synthetic */ Object p;
        int r;

        e(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return n32.this.i(null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class f extends u80 {
        Object m;
        Object n;
        boolean o;
        /* synthetic */ Object p;
        int r;

        f(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return n32.this.j(false, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class g extends u80 {
        Object m;
        Object n;
        int o;
        /* synthetic */ Object p;
        int r;

        g(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return n32.this.o(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class h extends u80 {
        Object m;
        Object n;
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        h(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return n32.this.c(null, null, this);
        }
    }

    public n32(l60 l60Var, boolean z) {
        k61.e(l60Var, "delegate");
        this.a = l60Var;
        this.b = z;
        this.c = new v7();
        this.d = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0063 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:11:0x0055, B:13:0x0063, B:19:0x0073, B:20:0x00ae, B:24:0x007d, B:25:0x0082, B:26:0x0083, B:27:0x008b, B:28:0x0093), top: B:10:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0093 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:11:0x0055, B:13:0x0063, B:19:0x0073, B:20:0x00ae, B:24:0x007d, B:25:0x0082, B:26:0x0083, B:27:0x008b, B:28:0x0093), top: B:10:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r6v14, types: [no1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(b43.a r6, defpackage.s80 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof n32.e
            if (r0 == 0) goto L13
            r0 = r7
            n32$e r0 = (n32.e) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            n32$e r0 = new n32$e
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
            b43$a r1 = (b43.a) r1
            java.lang.Object r0 = r0.m
            n32 r0 = (defpackage.n32) r0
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
            l60 r7 = r5.a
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
            v7 r1 = r0.c     // Catch: java.lang.Throwable -> L7b
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L7b
            v7 r2 = r0.c     // Catch: java.lang.Throwable -> L7b
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L7b
            if (r2 == 0) goto L93
            int[] r2 = n32.d.a     // Catch: java.lang.Throwable -> L7b
            int r6 = r6.ordinal()     // Catch: java.lang.Throwable -> L7b
            r6 = r2[r6]     // Catch: java.lang.Throwable -> L7b
            if (r6 == r3) goto L8b
            r2 = 2
            if (r6 == r2) goto L83
            r2 = 3
            if (r6 != r2) goto L7d
            l60 r6 = r0.a     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = "BEGIN EXCLUSIVE TRANSACTION"
            defpackage.ug2.a(r6, r2)     // Catch: java.lang.Throwable -> L7b
            goto Lae
        L7b:
            r6 = move-exception
            goto Lbf
        L7d:
            yv1 r6 = new yv1     // Catch: java.lang.Throwable -> L7b
            r6.<init>()     // Catch: java.lang.Throwable -> L7b
            throw r6     // Catch: java.lang.Throwable -> L7b
        L83:
            l60 r6 = r0.a     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = "BEGIN IMMEDIATE TRANSACTION"
            defpackage.ug2.a(r6, r2)     // Catch: java.lang.Throwable -> L7b
            goto Lae
        L8b:
            l60 r6 = r0.a     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = "BEGIN DEFERRED TRANSACTION"
            defpackage.ug2.a(r6, r2)     // Catch: java.lang.Throwable -> L7b
            goto Lae
        L93:
            l60 r6 = r0.a     // Catch: java.lang.Throwable -> L7b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7b
            r2.<init>()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r3 = "SAVEPOINT '"
            r2.append(r3)     // Catch: java.lang.Throwable -> L7b
            r2.append(r1)     // Catch: java.lang.Throwable -> L7b
            r3 = 39
            r2.append(r3)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L7b
            defpackage.ug2.a(r6, r2)     // Catch: java.lang.Throwable -> L7b
        Lae:
            v7 r6 = r0.c     // Catch: java.lang.Throwable -> L7b
            n32$c r0 = new n32$c     // Catch: java.lang.Throwable -> L7b
            r2 = 0
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L7b
            r6.addLast(r0)     // Catch: java.lang.Throwable -> L7b
            b83 r6 = defpackage.b83.a     // Catch: java.lang.Throwable -> L7b
            r7.e(r4)
            return r6
        Lbf:
            r7.e(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n32.i(b43$a, s80):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005a A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:11:0x0052, B:13:0x005a, B:15:0x0066, B:17:0x006c, B:19:0x0074, B:20:0x00c9, B:24:0x007e, B:25:0x009c, B:27:0x00a4, B:28:0x00ac, B:29:0x00cf, B:30:0x00d6), top: B:10:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf A[Catch: all -> 0x007c, TRY_ENTER, TryCatch #0 {all -> 0x007c, blocks: (B:11:0x0052, B:13:0x005a, B:15:0x0066, B:17:0x006c, B:19:0x0074, B:20:0x00c9, B:24:0x007e, B:25:0x009c, B:27:0x00a4, B:28:0x00ac, B:29:0x00cf, B:30:0x00d6), top: B:10:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(boolean r6, defpackage.s80 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof n32.f
            if (r0 == 0) goto L13
            r0 = r7
            n32$f r0 = (n32.f) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            n32$f r0 = new n32$f
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.p
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.r
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            boolean r6 = r0.o
            java.lang.Object r1 = r0.n
            no1 r1 = (defpackage.no1) r1
            java.lang.Object r0 = r0.m
            n32 r0 = (defpackage.n32) r0
            defpackage.bf2.b(r7)
            goto L52
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            defpackage.bf2.b(r7)
            l60 r7 = r5.a
            r0.m = r5
            r0.n = r7
            r0.o = r6
            r0.r = r3
            java.lang.Object r0 = r7.g(r4, r0)
            if (r0 != r1) goto L50
            return r1
        L50:
            r0 = r5
            r1 = r7
        L52:
            v7 r7 = r0.c     // Catch: java.lang.Throwable -> L7c
            boolean r7 = r7.isEmpty()     // Catch: java.lang.Throwable -> L7c
            if (r7 != 0) goto Lcf
            v7 r7 = r0.c     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r7 = defpackage.j20.D(r7)     // Catch: java.lang.Throwable -> L7c
            n32$c r7 = (n32.c) r7     // Catch: java.lang.Throwable -> L7c
            r2 = 39
            if (r6 == 0) goto L9c
            boolean r6 = r7.b()     // Catch: java.lang.Throwable -> L7c
            if (r6 != 0) goto L9c
            v7 r6 = r0.c     // Catch: java.lang.Throwable -> L7c
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> L7c
            if (r6 == 0) goto L7e
            l60 r6 = r0.a     // Catch: java.lang.Throwable -> L7c
            java.lang.String r7 = "END TRANSACTION"
            defpackage.ug2.a(r6, r7)     // Catch: java.lang.Throwable -> L7c
            goto Lc9
        L7c:
            r6 = move-exception
            goto Ld7
        L7e:
            l60 r6 = r0.a     // Catch: java.lang.Throwable -> L7c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7c
            r0.<init>()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r3 = "RELEASE SAVEPOINT '"
            r0.append(r3)     // Catch: java.lang.Throwable -> L7c
            int r7 = r7.a()     // Catch: java.lang.Throwable -> L7c
            r0.append(r7)     // Catch: java.lang.Throwable -> L7c
            r0.append(r2)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r7 = r0.toString()     // Catch: java.lang.Throwable -> L7c
            defpackage.ug2.a(r6, r7)     // Catch: java.lang.Throwable -> L7c
            goto Lc9
        L9c:
            v7 r6 = r0.c     // Catch: java.lang.Throwable -> L7c
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Throwable -> L7c
            if (r6 == 0) goto Lac
            l60 r6 = r0.a     // Catch: java.lang.Throwable -> L7c
            java.lang.String r7 = "ROLLBACK TRANSACTION"
            defpackage.ug2.a(r6, r7)     // Catch: java.lang.Throwable -> L7c
            goto Lc9
        Lac:
            l60 r6 = r0.a     // Catch: java.lang.Throwable -> L7c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7c
            r0.<init>()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r3 = "ROLLBACK TRANSACTION TO SAVEPOINT '"
            r0.append(r3)     // Catch: java.lang.Throwable -> L7c
            int r7 = r7.a()     // Catch: java.lang.Throwable -> L7c
            r0.append(r7)     // Catch: java.lang.Throwable -> L7c
            r0.append(r2)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r7 = r0.toString()     // Catch: java.lang.Throwable -> L7c
            defpackage.ug2.a(r6, r7)     // Catch: java.lang.Throwable -> L7c
        Lc9:
            b83 r6 = defpackage.b83.a     // Catch: java.lang.Throwable -> L7c
            r1.e(r4)
            return r6
        Lcf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L7c
            java.lang.String r7 = "Not in a transaction"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L7c
            throw r6     // Catch: java.lang.Throwable -> L7c
        Ld7:
            r1.e(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n32.j(boolean, s80):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean m() {
        return this.d.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(b43.a r10, defpackage.bw0 r11, defpackage.s80 r12) {
        /*
            Method dump skipped, instructions count: 196
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n32.o(b43$a, bw0, s80):java.lang.Object");
    }

    @Override // defpackage.b43
    public Object a(s80 s80Var) {
        if (m()) {
            ug2.b(21, "Connection is recycled");
            throw new r91();
        }
        a60 a60Var = (a60) s80Var.getContext().c(a60.n);
        if (a60Var != null && a60Var.a() == this) {
            return qg.a(!this.c.isEmpty());
        }
        ug2.b(21, "Attempted to use connection on a different coroutine");
        throw new r91();
    }

    @Override // defpackage.oc2
    public vg2 b() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r7v12, types: [no1] */
    @Override // defpackage.m32
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(java.lang.String r7, defpackage.nv0 r8, defpackage.s80 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof n32.h
            if (r0 == 0) goto L13
            r0 = r9
            n32$h r0 = (n32.h) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            n32$h r0 = new n32$h
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.q
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.s
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r7 = r0.p
            no1 r7 = (defpackage.no1) r7
            java.lang.Object r8 = r0.o
            nv0 r8 = (defpackage.nv0) r8
            java.lang.Object r1 = r0.n
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.m
            n32 r0 = (defpackage.n32) r0
            defpackage.bf2.b(r9)
            r9 = r7
            r7 = r1
            goto L77
        L3c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L44:
            defpackage.bf2.b(r9)
            boolean r9 = g(r6)
            r2 = 21
            if (r9 != 0) goto La5
            f90 r9 = r0.getContext()
            a60$a r5 = defpackage.a60.n
            f90$b r9 = r9.c(r5)
            a60 r9 = (defpackage.a60) r9
            if (r9 == 0) goto L9a
            n32 r9 = r9.a()
            if (r9 != r6) goto L9a
            l60 r9 = r6.a
            r0.m = r6
            r0.n = r7
            r0.o = r8
            r0.p = r9
            r0.s = r3
            java.lang.Object r0 = r9.g(r4, r0)
            if (r0 != r1) goto L76
            return r1
        L76:
            r0 = r6
        L77:
            n32$a r1 = new n32$a     // Catch: java.lang.Throwable -> L8d
            l60 r2 = r0.a     // Catch: java.lang.Throwable -> L8d
            ci2 r7 = r2.l0(r7)     // Catch: java.lang.Throwable -> L8d
            r1.<init>(r0, r7)     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r7 = r8.invoke(r1)     // Catch: java.lang.Throwable -> L8f
            defpackage.q9.a(r1, r4)     // Catch: java.lang.Throwable -> L8d
            r9.e(r4)
            return r7
        L8d:
            r7 = move-exception
            goto L96
        L8f:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L91
        L91:
            r8 = move-exception
            defpackage.q9.a(r1, r7)     // Catch: java.lang.Throwable -> L8d
            throw r8     // Catch: java.lang.Throwable -> L8d
        L96:
            r9.e(r4)
            throw r7
        L9a:
            java.lang.String r7 = "Attempted to use connection on a different coroutine"
            defpackage.ug2.b(r2, r7)
            r91 r7 = new r91
            r7.<init>()
            throw r7
        La5:
            java.lang.String r7 = "Connection is recycled"
            defpackage.ug2.b(r2, r7)
            r91 r7 = new r91
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n32.c(java.lang.String, nv0, s80):java.lang.Object");
    }

    @Override // defpackage.b43
    public Object d(b43.a aVar, bw0 bw0Var, s80 s80Var) {
        if (m()) {
            ug2.b(21, "Connection is recycled");
            throw new r91();
        }
        a60 a60Var = (a60) s80Var.getContext().c(a60.n);
        if (a60Var != null && a60Var.a() == this) {
            return o(aVar, bw0Var, s80Var);
        }
        ug2.b(21, "Attempted to use connection on a different coroutine");
        throw new r91();
    }

    public final l60 k() {
        return this.a;
    }

    public final boolean l() {
        return this.b;
    }

    public final void n() {
        if (this.d.compareAndSet(false, true)) {
            try {
                ug2.a(this.a, "ROLLBACK TRANSACTION");
            } catch (SQLException unused) {
            }
        }
    }
}
