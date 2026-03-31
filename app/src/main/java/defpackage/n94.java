package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class n94 implements Iterator {
    final Iterator m;
    final /* synthetic */ o94 n;

    n94(o94 o94Var) {
        q74 q74Var;
        this.n = o94Var;
        q74Var = o94Var.m;
        this.m = q74Var.iterator();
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
