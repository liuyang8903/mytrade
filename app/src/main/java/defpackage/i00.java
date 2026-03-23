package defpackage;

import defpackage.t52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class i00 extends t52.b {
    private final s00 a;

    public i00(s00 s00Var) {
        v11.e(s00Var, "clock");
        this.a = s00Var;
    }

    private final long d() {
        return this.a.a() - r23.a;
    }

    private final String e() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + d() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    @Override // t52.b
    public void c(hk2 hk2Var) {
        v11.e(hk2Var, "db");
        super.c(hk2Var);
        hk2Var.f();
        try {
            hk2Var.o(e());
            hk2Var.B();
        } finally {
            hk2Var.K();
        }
    }
}
