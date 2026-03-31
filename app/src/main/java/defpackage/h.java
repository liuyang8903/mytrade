package defpackage;

import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class h implements f90.b {
    private final f90.c m;

    public h(f90.c cVar) {
        k61.e(cVar, "key");
        this.m = cVar;
    }

    @Override // defpackage.f90
    public /* bridge */ f90 A(f90.c cVar) {
        return f90.b.a.c(this, cVar);
    }

    @Override // defpackage.f90
    public /* bridge */ f90 U(f90 f90Var) {
        return f90.b.a.d(this, f90Var);
    }

    @Override // f90.b, defpackage.f90
    public /* bridge */ f90.b c(f90.c cVar) {
        return f90.b.a.b(this, cVar);
    }

    @Override // f90.b
    public f90.c getKey() {
        return this.m;
    }

    @Override // defpackage.f90
    public /* bridge */ Object x(Object obj, bw0 bw0Var) {
        return f90.b.a.a(this, obj, bw0Var);
    }
}
