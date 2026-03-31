package defpackage;

import androidx.work.c;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class fl3 {
    private static final String a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a implements nv0 {
        final /* synthetic */ c m;
        final /* synthetic */ mc1 n;

        a(c cVar, mc1 mc1Var) {
            this.m = cVar;
            this.n = mc1Var;
        }

        public final void a(Throwable th) {
            if (th instanceof zk3) {
                this.m.n(((zk3) th).a());
            }
            this.n.cancel(false);
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return b83.a;
        }
    }

    static {
        String i = ge1.i("WorkerWrapper");
        k61.d(i, "tagWithPrefix(...)");
        a = i;
    }

    public static final Object d(mc1 mc1Var, c cVar, s80 s80Var) {
        try {
            if (mc1Var.isDone()) {
                return e(mc1Var);
            }
            oj ojVar = new oj(l61.c(s80Var), 1);
            ojVar.E();
            mc1Var.d(new j23(mc1Var, ojVar), tf0.m);
            ojVar.f(new a(cVar, mc1Var));
            Object x = ojVar.x();
            if (x == l61.e()) {
                jc0.c(s80Var);
            }
            return x;
        } catch (ExecutionException e) {
            throw f(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable f(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        k61.b(cause);
        return cause;
    }
}
