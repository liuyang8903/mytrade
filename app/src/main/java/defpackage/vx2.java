package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class vx2 implements qx2 {
    public static final b c = new b(null);
    private final sf2 a;
    private final fl0 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends fl0 {
        a() {
        }

        @Override // defpackage.fl0
        protected String b() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.fl0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(ci2 ci2Var, ox2 ox2Var) {
            k61.e(ci2Var, "statement");
            k61.e(ox2Var, "entity");
            ci2Var.I(1, ox2Var.a);
            ci2Var.a(2, ox2Var.a());
            ci2Var.a(3, ox2Var.c);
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

    public vx2(sf2 sf2Var) {
        k61.e(sf2Var, "__db");
        this.a = sf2Var;
        this.b = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ox2 j(String str, String str2, int i, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            l0.a(2, i);
            return l0.k0() ? new ox2(l0.Q(di2.d(l0, "work_spec_id")), (int) l0.getLong(di2.d(l0, "generation")), (int) l0.getLong(di2.d(l0, "system_id"))) : null;
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k(String str, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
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
    public static final b83 l(vx2 vx2Var, ox2 ox2Var, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        vx2Var.b.c(vg2Var, ox2Var);
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 m(String str, String str2, vg2 vg2Var) {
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

    @Override // defpackage.qx2
    public List a() {
        final String str = "SELECT DISTINCT work_spec_id FROM SystemIdInfo";
        return (List) eb0.c(this.a, true, false, new nv0() { // from class: sx2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List k;
                k = vx2.k(str, (vg2) obj);
                return k;
            }
        });
    }

    @Override // defpackage.qx2
    public /* synthetic */ ox2 b(uh3 uh3Var) {
        return px2.a(this, uh3Var);
    }

    @Override // defpackage.qx2
    public void c(final ox2 ox2Var) {
        k61.e(ox2Var, "systemIdInfo");
        eb0.c(this.a, false, true, new nv0() { // from class: rx2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 l;
                l = vx2.l(vx2.this, ox2Var, (vg2) obj);
                return l;
            }
        });
    }

    @Override // defpackage.qx2
    public void d(final String str) {
        k61.e(str, "workSpecId");
        final String str2 = "DELETE FROM SystemIdInfo where work_spec_id=?";
        eb0.c(this.a, false, true, new nv0() { // from class: ux2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 m;
                m = vx2.m(str2, str, (vg2) obj);
                return m;
            }
        });
    }

    @Override // defpackage.qx2
    public ox2 e(final String str, final int i) {
        k61.e(str, "workSpecId");
        final String str2 = "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?";
        return (ox2) eb0.c(this.a, true, false, new nv0() { // from class: tx2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                ox2 j;
                j = vx2.j(str2, str, i, (vg2) obj);
                return j;
            }
        });
    }
}
