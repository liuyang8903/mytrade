package defpackage;

import androidx.work.c;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a53 {
    private static final String a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements lr0 {
        final /* synthetic */ c n;
        final /* synthetic */ j71 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c cVar, j71 j71Var) {
            super(1);
            this.n = cVar;
            this.o = j71Var;
        }

        public final void a(Throwable th) {
            if (th instanceof v43) {
                this.n.n(((v43) th).a());
            }
            this.o.cancel(false);
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((Throwable) obj);
            return qu2.a;
        }
    }

    static {
        String i = e91.i("WorkerWrapper");
        v11.d(i, "tagWithPrefix(\"WorkerWrapper\")");
        a = i;
    }

    public static final Object d(j71 j71Var, c cVar, n70 n70Var) {
        try {
            if (j71Var.isDone()) {
                return e(j71Var);
            }
            xi xiVar = new xi(w11.b(n70Var), 1);
            xiVar.D();
            j71Var.a(new xp2(j71Var, xiVar), qd0.INSTANCE);
            xiVar.k(new a(cVar, j71Var));
            Object z = xiVar.z();
            if (z == w11.c()) {
                la0.c(n70Var);
            }
            return z;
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
        v11.b(cause);
        return cause;
    }
}
