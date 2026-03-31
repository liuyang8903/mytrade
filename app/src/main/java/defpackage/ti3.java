package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ti3 implements qi3 {
    public static final b c = new b(null);
    private final sf2 a;
    private final fl0 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends fl0 {
        a() {
        }

        @Override // defpackage.fl0
        public /* bridge */ /* synthetic */ void a(ci2 ci2Var, Object obj) {
            he3.a(obj);
            d(ci2Var, null);
        }

        @Override // defpackage.fl0
        protected String b() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        protected void d(ci2 ci2Var, pi3 pi3Var) {
            k61.e(ci2Var, "statement");
            k61.e(pi3Var, "entity");
            throw null;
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

    public ti3(sf2 sf2Var) {
        k61.e(sf2Var, "__db");
        this.a = sf2Var;
        this.b = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 e(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            l0.k0();
            l0.close();
            return b83.a;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 f(String str, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.k0();
            l0.close();
            return b83.a;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    @Override // defpackage.qi3
    public void a(final String str) {
        k61.e(str, "workSpecId");
        final String str2 = "DELETE from WorkProgress where work_spec_id=?";
        eb0.c(this.a, false, true, new nv0() { // from class: si3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 e;
                e = ti3.e(str2, str, (vg2) obj);
                return e;
            }
        });
    }

    @Override // defpackage.qi3
    public void b() {
        final String str = "DELETE FROM WorkProgress";
        eb0.c(this.a, false, true, new nv0() { // from class: ri3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 f;
                f = ti3.f(str, (vg2) obj);
                return f;
            }
        });
    }
}
