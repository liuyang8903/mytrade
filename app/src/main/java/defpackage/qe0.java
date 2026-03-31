package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class qe0 implements le0 {
    public static final b c = new b(null);
    private final sf2 a;
    private final fl0 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends fl0 {
        a() {
        }

        @Override // defpackage.fl0
        protected String b() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.fl0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(ci2 ci2Var, he0 he0Var) {
            k61.e(ci2Var, "statement");
            k61.e(he0Var, "entity");
            ci2Var.I(1, he0Var.b());
            ci2Var.I(2, he0Var.a());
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

    public qe0(sf2 sf2Var) {
        k61.e(sf2Var, "__db");
        this.a = sf2Var;
        this.b = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i(String str, String str2, vg2 vg2Var) {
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
    public static final boolean j(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            boolean z = false;
            if (l0.k0()) {
                z = ((int) l0.getLong(0)) != 0;
            }
            return z;
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            boolean z = false;
            if (l0.k0()) {
                z = ((int) l0.getLong(0)) != 0;
            }
            return z;
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 l(qe0 qe0Var, he0 he0Var, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        qe0Var.b.c(vg2Var, he0Var);
        return b83.a;
    }

    @Override // defpackage.le0
    public List a(final String str) {
        k61.e(str, "id");
        final String str2 = "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?";
        return (List) eb0.c(this.a, true, false, new nv0() { // from class: oe0
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List i;
                i = qe0.i(str2, str, (vg2) obj);
                return i;
            }
        });
    }

    @Override // defpackage.le0
    public boolean b(final String str) {
        k61.e(str, "id");
        final String str2 = "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)";
        return ((Boolean) eb0.c(this.a, true, false, new nv0() { // from class: pe0
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                boolean j;
                j = qe0.j(str2, str, (vg2) obj);
                return Boolean.valueOf(j);
            }
        })).booleanValue();
    }

    @Override // defpackage.le0
    public void c(final he0 he0Var) {
        k61.e(he0Var, "dependency");
        eb0.c(this.a, false, true, new nv0() { // from class: me0
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 l;
                l = qe0.l(qe0.this, he0Var, (vg2) obj);
                return l;
            }
        });
    }

    @Override // defpackage.le0
    public boolean d(final String str) {
        k61.e(str, "id");
        final String str2 = "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?";
        return ((Boolean) eb0.c(this.a, true, false, new nv0() { // from class: ne0
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                boolean k;
                k = qe0.k(str2, str, (vg2) obj);
                return Boolean.valueOf(k);
            }
        })).booleanValue();
    }
}
