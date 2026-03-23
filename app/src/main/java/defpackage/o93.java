package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class o93 extends n93 {
    static final n93 q = new o93(new Object[0], 0);
    final transient Object[] o;
    private final transient int p;

    o93(Object[] objArr, int i) {
        this.o = objArr;
        this.p = i;
    }

    @Override // defpackage.k93
    final Object[] d() {
        return this.o;
    }

    @Override // defpackage.k93
    final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        g93.a(i, this.p, "index");
        Object obj = this.o[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.k93
    final int h() {
        return this.p;
    }

    @Override // defpackage.k93
    final boolean k() {
        return false;
    }

    @Override // defpackage.n93, defpackage.k93
    final int l(Object[] objArr, int i) {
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
