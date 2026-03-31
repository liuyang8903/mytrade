package com.google.android.gms.measurement.internal;

import defpackage.x42;
import java.lang.Thread;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class i4 implements Thread.UncaughtExceptionHandler {
    private final String a;
    final /* synthetic */ l4 b;

    public i4(l4 l4Var, String str) {
        this.b = l4Var;
        x42.l(str);
        this.a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.b.a.b().r().b(this.a, th);
    }
}
