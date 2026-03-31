package defpackage;

import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class sc1 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements nv0 {
        final /* synthetic */ mc1 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(mc1 mc1Var) {
            super(1);
            this.m = mc1Var;
        }

        public final void a(Throwable th) {
            this.m.cancel(false);
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return b83.a;
        }
    }

    public static final Object b(mc1 mc1Var, s80 s80Var) {
        try {
            if (mc1Var.isDone()) {
                return w.n(mc1Var);
            }
            oj ojVar = new oj(l61.c(s80Var), 1);
            mc1Var.d(new k23(mc1Var, ojVar), uf0.INSTANCE);
            ojVar.f(new a(mc1Var));
            Object x = ojVar.x();
            if (x == l61.e()) {
                jc0.c(s80Var);
            }
            return x;
        } catch (ExecutionException e) {
            throw c(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable c(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        if (cause == null) {
            k61.n();
        }
        return cause;
    }
}
