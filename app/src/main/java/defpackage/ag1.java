package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ag1 extends rf1 {
    public static final ag1 c = new ag1();

    private ag1() {
        super(7, 8);
    }

    @Override // defpackage.rf1
    public void a(hk2 hk2Var) {
        v11.e(hk2Var, "db");
        hk2Var.o("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
    }
}
