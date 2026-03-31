package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class nk3 implements kk3 {
    public static final b c = new b(null);
    private final sf2 a;
    private final fl0 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends fl0 {
        a() {
        }

        @Override // defpackage.fl0
        protected String b() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.fl0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(ci2 ci2Var, ik3 ik3Var) {
            k61.e(ci2Var, "statement");
            k61.e(ik3Var, "entity");
            ci2Var.I(1, ik3Var.a());
            ci2Var.I(2, ik3Var.b());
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

    public nk3(sf2 sf2Var) {
        k61.e(sf2Var, "__db");
        this.a = sf2Var;
        this.b = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            ArrayList arrayList = new ArrayList();
            while (l0.k0()) {
                arrayList.add(l0.Q(0));
            }
            return arrayList;
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 g(nk3 nk3Var, ik3 ik3Var, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        nk3Var.b.c(vg2Var, ik3Var);
        return b83.a;
    }

    @Override // defpackage.kk3
    public void a(final ik3 ik3Var) {
        k61.e(ik3Var, "workTag");
        eb0.c(this.a, false, true, new nv0() { // from class: mk3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 g;
                g = nk3.g(nk3.this, ik3Var, (vg2) obj);
                return g;
            }
        });
    }

    @Override // defpackage.kk3
    public List b(final String str) {
        k61.e(str, "id");
        final String str2 = "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?";
        return (List) eb0.c(this.a, true, false, new nv0() { // from class: lk3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List f;
                f = nk3.f(str2, str, (vg2) obj);
                return f;
            }
        });
    }

    @Override // defpackage.kk3
    public /* synthetic */ void c(String str, Set set) {
        jk3.a(this, str, set);
    }
}
