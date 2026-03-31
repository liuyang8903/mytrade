package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.fj2;
import defpackage.k61;
import defpackage.ob1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class z implements l, AutoCloseable {
    private final String m;
    private final x n;
    private boolean o;

    public z(String str, x xVar) {
        k61.e(str, "key");
        k61.e(xVar, "handle");
        this.m = str;
        this.n = xVar;
    }

    @Override // androidx.lifecycle.l
    public void b(ob1 ob1Var, i.a aVar) {
        k61.e(ob1Var, "source");
        k61.e(aVar, "event");
        if (aVar == i.a.ON_DESTROY) {
            this.o = false;
            ob1Var.G().d(this);
        }
    }

    public final void t(fj2 fj2Var, i iVar) {
        k61.e(fj2Var, "registry");
        k61.e(iVar, "lifecycle");
        if (this.o) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.o = true;
        iVar.a(this);
        fj2Var.c(this.m, this.n.e());
    }

    public final x u() {
        return this.n;
    }

    public final boolean v() {
        return this.o;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }
}
