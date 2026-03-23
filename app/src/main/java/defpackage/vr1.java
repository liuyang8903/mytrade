package defpackage;

import defpackage.hi;
import defpackage.rr1;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class vr1 {
    public static final rr1 c(final yq2 yq2Var, final String str, final Executor executor, final jr0 jr0Var) {
        v11.e(yq2Var, "tracer");
        v11.e(str, "label");
        v11.e(executor, "executor");
        v11.e(jr0Var, "block");
        final gi1 gi1Var = new gi1(rr1.b);
        j71 a = hi.a(new hi.c() { // from class: tr1
            @Override // hi.c
            public final Object a(hi.a aVar) {
                qu2 d;
                d = vr1.d(executor, yq2Var, str, jr0Var, gi1Var, aVar);
                return d;
            }
        });
        v11.d(a, "getFuture { completer ->…}\n            }\n        }");
        return new sr1(gi1Var, a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 d(Executor executor, final yq2 yq2Var, final String str, final jr0 jr0Var, final gi1 gi1Var, final hi.a aVar) {
        v11.e(aVar, "completer");
        executor.execute(new Runnable() { // from class: ur1
            @Override // java.lang.Runnable
            public final void run() {
                vr1.e(yq2.this, str, jr0Var, gi1Var, aVar);
            }
        });
        return qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(yq2 yq2Var, String str, jr0 jr0Var, gi1 gi1Var, hi.a aVar) {
        boolean isEnabled = yq2Var.isEnabled();
        if (isEnabled) {
            try {
                yq2Var.a(str);
            } finally {
                if (isEnabled) {
                    yq2Var.b();
                }
            }
        }
        try {
            jr0Var.b();
            rr1.b.c cVar = rr1.a;
            gi1Var.n(cVar);
            aVar.c(cVar);
        } catch (Throwable th) {
            gi1Var.n(new rr1.b.a(th));
            aVar.f(th);
        }
        qu2 qu2Var = qu2.a;
    }
}
