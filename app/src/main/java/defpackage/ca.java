package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ca implements v40 {
    public static final v40 a = new ca();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a implements xo1 {
        static final a a = new a();
        private static final yl0 b = yl0.a("projectNumber").b(x8.b().c(1).a()).a();
        private static final yl0 c = yl0.a("messageId").b(x8.b().c(2).a()).a();
        private static final yl0 d = yl0.a("instanceId").b(x8.b().c(3).a()).a();
        private static final yl0 e = yl0.a("messageType").b(x8.b().c(4).a()).a();
        private static final yl0 f = yl0.a("sdkPlatform").b(x8.b().c(5).a()).a();
        private static final yl0 g = yl0.a("packageName").b(x8.b().c(6).a()).a();
        private static final yl0 h = yl0.a("collapseKey").b(x8.b().c(7).a()).a();
        private static final yl0 i = yl0.a("priority").b(x8.b().c(8).a()).a();
        private static final yl0 j = yl0.a("ttl").b(x8.b().c(9).a()).a();
        private static final yl0 k = yl0.a("topic").b(x8.b().c(10).a()).a();
        private static final yl0 l = yl0.a("bulkId").b(x8.b().c(11).a()).a();
        private static final yl0 m = yl0.a("event").b(x8.b().c(12).a()).a();
        private static final yl0 n = yl0.a("analyticsLabel").b(x8.b().c(13).a()).a();
        private static final yl0 o = yl0.a("campaignId").b(x8.b().c(14).a()).a();
        private static final yl0 p = yl0.a("composerLabel").b(x8.b().c(15).a()).a();

        private a() {
        }

        @Override // defpackage.xo1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(re1 re1Var, yo1 yo1Var) {
            yo1Var.e(b, re1Var.l());
            yo1Var.a(c, re1Var.h());
            yo1Var.a(d, re1Var.g());
            yo1Var.a(e, re1Var.i());
            yo1Var.a(f, re1Var.m());
            yo1Var.a(g, re1Var.j());
            yo1Var.a(h, re1Var.d());
            yo1Var.d(i, re1Var.k());
            yo1Var.d(j, re1Var.o());
            yo1Var.a(k, re1Var.n());
            yo1Var.e(l, re1Var.b());
            yo1Var.a(m, re1Var.f());
            yo1Var.a(n, re1Var.a());
            yo1Var.e(o, re1Var.c());
            yo1Var.a(p, re1Var.e());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class b implements xo1 {
        static final b a = new b();
        private static final yl0 b = yl0.a("messagingClientEvent").b(x8.b().c(1).a()).a();

        private b() {
        }

        @Override // defpackage.xo1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(se1 se1Var, yo1 yo1Var) {
            yo1Var.a(b, se1Var.a());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class c implements xo1 {
        static final c a = new c();
        private static final yl0 b = yl0.d("messagingClientEventExtension");

        private c() {
        }

        @Override // defpackage.xo1
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            g03.a(obj);
            b(null, (yo1) obj2);
        }

        public void b(dy1 dy1Var, yo1 yo1Var) {
            throw null;
        }
    }

    private ca() {
    }

    @Override // defpackage.v40
    public void a(fi0 fi0Var) {
        fi0Var.a(dy1.class, c.a);
        fi0Var.a(se1.class, b.a);
        fi0Var.a(re1.class, a.a);
    }
}
