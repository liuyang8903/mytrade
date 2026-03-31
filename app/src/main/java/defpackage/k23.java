package defpackage;

import defpackage.mj;
import defpackage.we2;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class k23 implements Runnable {
    private final mc1 m;
    private final mj n;

    public k23(mc1 mc1Var, mj mjVar) {
        k61.f(mc1Var, "futureToObserve");
        k61.f(mjVar, "continuation");
        this.m = mc1Var;
        this.n = mjVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Throwable c;
        if (this.m.isCancelled()) {
            mj.a.a(this.n, null, 1, null);
            return;
        }
        try {
            mj mjVar = this.n;
            we2.a aVar = we2.n;
            mjVar.resumeWith(we2.b(w.n(this.m)));
        } catch (ExecutionException e) {
            mj mjVar2 = this.n;
            c = sc1.c(e);
            we2.a aVar2 = we2.n;
            mjVar2.resumeWith(we2.b(bf2.a(c)));
        }
    }
}
