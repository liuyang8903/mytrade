package defpackage;

import java.util.ListIterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class m94 implements ListIterator {
    final ListIterator m;
    final /* synthetic */ int n;
    final /* synthetic */ o94 o;

    m94(o94 o94Var, int i) {
        q74 q74Var;
        this.o = o94Var;
        this.n = i;
        q74Var = o94Var.m;
        this.m = q74Var.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.m.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.m.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.m.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.m.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.m.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.m.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
