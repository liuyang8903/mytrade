package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ki0 extends IllegalStateException {
    private ki0(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(gz2 gz2Var) {
        if (!gz2Var.l()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception h = gz2Var.h();
        return new ki0("Complete with: ".concat(h != null ? "failure" : gz2Var.m() ? "result ".concat(String.valueOf(gz2Var.i())) : gz2Var.k() ? "cancellation" : "unknown issue"), h);
    }
}
