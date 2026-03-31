package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class o80 implements w90 {
    private final f90 m;

    public o80(f90 f90Var) {
        this.m = f90Var;
    }

    @Override // defpackage.w90
    public f90 E() {
        return this.m;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + E() + ')';
    }
}
