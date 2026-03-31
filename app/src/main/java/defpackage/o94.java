package defpackage;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class o94 extends AbstractList implements RandomAccess, q74 {
    private final q74 m;

    public o94(q74 q74Var) {
        this.m = q74Var;
    }

    @Override // defpackage.q74
    public final Object E(int i) {
        return this.m.E(i);
    }

    @Override // defpackage.q74
    public final void U(e64 e64Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.q74
    public final List e() {
        return this.m.e();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((p74) this.m).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new n94(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new m94(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m.size();
    }

    @Override // defpackage.q74
    public final q74 g() {
        return this;
    }
}
