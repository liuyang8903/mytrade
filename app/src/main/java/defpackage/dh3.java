package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class dh3 extends pl1 {
    public dh3() {
        super(17, 18);
    }

    @Override // defpackage.pl1
    public void a(vg2 vg2Var) {
        k61.e(vg2Var, "connection");
        ug2.a(vg2Var, "ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
        ug2.a(vg2Var, "ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0");
    }
}
