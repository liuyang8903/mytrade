package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.j82;
import defpackage.p61;
import defpackage.v11;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class y implements l {
    private final j82 m;

    public y(j82 j82Var) {
        v11.e(j82Var, "provider");
        this.m = j82Var;
    }

    @Override // androidx.lifecycle.l
    public void b(p61 p61Var, i.a aVar) {
        v11.e(p61Var, "source");
        v11.e(aVar, "event");
        if (aVar == i.a.ON_CREATE) {
            p61Var.E().d(this);
            this.m.e();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}
