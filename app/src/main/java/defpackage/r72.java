package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class r72 extends v implements RandomAccess {
    private static final r72 p = new r72(new Object[0], 0, false);
    private Object[] n;
    private int o;

    private r72(Object[] objArr, int i, boolean z) {
        super(z);
        this.n = objArr;
        this.o = i;
    }

    private static Object[] d(int i) {
        return new Object[i];
    }

    public static r72 f() {
        return p;
    }

    private void h(int i) {
        if (i < 0 || i >= this.o) {
            throw new IndexOutOfBoundsException(i(i));
        }
    }

    private String i(int i) {
        return "Index:" + i + ", Size:" + this.o;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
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

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        h(i);
        return this.n[i];
    }

    @Override // j61.b
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public r72 A(int i) {
        if (i >= this.o) {
            return new r72(Arrays.copyOf(this.n, i), this.o, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.v, java.util.AbstractList, java.util.List
    public Object remove(int i) {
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
    public Object set(int i, Object obj) {
        a();
        h(i);
        Object[] objArr = this.n;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.o;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        int i2;
        a();
        if (i >= 0 && i <= (i2 = this.o)) {
            Object[] objArr = this.n;
            if (i2 < objArr.length) {
                System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
            } else {
                Object[] d = d(((i2 * 3) / 2) + 1);
                System.arraycopy(this.n, 0, d, 0, i);
                System.arraycopy(this.n, i, d, i + 1, this.o - i);
                this.n = d;
            }
            this.n[i] = obj;
            this.o++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(i(i));
    }
}
