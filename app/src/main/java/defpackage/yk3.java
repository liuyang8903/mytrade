package defpackage;

import defpackage.xi;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class yk3 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final mc1 e(final Executor executor, final lv0 lv0Var) {
        mc1 a = xi.a(new xi.c() { // from class: vk3
            @Override // xi.c
            public final Object a(xi.a aVar) {
                b83 f;
                f = yk3.f(executor, lv0Var, aVar);
                return f;
            }
        });
        k61.d(a, "getFuture(...)");
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 f(Executor executor, final lv0 lv0Var, final xi.a aVar) {
        k61.e(aVar, "it");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        aVar.a(new Runnable() { // from class: wk3
            @Override // java.lang.Runnable
            public final void run() {
                yk3.g(atomicBoolean);
            }
        }, tf0.m);
        executor.execute(new Runnable() { // from class: xk3
            @Override // java.lang.Runnable
            public final void run() {
                yk3.h(atomicBoolean, aVar, lv0Var);
            }
        });
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AtomicBoolean atomicBoolean, xi.a aVar, lv0 lv0Var) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(lv0Var.invoke());
        } catch (Throwable th) {
            aVar.f(th);
        }
    }
}
