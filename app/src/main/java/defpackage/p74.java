package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class p74 extends l54 implements RandomAccess, q74 {
    private static final p74 o;
    public static final q74 p;
    private final List n;

    static {
        p74 p74Var = new p74(10);
        o = p74Var;
        p74Var.b();
        p = p74Var;
    }

    public p74(int i) {
        this.n = new ArrayList(i);
    }

    private static String f(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof e64 ? ((e64) obj).t(l74.b) : l74.h((byte[]) obj);
    }

    @Override // defpackage.q74
    public final Object E(int i) {
        return this.n.get(i);
    }

    @Override // defpackage.q74
    public final void U(e64 e64Var) {
        a();
        this.n.add(e64Var);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        a();
        this.n.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.l54, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        a();
        if (collection instanceof q74) {
            collection = ((q74) collection).e();
        }
        boolean addAll = this.n.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // defpackage.l54, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.n.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        Object obj = this.n.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof e64) {
            e64 e64Var = (e64) obj;
            String t = e64Var.t(l74.b);
            if (e64Var.n()) {
                this.n.set(i, t);
            }
            return t;
        }
        byte[] bArr = (byte[]) obj;
        String h = l74.h(bArr);
        if (l74.i(bArr)) {
            this.n.set(i, h);
        }
        return h;
    }

    @Override // defpackage.q74
    public final List e() {
        return Collections.unmodifiableList(this.n);
    }

    @Override // defpackage.q74
    public final q74 g() {
        return c() ? new o94(this) : this;
    }

    @Override // defpackage.k74
    public final /* bridge */ /* synthetic */ k74 l(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.n);
        return new p74(arrayList);
    }

    @Override // defpackage.l54, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        Object remove = this.n.remove(i);
        ((AbstractList) this).modCount++;
        return f(remove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        a();
        return f(this.n.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n.size();
    }

    private p74(ArrayList arrayList) {
        this.n = arrayList;
    }

    @Override // defpackage.l54, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
