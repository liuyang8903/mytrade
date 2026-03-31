package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.k61;
import defpackage.ob1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class o {
    public static final void a(ob1 ob1Var, i.b bVar, i.b bVar2) {
        k61.e(bVar, "current");
        k61.e(bVar2, "next");
        if (bVar == i.b.n && bVar2 == i.b.m) {
            throw new IllegalStateException(("State must be at least '" + i.b.o + "' to be moved to '" + bVar2 + "' in component " + ob1Var).toString());
        }
        i.b bVar3 = i.b.m;
        if (bVar != bVar3 || bVar == bVar2) {
            return;
        }
        throw new IllegalStateException(("State is '" + bVar3 + "' and cannot be moved to `" + bVar2 + "` in component " + ob1Var).toString());
    }
}
