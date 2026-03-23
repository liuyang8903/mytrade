package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class qs3 implements xs3 {
    private final ms3 a;
    private final gt3 b;
    private final boolean c;
    private final oq3 d;

    private qs3(gt3 gt3Var, oq3 oq3Var, ms3 ms3Var) {
        this.b = gt3Var;
        this.c = oq3Var.c(ms3Var);
        this.d = oq3Var;
        this.a = ms3Var;
    }

    static qs3 j(gt3 gt3Var, oq3 oq3Var, ms3 ms3Var) {
        return new qs3(gt3Var, oq3Var, ms3Var);
    }

    @Override // defpackage.xs3
    public final void a(Object obj) {
        this.b.g(obj);
        this.d.b(obj);
    }

    @Override // defpackage.xs3
    public final void b(Object obj, zt3 zt3Var) {
        this.d.a(obj);
        throw null;
    }

    @Override // defpackage.xs3
    public final boolean c(Object obj) {
        this.d.a(obj);
        throw null;
    }

    @Override // defpackage.xs3
    public final int d(Object obj) {
        int hashCode = this.b.c(obj).hashCode();
        if (!this.c) {
            return hashCode;
        }
        this.d.a(obj);
        throw null;
    }

    @Override // defpackage.xs3
    public final int e(Object obj) {
        gt3 gt3Var = this.b;
        int b = gt3Var.b(gt3Var.c(obj));
        if (!this.c) {
            return b;
        }
        this.d.a(obj);
        throw null;
    }

    @Override // defpackage.xs3
    public final void f(Object obj, Object obj2) {
        zs3.f(this.b, obj, obj2);
        if (this.c) {
            zs3.e(this.d, obj, obj2);
        }
    }

    @Override // defpackage.xs3
    public final Object g() {
        return this.a.d().i();
    }

    @Override // defpackage.xs3
    public final void h(Object obj, byte[] bArr, int i, int i2, kp3 kp3Var) {
        br3 br3Var = (br3) obj;
        if (br3Var.zzc == ht3.c()) {
            br3Var.zzc = ht3.e();
        }
        g03.a(obj);
        throw null;
    }

    @Override // defpackage.xs3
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
