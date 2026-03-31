package com.google.android.gms.measurement.internal;

import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class w8 implements l3 {
    final /* synthetic */ String a;
    final /* synthetic */ d9 b;

    w8(d9 d9Var, String str) {
        this.b = d9Var;
        this.a = str;
    }

    @Override // com.google.android.gms.measurement.internal.l3
    public final void a(String str, int i, Throwable th, byte[] bArr, Map map) {
        this.b.p(i, th, bArr, this.a);
    }
}
