package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class p extends n {
    private static final WeakReference g = new WeakReference(null);
    private WeakReference f;

    p(byte[] bArr) {
        super(bArr);
        this.f = g;
    }

    @Override // com.google.android.gms.common.n
    final byte[] V() {
        byte[] bArr;
        synchronized (this) {
            try {
                bArr = (byte[]) this.f.get();
                if (bArr == null) {
                    bArr = W();
                    this.f = new WeakReference(bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArr;
    }

    protected abstract byte[] W();
}
