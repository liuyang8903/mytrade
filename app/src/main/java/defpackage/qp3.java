package defpackage;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class qp3 extends rp3 {
    final transient int o;
    final transient int p;
    final /* synthetic */ rp3 q;

    qp3(rp3 rp3Var, int i, int i2) {
        Objects.requireNonNull(rp3Var);
        this.q = rp3Var;
        this.o = i;
        this.p = i2;
    }

    @Override // defpackage.op3
    final Object[] a() {
        return this.q.a();
    }

    @Override // defpackage.op3
    final int d() {
        return this.q.d() + this.o;
    }

    @Override // defpackage.op3
    final int f() {
        return this.q.d() + this.o + this.p;
    }

    @Override // java.util.List
    public final Object get(int i) {
        kp3.a(i, this.p, "index");
        return this.q.get(i + this.o);
    }

    @Override // defpackage.op3
    final boolean i() {
        return true;
    }

    @Override // defpackage.rp3
    /* renamed from: m */
    public final rp3 subList(int i, int i2) {
        kp3.c(i, i2, this.p);
        int i3 = this.o;
        return this.q.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.p;
    }

    @Override // defpackage.rp3, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
