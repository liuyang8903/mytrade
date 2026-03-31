package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class t84 implements a94 {
    private final p84 a;
    private final j94 b;
    private final boolean c;
    private final r64 d;

    private t84(j94 j94Var, r64 r64Var, p84 p84Var) {
        this.b = j94Var;
        this.c = r64Var.c(p84Var);
        this.d = r64Var;
        this.a = p84Var;
    }

    static t84 j(j94 j94Var, r64 r64Var, p84 p84Var) {
        return new t84(j94Var, r64Var, p84Var);
    }

    @Override // defpackage.a94
    public final void a(Object obj) {
        this.b.g(obj);
        this.d.b(obj);
    }

    @Override // defpackage.a94
    public final void b(Object obj, ca4 ca4Var) {
        this.d.a(obj);
        throw null;
    }

    @Override // defpackage.a94
    public final boolean c(Object obj) {
        this.d.a(obj);
        throw null;
    }

    @Override // defpackage.a94
    public final int d(Object obj) {
        int hashCode = this.b.c(obj).hashCode();
        if (!this.c) {
            return hashCode;
        }
        this.d.a(obj);
        throw null;
    }

    @Override // defpackage.a94
    public final int e(Object obj) {
        j94 j94Var = this.b;
        int b = j94Var.b(j94Var.c(obj));
        if (!this.c) {
            return b;
        }
        this.d.a(obj);
        throw null;
    }

    @Override // defpackage.a94
    public final void f(Object obj, Object obj2) {
        c94.f(this.b, obj, obj2);
        if (this.c) {
            c94.e(this.d, obj, obj2);
        }
    }

    @Override // defpackage.a94
    public final Object g() {
        return this.a.d().l();
    }

    @Override // defpackage.a94
    public final void h(Object obj, byte[] bArr, int i, int i2, n54 n54Var) {
        e74 e74Var = (e74) obj;
        if (e74Var.zzc == k94.c()) {
            e74Var.zzc = k94.e();
        }
        he3.a(obj);
        throw null;
    }

    @Override // defpackage.a94
    public final boolean i(Object obj, Object obj2) {
        if (!this.b.c(obj).equals(this.b.c(obj2))) {
            return false;
        }
        if (!this.c) {
            return true;
        }
        this.d.a(obj);
        this.d.a(obj2);
        throw null;
    }
}
