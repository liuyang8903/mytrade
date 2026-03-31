package defpackage;

import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class a60 implements f90.b {
    public static final a n = new a(null);
    private final n32 m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements f90.c {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    public a60(n32 n32Var) {
        k61.e(n32Var, "connectionWrapper");
        this.m = n32Var;
    }

    @Override // defpackage.f90
    public f90 A(f90.c cVar) {
        return f90.b.a.c(this, cVar);
    }

    @Override // defpackage.f90
    public f90 U(f90 f90Var) {
        return f90.b.a.d(this, f90Var);
    }

    public final n32 a() {
        return this.m;
    }

    @Override // f90.b, defpackage.f90
    public f90.b c(f90.c cVar) {
        return f90.b.a.b(this, cVar);
    }

    @Override // f90.b
    public f90.c getKey() {
        return n;
    }

    @Override // defpackage.f90
    public Object x(Object obj, bw0 bw0Var) {
        return f90.b.a.a(this, obj, bw0Var);
    }
}
