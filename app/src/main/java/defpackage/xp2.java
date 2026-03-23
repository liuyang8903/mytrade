package defpackage;

import defpackage.b52;
import defpackage.wi;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class xp2 implements Runnable {
    private final j71 m;
    private final wi n;

    public xp2(j71 j71Var, wi wiVar) {
        v11.e(j71Var, "futureToObserve");
        v11.e(wiVar, "continuation");
        this.m = j71Var;
        this.n = wiVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Throwable f;
        Object e;
        if (this.m.isCancelled()) {
            wi.a.a(this.n, null, 1, null);
            return;
        }
        try {
            wi wiVar = this.n;
            b52.a aVar = b52.m;
            e = a53.e(this.m);
            wiVar.i(b52.a(e));
        } catch (ExecutionException e2) {
            wi wiVar2 = this.n;
            b52.a aVar2 = b52.m;
            f = a53.f(e2);
            wiVar2.i(b52.a(g52.a(f)));
        }
    }
}
