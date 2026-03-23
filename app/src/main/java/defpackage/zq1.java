package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class zq1 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements lr0 {
        final /* synthetic */ lr0 n;
        final /* synthetic */ Object o;
        final /* synthetic */ z70 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(lr0 lr0Var, Object obj, z70 z70Var) {
            super(1);
            this.n = lr0Var;
            this.o = obj;
            this.p = z70Var;
        }

        public final void a(Throwable th) {
            zq1.b(this.n, this.o, this.p);
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((Throwable) obj);
            return qu2.a;
        }
    }

    public static final lr0 a(lr0 lr0Var, Object obj, z70 z70Var) {
        return new a(lr0Var, obj, z70Var);
    }

    public static final void b(lr0 lr0Var, Object obj, z70 z70Var) {
        fu2 c = c(lr0Var, obj, null);
        if (c != null) {
            g80.a(z70Var, c);
        }
    }

    public static final fu2 c(lr0 lr0Var, Object obj, fu2 fu2Var) {
        try {
            lr0Var.g(obj);
            return fu2Var;
        } catch (Throwable th) {
            if (fu2Var != null && fu2Var.getCause() != th) {
                ak0.a(fu2Var, th);
                return fu2Var;
            }
            return new fu2("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static /* synthetic */ fu2 d(lr0 lr0Var, Object obj, fu2 fu2Var, int i, Object obj2) {
        if ((i & 2) != 0) {
            fu2Var = null;
        }
        return c(lr0Var, obj, fu2Var);
    }
}
