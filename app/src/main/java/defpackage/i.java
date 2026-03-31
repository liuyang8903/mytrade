package defpackage;

import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class i implements f90.c {
    private final nv0 m;
    private final f90.c n;

    public i(f90.c cVar, nv0 nv0Var) {
        k61.e(cVar, "baseKey");
        k61.e(nv0Var, "safeCast");
        this.m = nv0Var;
        this.n = cVar instanceof i ? ((i) cVar).n : cVar;
    }

    public final boolean a(f90.c cVar) {
        k61.e(cVar, "key");
        return cVar == this || this.n == cVar;
    }

    public final f90.b b(f90.b bVar) {
        k61.e(bVar, "element");
        return (f90.b) this.m.invoke(bVar);
    }
}
