package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ix3 extends yw3 {
    ix3(int i, int i2, Bundle bundle) {
        super(i, i2, bundle);
    }

    @Override // defpackage.yw3
    final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        d(bundle2);
    }

    @Override // defpackage.yw3
    final boolean b() {
        return false;
    }
}
