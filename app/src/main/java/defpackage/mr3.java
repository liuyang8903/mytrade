package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class mr3 extends ip3 implements RandomAccess, nr3 {
    private static final mr3 o;
    public static final nr3 p;
    private final List n;

    static {
        mr3 mr3Var = new mr3(10);
        o = mr3Var;
        mr3Var.b();
        p = mr3Var;
    }

    public mr3(int i) {
        this.n = new ArrayList(i);
    }

    private static String h(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof bq3 ? ((bq3) obj).u(ir3.b) : ir3.h((byte[]) obj);
    }

    @Override // defpackage.nr3
    public final void N(bq3 bq3Var) {
        d();
        this.n.add(bq3Var);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        d();
        this.n.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.ip3, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        d();
        if (collection instanceof nr3) {
            collection = ((nr3) collection).e();
        }
        boolean addAll = this.n.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // defpackage.ip3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.n.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.nr3
    public final List e() {
        return Collections.unmodifiableList(this.n);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        Object obj = this.n.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof bq3) {
            bq3 bq3Var = (bq3) obj;
            String u = bq3Var.u(ir3.b);
            if (bq3Var.o()) {
                this.n.set(i, u);
            }
            return u;
        }
        byte[] bArr = (byte[]) obj;
        String h = ir3.h(bArr);
        if (ir3.i(bArr)) {
            this.n.set(i, h);
        }
        return h;
    }

    @Override // defpackage.nr3
    public final nr3 g() {
        return c() ? new lt3(this) : this;
    }

    @Override // defpackage.hr3
    public final /* bridge */ /* synthetic */ hr3 j(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.n);
        return new mr3(arrayList);
    }

    @Override // defpackage.ip3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        Object remove = this.n.remove(i);
        ((AbstractList) this).modCount++;
        return h(remove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        d();
        return h(this.n.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n.size();
    }

    @Override // defpackage.nr3
    public final Object x(int i) {
        return this.n.get(i);
    }

    private mr3(ArrayList arrayList) {
        this.n = arrayList;
    }

    @Override // defpackage.ip3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
