package androidx.work.impl;

import defpackage.hk2;
import defpackage.rf1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class f extends rf1 {
    public f() {
        super(18, 19);
    }

    @Override // defpackage.rf1
    public void a(hk2 hk2Var) {
        hk2Var.o("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
