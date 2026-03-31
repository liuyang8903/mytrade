package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class iu3 extends bu3 {
    static final bu3 r = new iu3(new Object[0], 0);
    final transient Object[] p;
    private final transient int q;

    iu3(Object[] objArr, int i) {
        this.p = objArr;
        this.q = i;
    }

    @Override // defpackage.bu3, defpackage.ut3
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.p, 0, objArr, 0, this.q);
        return this.q;
    }

    @Override // defpackage.ut3
    final int d() {
        return this.q;
    }

    @Override // defpackage.ut3
    final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        it3.a(i, this.q, "index");
        Object obj = this.p[i];
        obj.getClass();
        return obj;
    }

    @Override // defpackage.ut3
    final Object[] h() {
        return this.p;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q;
    }
}
