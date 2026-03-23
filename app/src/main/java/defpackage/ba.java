package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ba implements v40 {
    public static final v40 a = new ba();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a implements xo1 {
        static final a a = new a();
        private static final yl0 b = yl0.a("window").b(x8.b().c(1).a()).a();
        private static final yl0 c = yl0.a("logSourceMetrics").b(x8.b().c(2).a()).a();
        private static final yl0 d = yl0.a("globalMetrics").b(x8.b().c(3).a()).a();
        private static final yl0 e = yl0.a("appNamespace").b(x8.b().c(4).a()).a();

        private a() {
        }

        @Override // defpackage.xo1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(l00 l00Var, yo1 yo1Var) {
            yo1Var.a(b, l00Var.d());
            yo1Var.a(c, l00Var.c());
            yo1Var.a(d, l00Var.b());
            yo1Var.a(e, l00Var.a());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class b implements xo1 {
        static final b a = new b();
        private static final yl0 b = yl0.a("storageMetrics").b(x8.b().c(1).a()).a();

        private b() {
        }

        @Override // defpackage.xo1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(it0 it0Var, yo1 yo1Var) {
            yo1Var.a(b, it0Var.a());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class c implements xo1 {
        static final c a = new c();
        private static final yl0 b = yl0.a("eventsDroppedCount").b(x8.b().c(1).a()).a();
        private static final yl0 c = yl0.a("reason").b(x8.b().c(3).a()).a();

        private c() {
        }

        @Override // defpackage.xo1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(v81 v81Var, yo1 yo1Var) {
            yo1Var.e(b, v81Var.a());
            yo1Var.a(c, v81Var.b());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class d implements xo1 {
        static final d a = new d();
        private static final yl0 b = yl0.a("logSource").b(x8.b().c(1).a()).a();
        private static final yl0 c = yl0.a("logEventDropped").b(x8.b().c(2).a()).a();

        private d() {
        }

        @Override // defpackage.xo1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(c91 c91Var, yo1 yo1Var) {
            yo1Var.a(b, c91Var.b());
            yo1Var.a(c, c91Var.a());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class e implements xo1 {
        static final e a = new e();
        private static final yl0 b = yl0.d("clientMetrics");

        private e() {
        }

        @Override // defpackage.xo1
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            g03.a(obj);
            b(null, (yo1) obj2);
        }

        public void b(ey1 ey1Var, yo1 yo1Var) {
            throw null;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class f implements xo1 {
        static final f a = new f();
        private static final yl0 b = yl0.a("currentCacheSizeBytes").b(x8.b().c(1).a()).a();
        private static final yl0 c = yl0.a("maxCacheSizeBytes").b(x8.b().c(2).a()).a();

        private f() {
        }

        @Override // defpackage.xo1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(li2 li2Var, yo1 yo1Var) {
            yo1Var.e(b, li2Var.a());
            yo1Var.e(c, li2Var.b());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class g implements xo1 {
        static final g a = new g();
        private static final yl0 b = yl0.a("startMs").b(x8.b().c(1).a()).a();
        private static final yl0 c = yl0.a("endMs").b(x8.b().c(2).a()).a();

        private g() {
        }

        @Override // defpackage.xo1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(tp2 tp2Var, yo1 yo1Var) {
            yo1Var.e(b, tp2Var.b());
            yo1Var.e(c, tp2Var.a());
        }
    }

    private ba() {
    }

    @Override // defpackage.v40
    public void a(fi0 fi0Var) {
        fi0Var.a(ey1.class, e.a);
        fi0Var.a(l00.class, a.a);
        fi0Var.a(tp2.class, g.a);
        fi0Var.a(c91.class, d.a);
        fi0Var.a(v81.class, c.a);
        fi0Var.a(it0.class, b.a);
        fi0Var.a(li2.class, f.a);
    }
}
