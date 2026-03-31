package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class zc4 extends bd4 {
    zc4(int i, int i2, Bundle bundle) {
        super(i, i2, bundle);
    }

    @Override // defpackage.bd4
    final void a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            d(null);
        } else {
            c(new hd4(4, "Invalid response to one way request", null));
        }
    }

    @Override // defpackage.bd4
    final boolean b() {
        return true;
    }
}
