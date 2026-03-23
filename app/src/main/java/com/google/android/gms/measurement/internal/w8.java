package com.google.android.gms.measurement.internal;

import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
