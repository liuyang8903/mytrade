package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class bg1 extends rf1 {
    public static final bg1 c = new bg1();

    private bg1() {
        super(8, 9);
    }

    @Override // defpackage.rf1
    public void a(hk2 hk2Var) {
        v11.e(hk2Var, "db");
        hk2Var.o("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
    }
}
