package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class tf1 extends rf1 {
    public static final tf1 c = new tf1();

    private tf1() {
        super(12, 13);
    }

    @Override // defpackage.rf1
    public void a(hk2 hk2Var) {
        v11.e(hk2Var, "db");
        hk2Var.o("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        hk2Var.o("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
