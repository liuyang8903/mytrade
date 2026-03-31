package defpackage;

import defpackage.rz1;
import defpackage.xi;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class vz1 {
    public static final rz1 c(final k33 k33Var, final String str, final Executor executor, final lv0 lv0Var) {
        k61.e(k33Var, "tracer");
        k61.e(str, "label");
        k61.e(executor, "executor");
        k61.e(lv0Var, "block");
        final ho1 ho1Var = new ho1(rz1.b);
        mc1 a = xi.a(new xi.c() { // from class: tz1
            @Override // xi.c
            public final Object a(xi.a aVar) {
                b83 d;
                d = vz1.d(executor, k33Var, str, lv0Var, ho1Var, aVar);
                return d;
            }
        });
        k61.d(a, "getFuture(...)");
        return new sz1(ho1Var, a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 d(Executor executor, final k33 k33Var, final String str, final lv0 lv0Var, final ho1 ho1Var, final xi.a aVar) {
        k61.e(aVar, "completer");
        executor.execute(new Runnable() { // from class: uz1
            @Override // java.lang.Runnable
            public final void run() {
                vz1.e(k33.this, str, lv0Var, ho1Var, aVar);
            }
        });
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(k33 k33Var, String str, lv0 lv0Var, ho1 ho1Var, xi.a aVar) {
        boolean isEnabled = k33Var.isEnabled();
        if (isEnabled) {
            try {
                k33Var.a(str);
            } finally {
                if (isEnabled) {
                    k33Var.b();
                }
            }
        }
        try {
            lv0Var.invoke();
            rz1.b.c cVar = rz1.a;
            ho1Var.n(cVar);
            aVar.c(cVar);
        } catch (Throwable th) {
            ho1Var.n(new rz1.b.a(th));
            aVar.f(th);
        }
        b83 b83Var = b83.a;
    }
}
