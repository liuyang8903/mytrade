package defpackage;

import defpackage.mj;
import defpackage.we2;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class j23 implements Runnable {
    private final mc1 m;
    private final mj n;

    public j23(mc1 mc1Var, mj mjVar) {
        k61.e(mc1Var, "futureToObserve");
        k61.e(mjVar, "continuation");
        this.m = mc1Var;
        this.n = mjVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Throwable f;
        Object e;
        if (this.m.isCancelled()) {
            mj.a.a(this.n, null, 1, null);
            return;
        }
        try {
            mj mjVar = this.n;
            we2.a aVar = we2.n;
            e = fl3.e(this.m);
            mjVar.resumeWith(we2.b(e));
        } catch (ExecutionException e2) {
            mj mjVar2 = this.n;
            we2.a aVar2 = we2.n;
            f = fl3.f(e2);
            mjVar2.resumeWith(we2.b(bf2.a(f)));
        }
    }
}
