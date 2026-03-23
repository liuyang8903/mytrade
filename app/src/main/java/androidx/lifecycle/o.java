package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.p61;
import defpackage.v11;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class o {
    public static final void a(p61 p61Var, i.b bVar, i.b bVar2) {
        v11.e(bVar, "current");
        v11.e(bVar2, "next");
        if (bVar == i.b.n && bVar2 == i.b.m) {
            throw new IllegalStateException(("State must be at least '" + i.b.o + "' to be moved to '" + bVar2 + "' in component " + p61Var).toString());
        }
        i.b bVar3 = i.b.m;
        if (bVar != bVar3 || bVar == bVar2) {
            return;
        }
        throw new IllegalStateException(("State is '" + bVar3 + "' and cannot be moved to `" + bVar2 + "` in component " + p61Var).toString());
    }
}
