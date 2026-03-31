package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class f83 extends d83 {
    f83() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public e83 g(Object obj) {
        return ((bx0) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(e83 e83Var) {
        return e83Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(e83 e83Var) {
        return e83Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public e83 k(e83 e83Var, e83 e83Var2) {
        return e83.c().equals(e83Var2) ? e83Var : e83.c().equals(e83Var) ? e83.j(e83Var, e83Var2) : e83Var.i(e83Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public e83 n() {
        return e83.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, e83 e83Var) {
        p(obj, e83Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, e83 e83Var) {
        ((bx0) obj).unknownFields = e83Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public e83 r(e83 e83Var) {
        e83Var.h();
        return e83Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(e83 e83Var, kl3 kl3Var) {
        e83Var.p(kl3Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(e83 e83Var, kl3 kl3Var) {
        e83Var.r(kl3Var);
    }

    @Override // defpackage.d83
    void j(Object obj) {
        g(obj).h();
    }

    @Override // defpackage.d83
    boolean q(wc2 wc2Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(e83 e83Var, int i, int i2) {
        e83Var.n(pg3.c(i, 5), Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(e83 e83Var, int i, long j) {
        e83Var.n(pg3.c(i, 1), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(e83 e83Var, int i, e83 e83Var2) {
        e83Var.n(pg3.c(i, 3), e83Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(e83 e83Var, int i, ni niVar) {
        e83Var.n(pg3.c(i, 2), niVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(e83 e83Var, int i, long j) {
        e83Var.n(pg3.c(i, 0), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.d83
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public e83 f(Object obj) {
        e83 g = g(obj);
        if (g != e83.c()) {
            return g;
        }
        e83 k = e83.k();
        p(obj, k);
        return k;
    }
}
