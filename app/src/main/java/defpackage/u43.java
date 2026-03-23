package defpackage;

import defpackage.hi;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class u43 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final j71 e(final Executor executor, final jr0 jr0Var) {
        j71 a = hi.a(new hi.c() { // from class: r43
            @Override // hi.c
            public final Object a(hi.a aVar) {
                qu2 f;
                f = u43.f(executor, jr0Var, aVar);
                return f;
            }
        });
        v11.d(a, "getFuture {\n        val …        }\n        }\n    }");
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 f(Executor executor, final jr0 jr0Var, final hi.a aVar) {
        v11.e(aVar, "it");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        aVar.a(new Runnable() { // from class: s43
            @Override // java.lang.Runnable
            public final void run() {
                u43.g(atomicBoolean);
            }
        }, qd0.INSTANCE);
        executor.execute(new Runnable() { // from class: t43
            @Override // java.lang.Runnable
            public final void run() {
                u43.h(atomicBoolean, aVar, jr0Var);
            }
        });
        return qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AtomicBoolean atomicBoolean, hi.a aVar, jr0 jr0Var) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(jr0Var.b());
        } catch (Throwable th) {
            aVar.f(th);
        }
    }
}
