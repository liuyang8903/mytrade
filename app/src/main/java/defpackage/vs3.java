package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class vs3 extends ip3 implements RandomAccess {
    private static final vs3 p;
    private Object[] n;
    private int o;

    static {
        vs3 vs3Var = new vs3(new Object[0], 0);
        p = vs3Var;
        vs3Var.b();
    }

    private vs3(Object[] objArr, int i) {
        this.n = objArr;
        this.o = i;
    }

    public static vs3 f() {
        return p;
    }

    private final String h(int i) {
        return "Index:" + i + ", Size:" + this.o;
    }

    private final void i(int i) {
        if (i < 0 || i >= this.o) {
            throw new IndexOutOfBoundsException(h(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        d();
        if (i < 0 || i > (i2 = this.o)) {
            throw new IndexOutOfBoundsException(h(i));
        }
        Object[] objArr = this.n;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.n, i, objArr2, i + 1, this.o - i);
            this.n = objArr2;
        }
        this.n[i] = obj;
        this.o++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        i(i);
        return this.n[i];
    }

    @Override // defpackage.hr3
    public final /* bridge */ /* synthetic */ hr3 j(int i) {
        if (i >= this.o) {
            return new vs3(Arrays.copyOf(this.n, i), this.o);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.ip3, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        i(i);
        Object[] objArr = this.n;
        Object obj = objArr[i];
        if (i < this.o - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (r2 - i) - 1);
        }
        this.o--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        i(i);
        Object[] objArr = this.n;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o;
    }

    @Override // defpackage.ip3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i = this.o;
        Object[] objArr = this.n;
        if (i == objArr.length) {
            this.n = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.n;
        int i2 = this.o;
        this.o = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
