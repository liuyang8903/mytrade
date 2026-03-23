package androidx.work.impl;

import defpackage.hk2;
import defpackage.rf1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class e extends rf1 {
    public e() {
        super(17, 18);
    }

    @Override // defpackage.rf1
    public void a(hk2 hk2Var) {
        hk2Var.o("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
        hk2Var.o("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0");
    }
}
