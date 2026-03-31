package com.google.android.gms.measurement.internal;

import defpackage.x42;
import defpackage.yz3;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class m3 implements Runnable {
    private final l3 m;
    private final int n;
    private final Throwable o;
    private final byte[] p;
    private final String q;
    private final Map r;

    /* synthetic */ m3(String str, l3 l3Var, int i, Throwable th, byte[] bArr, Map map, yz3 yz3Var) {
        x42.l(l3Var);
        this.m = l3Var;
        this.n = i;
        this.o = th;
        this.p = bArr;
        this.q = str;
        this.r = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.m.a(this.q, this.n, this.o, this.p, this.r);
    }
}
