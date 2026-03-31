package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class g52 implements d52 {
    public static final b c = new b(null);
    private final sf2 a;
    private final fl0 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends fl0 {
        a() {
        }

        @Override // defpackage.fl0
        protected String b() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.fl0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(ci2 ci2Var, c52 c52Var) {
            k61.e(ci2Var, "statement");
            k61.e(c52Var, "entity");
            ci2Var.I(1, c52Var.a());
            Long b = c52Var.b();
            if (b == null) {
                ci2Var.f(2);
            } else {
                ci2Var.a(2, b.longValue());
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        public final List a() {
            return j20.j();
        }

        private b() {
        }
    }

    public g52(sf2 sf2Var) {
        k61.e(sf2Var, "__db");
        this.a = sf2Var;
        this.b = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long e(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            Long l = null;
            if (l0.k0() && !l0.isNull(0)) {
                l = Long.valueOf(l0.getLong(0));
            }
            return l;
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 f(g52 g52Var, c52 c52Var, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        g52Var.b.c(vg2Var, c52Var);
        return b83.a;
    }

    @Override // defpackage.d52
    public Long a(final String str) {
        k61.e(str, "key");
        final String str2 = "SELECT long_value FROM Preference where `key`=?";
        return (Long) eb0.c(this.a, true, false, new nv0() { // from class: f52
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                Long e;
                e = g52.e(str2, str, (vg2) obj);
                return e;
            }
        });
    }

    @Override // defpackage.d52
    public void b(final c52 c52Var) {
        k61.e(c52Var, "preference");
        eb0.c(this.a, false, true, new nv0() { // from class: e52
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 f;
                f = g52.f(g52.this, c52Var, (vg2) obj);
                return f;
            }
        });
    }
}
