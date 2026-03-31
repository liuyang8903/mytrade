package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class xr3 implements Iterator {
    final /* synthetic */ Iterator m;
    final /* synthetic */ Iterator n;

    xr3(fs3 fs3Var, Iterator it, Iterator it2) {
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
            return new au3(((Integer) this.m.next()).toString());
        }
        if (this.n.hasNext()) {
            return new au3((String) this.n.next());
        }
        throw new NoSuchElementException();
    }
}
