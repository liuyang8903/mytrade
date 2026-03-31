package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fa implements da {
    @Override // defpackage.da
    public void a(fw2 fw2Var) {
        k61.e(fw2Var, "db");
        fw2Var.r("UPDATE WorkSpec SET `last_enqueue_time` = -1 WHERE `last_enqueue_time` = 0");
    }

    @Override // defpackage.da
    public /* synthetic */ void b(vg2 vg2Var) {
        ca.a(this, vg2Var);
    }
}
