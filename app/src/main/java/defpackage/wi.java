package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface wi extends n70 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public static /* synthetic */ boolean a(wi wiVar, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return wiVar.u(th);
        }
    }

    void A(Object obj);

    void k(lr0 lr0Var);

    void o(c80 c80Var, Object obj);

    void p(Object obj, lr0 lr0Var);

    boolean u(Throwable th);

    Object w(Object obj, Object obj2, lr0 lr0Var);
}
