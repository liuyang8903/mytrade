package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ue2 extends hc {
    public ue2(s80 s80Var) {
        super(s80Var);
        if (s80Var != null && s80Var.getContext() != fk0.m) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // defpackage.s80
    public f90 getContext() {
        return fk0.m;
    }
}
