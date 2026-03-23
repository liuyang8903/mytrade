package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ww3 extends yw3 {
    ww3(int i, int i2, Bundle bundle) {
        super(i, i2, bundle);
    }

    @Override // defpackage.yw3
    final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            d(null);
        } else {
            c(new ex3(4, "Invalid response to one way request", null));
        }
    }

    @Override // defpackage.yw3
    final boolean b() {
        return true;
    }
}
