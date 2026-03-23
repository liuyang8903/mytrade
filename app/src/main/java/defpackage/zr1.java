package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class zr1 implements oy1 {
    private static final yb0 c = new yb0() { // from class: xr1
        @Override // defpackage.yb0
        public final void a(oy1 oy1Var) {
            zr1.b(oy1Var);
        }
    };
    private static final oy1 d = new oy1() { // from class: yr1
        @Override // defpackage.oy1
        public final Object get() {
            return zr1.a();
        }
    };
    private yb0 a;
    private volatile oy1 b;

    private zr1(yb0 yb0Var, oy1 oy1Var) {
        this.a = yb0Var;
        this.b = oy1Var;
    }

    public static /* synthetic */ Object a() {
        return null;
    }

    static zr1 c() {
        return new zr1(c, d);
    }

    void d(oy1 oy1Var) {
        yb0 yb0Var;
        if (this.b != d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            yb0Var = this.a;
            this.a = null;
            this.b = oy1Var;
        }
        yb0Var.a(oy1Var);
    }

    @Override // defpackage.oy1
    public Object get() {
        return this.b.get();
    }

    public static /* synthetic */ void b(oy1 oy1Var) {
    }
}
