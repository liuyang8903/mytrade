package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class y84 extends l54 implements RandomAccess {
    private static final y84 p;
    private Object[] n;
    private int o;

    static {
        y84 y84Var = new y84(new Object[0], 0);
        p = y84Var;
        y84Var.b();
    }

    private y84(Object[] objArr, int i) {
        this.n = objArr;
        this.o = i;
    }

    public static y84 d() {
        return p;
    }

    private final String f(int i) {
        return "Index:" + i + ", Size:" + this.o;
    }

    private final void h(int i) {
        if (i < 0 || i >= this.o) {
            throw new IndexOutOfBoundsException(f(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        a();
        if (i < 0 || i > (i2 = this.o)) {
            throw new IndexOutOfBoundsException(f(i));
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
        h(i);
        return this.n[i];
    }

    @Override // defpackage.k74
    public final /* bridge */ /* synthetic */ k74 l(int i) {
        if (i >= this.o) {
            return new y84(Arrays.copyOf(this.n, i), this.o);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.l54, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        a();
        h(i);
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
        a();
        h(i);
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

    @Override // defpackage.l54, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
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
