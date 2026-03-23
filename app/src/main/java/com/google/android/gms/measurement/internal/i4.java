package com.google.android.gms.measurement.internal;

import defpackage.kw1;
import java.lang.Thread;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class i4 implements Thread.UncaughtExceptionHandler {
    private final String a;
    final /* synthetic */ l4 b;

    public i4(l4 l4Var, String str) {
        this.b = l4Var;
        kw1.l(str);
        this.a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.b.a.b().r().b(this.a, th);
    }
}
