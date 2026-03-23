package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class hg0 extends IllegalStateException {
    private hg0(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(bn2 bn2Var) {
        if (!bn2Var.l()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception h = bn2Var.h();
        return new hg0("Complete with: ".concat(h != null ? "failure" : bn2Var.m() ? "result ".concat(String.valueOf(bn2Var.i())) : bn2Var.k() ? "cancellation" : "unknown issue"), h);
    }
}
