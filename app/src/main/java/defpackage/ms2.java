package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ms2 implements s80, z90 {
    private final s80 m;
    private final f90 n;

    public ms2(s80 s80Var, f90 f90Var) {
        this.m = s80Var;
        this.n = f90Var;
    }

    @Override // defpackage.z90
    public z90 getCallerFrame() {
        s80 s80Var = this.m;
        if (s80Var instanceof z90) {
            return (z90) s80Var;
        }
        return null;
    }

    @Override // defpackage.s80
    public f90 getContext() {
        return this.n;
    }

    @Override // defpackage.s80
    public void resumeWith(Object obj) {
        this.m.resumeWith(obj);
    }
}
