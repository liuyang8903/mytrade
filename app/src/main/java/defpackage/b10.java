package defpackage;

import defpackage.sf2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b10 extends sf2.b {
    private final l10 a;

    public b10(l10 l10Var) {
        k61.e(l10Var, "clock");
        this.a = l10Var;
    }

    private final long g() {
        return this.a.a() - xg3.a;
    }

    private final String h() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + g() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    @Override // sf2.b
    public void f(fw2 fw2Var) {
        k61.e(fw2Var, "db");
        super.f(fw2Var);
        fw2Var.i();
        try {
            fw2Var.r(h());
            fw2Var.J();
        } finally {
            fw2Var.P();
        }
    }
}
