package defpackage;

import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class p71 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements lr0 {
        final /* synthetic */ j71 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(j71 j71Var) {
            super(1);
            this.n = j71Var;
        }

        public final void a(Throwable th) {
            this.n.cancel(false);
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((Throwable) obj);
            return qu2.a;
        }
    }

    public static final Object b(j71 j71Var, n70 n70Var) {
        try {
            if (j71Var.isDone()) {
                return t.j(j71Var);
            }
            xi xiVar = new xi(w11.b(n70Var), 1);
            j71Var.a(new yp2(j71Var, xiVar), rd0.INSTANCE);
            xiVar.k(new a(j71Var));
            Object z = xiVar.z();
            if (z == w11.c()) {
                la0.c(n70Var);
            }
            return z;
        } catch (ExecutionException e) {
            throw c(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable c(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        if (cause == null) {
            v11.n();
        }
        return cause;
    }
}
