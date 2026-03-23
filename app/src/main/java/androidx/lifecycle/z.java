package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.p61;
import defpackage.p82;
import defpackage.v11;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class z implements l, AutoCloseable {
    private final String m;
    private final x n;
    private boolean o;

    public z(String str, x xVar) {
        v11.e(str, "key");
        v11.e(xVar, "handle");
        this.m = str;
        this.n = xVar;
    }

    public final void a(p82 p82Var, i iVar) {
        v11.e(p82Var, "registry");
        v11.e(iVar, "lifecycle");
        if (this.o) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.o = true;
        iVar.a(this);
        p82Var.c(this.m, this.n.e());
    }

    @Override // androidx.lifecycle.l
    public void b(p61 p61Var, i.a aVar) {
        v11.e(p61Var, "source");
        v11.e(aVar, "event");
        if (aVar == i.a.ON_DESTROY) {
            this.o = false;
            p61Var.E().d(this);
        }
    }

    public final x q() {
        return this.n;
    }

    public final boolean r() {
        return this.o;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }
}
