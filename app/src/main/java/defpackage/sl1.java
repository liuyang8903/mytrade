package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class sl1 extends pl1 {
    public static final sl1 c = new sl1();

    private sl1() {
        super(12, 13);
    }

    @Override // defpackage.pl1
    public void b(fw2 fw2Var) {
        k61.e(fw2Var, "db");
        fw2Var.r("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        fw2Var.r("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
