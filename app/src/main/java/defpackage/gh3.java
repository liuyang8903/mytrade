package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gh3 extends pl1 {
    public gh3() {
        super(20, 21);
    }

    @Override // defpackage.pl1
    public void a(vg2 vg2Var) {
        k61.e(vg2Var, "connection");
        ug2.a(vg2Var, "ALTER TABLE `WorkSpec` ADD COLUMN `required_network_request` BLOB NOT NULL DEFAULT x''");
    }
}
