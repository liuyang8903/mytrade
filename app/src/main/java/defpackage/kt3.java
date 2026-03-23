package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class kt3 implements Iterator {
    final Iterator m;
    final /* synthetic */ lt3 n;

    kt3(lt3 lt3Var) {
        nr3 nr3Var;
        this.n = lt3Var;
        nr3Var = lt3Var.m;
        this.m = nr3Var.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.m.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
