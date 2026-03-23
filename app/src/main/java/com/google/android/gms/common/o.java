package com.google.android.gms.common;

import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
