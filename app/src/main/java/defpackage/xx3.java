package defpackage;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class xx3 implements Runnable {
    final /* synthetic */ px3 m;
    final /* synthetic */ Callable n;

    xx3(px3 px3Var, Callable callable) {
        this.m = px3Var;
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
