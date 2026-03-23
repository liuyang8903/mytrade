package com.google.android.gms.measurement.internal;

import defpackage.kw1;
import defpackage.uj3;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class m3 implements Runnable {
    private final l3 m;
    private final int n;
    private final Throwable o;
    private final byte[] p;
    private final String q;
    private final Map r;

    /* synthetic */ m3(String str, l3 l3Var, int i, Throwable th, byte[] bArr, Map map, uj3 uj3Var) {
        kw1.l(l3Var);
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
