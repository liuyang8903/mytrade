package defpackage;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class lt3 extends AbstractList implements RandomAccess, nr3 {
    private final nr3 m;

    public lt3(nr3 nr3Var) {
        this.m = nr3Var;
    }

    @Override // defpackage.nr3
    public final void N(bq3 bq3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.nr3
    public final List e() {
        return this.m.e();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((mr3) this.m).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new kt3(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new jt3(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m.size();
    }

    @Override // defpackage.nr3
    public final Object x(int i) {
        return this.m.x(i);
    }

    @Override // defpackage.nr3
    public final nr3 g() {
        return this;
    }
}
