package defpackage;

import defpackage.z70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class i implements z70.c {
    private final lr0 m;
    private final z70.c n;

    public i(z70.c cVar, lr0 lr0Var) {
        v11.e(cVar, "baseKey");
        v11.e(lr0Var, "safeCast");
        this.m = lr0Var;
        this.n = cVar instanceof i ? ((i) cVar).n : cVar;
    }

    public final boolean a(z70.c cVar) {
        v11.e(cVar, "key");
        return cVar == this || this.n == cVar;
    }

    public final z70.b b(z70.b bVar) {
        v11.e(bVar, "element");
        return (z70.b) this.m.g(bVar);
    }
}
