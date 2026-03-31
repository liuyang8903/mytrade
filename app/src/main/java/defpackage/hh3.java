package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class hh3 extends pl1 {
    public hh3() {
        super(22, 23);
    }

    @Override // defpackage.pl1
    public void a(vg2 vg2Var) {
        k61.e(vg2Var, "connection");
        ug2.a(vg2Var, "ALTER TABLE `WorkSpec` ADD COLUMN `trace_tag` TEXT DEFAULT NULL");
    }
}
