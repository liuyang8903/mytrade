package com.google.android.gms.common;

import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class o extends n {
    private final byte[] f;

    o(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f = bArr;
    }

    @Override // com.google.android.gms.common.n
    final byte[] V() {
        return this.f;
    }
}
