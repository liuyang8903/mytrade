package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class e84 extends l54 implements RandomAccess, j74, w84 {
    private static final e84 p;
    private long[] n;
    private int o;

    static {
        e84 e84Var = new e84(new long[0], 0);
        p = e84Var;
        e84Var.b();
    }

    private e84(long[] jArr, int i) {
        this.n = jArr;
        this.o = i;
    }

    public static e84 d() {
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
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long longValue = ((Long) obj).longValue();
        a();
        if (i < 0 || i > (i2 = this.o)) {
            throw new IndexOutOfBoundsException(h(i));
        }
        long[] jArr = this.n;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.n, i, jArr2, i + 1, this.o - i);
            this.n = jArr2;
        }
        this.n[i] = longValue;
        this.o++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.l54, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        l74.e(collection);
        if (!(collection instanceof e84)) {
            return super.addAll(collection);
        }
        e84 e84Var = (e84) collection;
        int i = e84Var.o;
        if (i == 0) {
            return false;
        }
        int i2 = this.o;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.n;
        if (i3 > jArr.length) {
            this.n = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(e84Var.n, 0, this.n, this.o, e84Var.o);
        this.o = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.l54, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e84)) {
            return super.equals(obj);
        }
        e84 e84Var = (e84) obj;
        if (this.o != e84Var.o) {
            return false;
        }
        long[] jArr = e84Var.n;
        for (int i = 0; i < this.o; i++) {
            if (this.n[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final void f(long j) {
        a();
        int i = this.o;
        long[] jArr = this.n;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.n = jArr2;
        }
        long[] jArr3 = this.n;
        int i2 = this.o;
        this.o = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        i(i);
        return Long.valueOf(this.n[i]);
    }

    @Override // defpackage.l54, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.o; i2++) {
            i = (i * 31) + l74.c(this.n[i2]);
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i = this.o;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.n[i2] == longValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.j74
    public final long j(int i) {
        i(i);
        return this.n[i];
    }

    @Override // defpackage.l54, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        i(i);
        long[] jArr = this.n;
        long j = jArr[i];
        if (i < this.o - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (r3 - i) - 1);
        }
        this.o--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.n;
        System.arraycopy(jArr, i2, jArr, i, this.o - i2);
        this.o -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long longValue = ((Long) obj).longValue();
        a();
        i(i);
        long[] jArr = this.n;
        long j = jArr[i];
        jArr[i] = longValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o;
    }

    @Override // defpackage.k74
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public final j74 l(int i) {
        if (i >= this.o) {
            return new e84(Arrays.copyOf(this.n, i), this.o);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.l54, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Long) obj).longValue());
        return true;
    }
}
