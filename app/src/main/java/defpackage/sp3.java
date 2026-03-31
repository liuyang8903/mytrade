package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class sp3 extends rp3 {
    static final rp3 q = new sp3(new Object[0], 0);
    final transient Object[] o;
    private final transient int p;

    sp3(Object[] objArr, int i) {
        this.o = objArr;
        this.p = i;
    }

    @Override // defpackage.op3
    final Object[] a() {
        return this.o;
    }

    @Override // defpackage.op3
    final int d() {
        return 0;
    }

    @Override // defpackage.op3
    final int f() {
        return this.p;
    }

    @Override // java.util.List
    public final Object get(int i) {
        kp3.a(i, this.p, "index");
        Object obj = this.o[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.op3
    final boolean i() {
        return false;
    }

    @Override // defpackage.rp3, defpackage.op3
    final int k(Object[] objArr, int i) {
        Object[] objArr2 = this.o;
        int i2 = this.p;
        System.arraycopy(objArr2, 0, objArr, 0, i2);
        return i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.p;
    }
}
