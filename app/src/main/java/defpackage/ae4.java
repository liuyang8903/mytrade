package defpackage;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ae4 implements Runnable {
    final /* synthetic */ sd4 m;
    final /* synthetic */ Callable n;

    ae4(sd4 sd4Var, Callable callable) {
        this.m = sd4Var;
        this.n = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.m.p(this.n.call());
        } catch (Exception e) {
            this.m.o(e);
        } catch (Throwable th) {
            this.m.o(new RuntimeException(th));
        }
    }
}
