package androidx.work.impl;

import defpackage.hk2;
import defpackage.rf1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class h extends rf1 {
    public h() {
        super(20, 21);
    }

    @Override // defpackage.rf1
    public void a(hk2 hk2Var) {
        hk2Var.o("ALTER TABLE `WorkSpec` ADD COLUMN `required_network_request` BLOB NOT NULL DEFAULT x''");
    }
}
