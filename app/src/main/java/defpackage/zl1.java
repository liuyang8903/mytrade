package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zl1 extends pl1 {
    public static final zl1 c = new zl1();

    private zl1() {
        super(7, 8);
    }

    @Override // defpackage.pl1
    public void b(fw2 fw2Var) {
        k61.e(fw2Var, "db");
        fw2Var.r("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
    }
}
