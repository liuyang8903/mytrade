package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ha implements t50 {
    public static final t50 a = new ha();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a implements ww1 {
        static final a a = new a();
        private static final uo0 b = uo0.a("projectNumber").b(u8.b().c(1).a()).a();
        private static final uo0 c = uo0.a("messageId").b(u8.b().c(2).a()).a();
        private static final uo0 d = uo0.a("instanceId").b(u8.b().c(3).a()).a();
        private static final uo0 e = uo0.a("messageType").b(u8.b().c(4).a()).a();
        private static final uo0 f = uo0.a("sdkPlatform").b(u8.b().c(5).a()).a();
        private static final uo0 g = uo0.a("packageName").b(u8.b().c(6).a()).a();
        private static final uo0 h = uo0.a("collapseKey").b(u8.b().c(7).a()).a();
        private static final uo0 i = uo0.a("priority").b(u8.b().c(8).a()).a();
        private static final uo0 j = uo0.a("ttl").b(u8.b().c(9).a()).a();
        private static final uo0 k = uo0.a("topic").b(u8.b().c(10).a()).a();
        private static final uo0 l = uo0.a("bulkId").b(u8.b().c(11).a()).a();
        private static final uo0 m = uo0.a("event").b(u8.b().c(12).a()).a();
        private static final uo0 n = uo0.a("analyticsLabel").b(u8.b().c(13).a()).a();
        private static final uo0 o = uo0.a("campaignId").b(u8.b().c(14).a()).a();
        private static final uo0 p = uo0.a("composerLabel").b(u8.b().c(15).a()).a();

        private a() {
        }

        @Override // defpackage.ww1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(pk1 pk1Var, xw1 xw1Var) {
            xw1Var.e(b, pk1Var.l());
            xw1Var.a(c, pk1Var.h());
            xw1Var.a(d, pk1Var.g());
            xw1Var.a(e, pk1Var.i());
            xw1Var.a(f, pk1Var.m());
            xw1Var.a(g, pk1Var.j());
            xw1Var.a(h, pk1Var.d());
            xw1Var.d(i, pk1Var.k());
            xw1Var.d(j, pk1Var.o());
            xw1Var.a(k, pk1Var.n());
            xw1Var.e(l, pk1Var.b());
            xw1Var.a(m, pk1Var.f());
            xw1Var.a(n, pk1Var.a());
            xw1Var.e(o, pk1Var.c());
            xw1Var.a(p, pk1Var.e());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b implements ww1 {
        static final b a = new b();
        private static final uo0 b = uo0.a("messagingClientEvent").b(u8.b().c(1).a()).a();

        private b() {
        }

        @Override // defpackage.ww1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(qk1 qk1Var, xw1 xw1Var) {
            xw1Var.a(b, qk1Var.a());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class c implements ww1 {
        static final c a = new c();
        private static final uo0 b = uo0.d("messagingClientEventExtension");

        private c() {
        }

        @Override // defpackage.ww1
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            he3.a(obj);
            b(null, (xw1) obj2);
        }

        public void b(l72 l72Var, xw1 xw1Var) {
            throw null;
        }
    }

    private ha() {
    }

    @Override // defpackage.t50
    public void a(sk0 sk0Var) {
        sk0Var.a(l72.class, c.a);
        sk0Var.a(qk1.class, b.a);
        sk0Var.a(pk1.class, a.a);
    }
}
