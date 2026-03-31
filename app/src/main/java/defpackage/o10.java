package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class o10 implements AutoCloseable, w90 {
    private final f90 m;

    public o10(f90 f90Var) {
        k61.e(f90Var, "coroutineContext");
        this.m = f90Var;
    }

    @Override // defpackage.w90
    public f90 E() {
        return this.m;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        y71.d(E(), null, 1, null);
    }
}
