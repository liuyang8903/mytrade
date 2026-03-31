package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class zt3 extends bu3 {
    final transient int p;
    final transient int q;
    final /* synthetic */ bu3 r;

    zt3(bu3 bu3Var, int i, int i2) {
        this.r = bu3Var;
        this.p = i;
        this.q = i2;
    }

    @Override // defpackage.ut3
    final int d() {
        return this.r.f() + this.p + this.q;
    }

    @Override // defpackage.ut3
    final int f() {
        return this.r.f() + this.p;
    }

    @Override // java.util.List
    public final Object get(int i) {
        it3.a(i, this.q, "index");
        return this.r.get(i + this.p);
    }

    @Override // defpackage.ut3
    final Object[] h() {
        return this.r.h();
    }

    @Override // defpackage.bu3
    /* renamed from: i */
    public final bu3 subList(int i, int i2) {
        it3.e(i, i2, this.q);
        bu3 bu3Var = this.r;
        int i3 = this.p;
        return bu3Var.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q;
    }

    @Override // defpackage.bu3, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
