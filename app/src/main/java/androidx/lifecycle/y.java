package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.k61;
import defpackage.ob1;
import defpackage.zi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class y implements l {
    private final zi2 m;

    public y(zi2 zi2Var) {
        k61.e(zi2Var, "provider");
        this.m = zi2Var;
    }

    @Override // androidx.lifecycle.l
    public void b(ob1 ob1Var, i.a aVar) {
        k61.e(ob1Var, "source");
        k61.e(aVar, "event");
        if (aVar == i.a.ON_CREATE) {
            ob1Var.G().d(this);
            this.m.e();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}
