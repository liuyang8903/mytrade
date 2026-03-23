package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
