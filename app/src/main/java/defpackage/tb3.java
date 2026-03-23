package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class tb3 implements Iterator {
    final /* synthetic */ Iterator m;
    final /* synthetic */ Iterator n;

    tb3(bc3 bc3Var, Iterator it, Iterator it2) {
        this.m = it;
        this.n = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.m.hasNext()) {
            return true;
        }
        return this.n.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.m.hasNext()) {
            return new wd3(((Integer) this.m.next()).toString());
        }
        if (this.n.hasNext()) {
            return new wd3((String) this.n.next());
        }
        throw new NoSuchElementException();
    }
}
