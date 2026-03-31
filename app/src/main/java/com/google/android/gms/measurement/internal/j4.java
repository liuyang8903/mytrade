package com.google.android.gms.measurement.internal;

import defpackage.x42;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class j4 extends FutureTask implements Comparable {
    private final long m;
    final boolean n;
    private final String o;
    final /* synthetic */ l4 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j4(l4 l4Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        AtomicLong atomicLong;
        this.p = l4Var;
        x42.l(str);
        atomicLong = l4.l;
        long andIncrement = atomicLong.getAndIncrement();
        this.m = andIncrement;
        this.o = str;
        this.n = z;
        if (andIncrement == Long.MAX_VALUE) {
            l4Var.a.b().r().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        j4 j4Var = (j4) obj;
        boolean z = this.n;
        if (z != j4Var.n) {
            return !z ? 1 : -1;
        }
        long j = this.m;
        long j2 = j4Var.m;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.p.a.b().t().b("Two tasks share the same index. index", Long.valueOf(this.m));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.p.a.b().r().b(this.o, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j4(l4 l4Var, Callable callable, boolean z, String str) {
        super(callable);
        AtomicLong atomicLong;
        this.p = l4Var;
        x42.l("Task exception on worker thread");
        atomicLong = l4.l;
        long andIncrement = atomicLong.getAndIncrement();
        this.m = andIncrement;
        this.o = "Task exception on worker thread";
        this.n = z;
        if (andIncrement == Long.MAX_VALUE) {
            l4Var.a.b().r().a("Tasks index overflow");
        }
    }
}
