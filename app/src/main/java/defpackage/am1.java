package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class am1 extends pl1 {
    public static final am1 c = new am1();

    private am1() {
        super(8, 9);
    }

    @Override // defpackage.pl1
    public void b(fw2 fw2Var) {
        k61.e(fw2Var, "db");
        fw2Var.r("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
    }
}
