package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class yf1 extends rf1 {
    public static final yf1 c = new yf1();

    private yf1() {
        super(4, 5);
    }

    @Override // defpackage.rf1
    public void a(hk2 hk2Var) {
        v11.e(hk2Var, "db");
        hk2Var.o("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
        hk2Var.o("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
    }
}
