package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class zz1 implements z72 {
    private static final wd0 c = new wd0() { // from class: xz1
        @Override // defpackage.wd0
        public final void a(z72 z72Var) {
            zz1.b(z72Var);
        }
    };
    private static final z72 d = new z72() { // from class: yz1
        @Override // defpackage.z72
        public final Object get() {
            return zz1.a();
        }
    };
    private wd0 a;
    private volatile z72 b;

    private zz1(wd0 wd0Var, z72 z72Var) {
        this.a = wd0Var;
        this.b = z72Var;
    }

    public static /* synthetic */ Object a() {
        return null;
    }

    static zz1 c() {
        return new zz1(c, d);
    }

    void d(z72 z72Var) {
        wd0 wd0Var;
        if (this.b != d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            wd0Var = this.a;
            this.a = null;
            this.b = z72Var;
        }
        wd0Var.a(z72Var);
    }

    @Override // defpackage.z72
    public Object get() {
        return this.b.get();
    }

    public static /* synthetic */ void b(z72 z72Var) {
    }
}
