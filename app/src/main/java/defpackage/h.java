package defpackage;

import defpackage.z70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class h implements z70.b {
    private final z70.c m;

    public h(z70.c cVar) {
        v11.e(cVar, "key");
        this.m = cVar;
    }

    @Override // defpackage.z70
    public z70 N(z70 z70Var) {
        return z70.b.a.d(this, z70Var);
    }

    @Override // z70.b, defpackage.z70
    public z70.b b(z70.c cVar) {
        return z70.b.a.b(this, cVar);
    }

    @Override // z70.b
    public z70.c getKey() {
        return this.m;
    }

    @Override // defpackage.z70
    public Object s(Object obj, zr0 zr0Var) {
        return z70.b.a.a(this, obj, zr0Var);
    }

    @Override // defpackage.z70
    public z70 v(z70.c cVar) {
        return z70.b.a.c(this, cVar);
    }
}
