package defpackage;

import defpackage.li0;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h60 implements c60 {
    private final xg2 m;
    private final k32 n;
    private final k32 o;
    private final ThreadLocal p;
    private final AtomicBoolean q;
    private long r;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        Object r;
        boolean s;
        /* synthetic */ Object t;
        int v;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            return h60.this.N(false, null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;
        final /* synthetic */ bw0 o;
        final /* synthetic */ n32 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(bw0 bw0Var, n32 n32Var, s80 s80Var) {
            super(2, s80Var);
            this.o = bw0Var;
            this.p = n32Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new b(this.o, this.p, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                return obj;
            }
            bf2.b(obj);
            bw0 bw0Var = this.o;
            n32 n32Var = this.p;
            this.n = 1;
            Object invoke = bw0Var.invoke(n32Var, this);
            return invoke == e ? e : invoke;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;
        final /* synthetic */ bw0 o;
        final /* synthetic */ hd2 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(bw0 bw0Var, hd2 hd2Var, s80 s80Var) {
            super(2, s80Var);
            this.o = bw0Var;
            this.p = hd2Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new c(this.o, this.p, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                return obj;
            }
            bf2.b(obj);
            bw0 bw0Var = this.o;
            Object obj2 = this.p.m;
            this.n = 1;
            Object invoke = bw0Var.invoke(obj2, this);
            return invoke == e ? e : invoke;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((c) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public h60(final xg2 xg2Var, final String str) {
        k61.e(xg2Var, "driver");
        k61.e(str, "fileName");
        this.p = new ThreadLocal();
        this.q = new AtomicBoolean(false);
        li0.a aVar = li0.m;
        this.r = ni0.m(30, pi0.q);
        this.m = xg2Var;
        k32 k32Var = new k32(1, new lv0() { // from class: f60
            @Override // defpackage.lv0
            public final Object invoke() {
                vg2 g;
                g = h60.g(xg2.this, str);
                return g;
            }
        });
        this.n = k32Var;
        this.o = k32Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final vg2 g(xg2 xg2Var, String str) {
        return xg2Var.a(str);
    }

    private final boolean isClosed() {
        return this.q.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final vg2 j(xg2 xg2Var, String str) {
        vg2 a2 = xg2Var.a(str);
        ug2.a(a2, "PRAGMA query_only = 1");
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final vg2 l(xg2 xg2Var, String str) {
        return xg2Var.a(str);
    }

    private final f90 q(n32 n32Var) {
        return new a60(n32Var).U(l13.a(this.p, n32Var));
    }

    private final Void t(boolean z) {
        String str = z ? "reader" : "writer";
        StringBuilder sb = new StringBuilder();
        sb.append("Timed out attempting to acquire a " + str + " connection.");
        sb.append('\n');
        sb.append('\n');
        sb.append("Writer pool:");
        sb.append('\n');
        this.o.c(sb);
        sb.append("Reader pool:");
        sb.append('\n');
        this.n.c(sb);
        ug2.b(5, sb.toString());
        throw new r91();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0194 A[Catch: all -> 0x01a5, TRY_LEAVE, TryCatch #3 {all -> 0x01a5, blocks: (B:17:0x018e, B:19:0x0194), top: B:16:0x018e }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014c A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:48:0x0138, B:50:0x014c, B:54:0x015c, B:55:0x0165, B:59:0x016f, B:63:0x01a6, B:64:0x01ad, B:65:0x01ae, B:66:0x01af, B:67:0x01b7), top: B:47:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01af A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:48:0x0138, B:50:0x014c, B:54:0x015c, B:55:0x0165, B:59:0x016f, B:63:0x01a6, B:64:0x01ad, B:65:0x01ae, B:66:0x01af, B:67:0x01b7), top: B:47:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // defpackage.c60
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object N(boolean r18, defpackage.bw0 r19, defpackage.s80 r20) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h60.N(boolean, bw0, s80):java.lang.Object");
    }

    @Override // defpackage.c60, java.lang.AutoCloseable
    public void close() {
        if (this.q.compareAndSet(false, true)) {
            this.n.b();
            this.o.b();
        }
    }

    public h60(final xg2 xg2Var, final String str, int i, int i2) {
        k61.e(xg2Var, "driver");
        k61.e(str, "fileName");
        this.p = new ThreadLocal();
        this.q = new AtomicBoolean(false);
        li0.a aVar = li0.m;
        this.r = ni0.m(30, pi0.q);
        if (i <= 0) {
            throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
        }
        if (i2 > 0) {
            this.m = xg2Var;
            this.n = new k32(i, new lv0() { // from class: d60
                @Override // defpackage.lv0
                public final Object invoke() {
                    vg2 j;
                    j = h60.j(xg2.this, str);
                    return j;
                }
            });
            this.o = new k32(i2, new lv0() { // from class: e60
                @Override // defpackage.lv0
                public final Object invoke() {
                    vg2 l;
                    l = h60.l(xg2.this, str);
                    return l;
                }
            });
            return;
        }
        throw new IllegalArgumentException("Maximum number of writers must be greater than 0");
    }
}
