package defpackage;

import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class r83 implements f90.b {
    public static final a o = new a(null);
    private static final String p = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";
    private final r83 m;
    private final wb0 n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: r83$a$a, reason: collision with other inner class name */
        public static final class C0171a implements f90.c {
            public static final C0171a m = new C0171a();

            private C0171a() {
            }
        }

        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    public r83(r83 r83Var, wb0 wb0Var) {
        k61.e(wb0Var, "instance");
        this.m = r83Var;
        this.n = wb0Var;
    }

    @Override // defpackage.f90
    public f90 A(f90.c cVar) {
        return f90.b.a.c(this, cVar);
    }

    @Override // defpackage.f90
    public f90 U(f90 f90Var) {
        return f90.b.a.d(this, f90Var);
    }

    public final void a(tb0 tb0Var) {
        k61.e(tb0Var, "candidate");
        if (this.n == tb0Var) {
            throw new IllegalStateException(p.toString());
        }
        r83 r83Var = this.m;
        if (r83Var != null) {
            r83Var.a(tb0Var);
        }
    }

    @Override // f90.b, defpackage.f90
    public f90.b c(f90.c cVar) {
        return f90.b.a.b(this, cVar);
    }

    @Override // f90.b
    public f90.c getKey() {
        return a.C0171a.m;
    }

    @Override // defpackage.f90
    public Object x(Object obj, bw0 bw0Var) {
        return f90.b.a.a(this, obj, bw0Var);
    }
}
