package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class qj {
    public static final void a(mj mjVar, og0 og0Var) {
        c(mjVar, new pg0(og0Var));
    }

    public static final oj b(s80 s80Var) {
        if (!(s80Var instanceof xf0)) {
            return new oj(s80Var, 1);
        }
        oj l = ((xf0) s80Var).l();
        if (l != null) {
            if (!l.O()) {
                l = null;
            }
            if (l != null) {
                return l;
            }
        }
        return new oj(s80Var, 2);
    }

    public static final void c(mj mjVar, ej ejVar) {
        if (!(mjVar instanceof oj)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((oj) mjVar).H(ejVar);
    }
}
