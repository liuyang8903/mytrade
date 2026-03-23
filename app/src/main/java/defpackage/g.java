package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class g extends k31 implements t21, n70, l80 {
    private final z70 o;

    public g(z70 z70Var, boolean z, boolean z2) {
        super(z2);
        if (z) {
            q0((t21) z70Var.b(t21.d));
        }
        this.o = z70Var.N(this);
    }

    @Override // defpackage.k31
    protected final void D0(Object obj) {
        if (!(obj instanceof f30)) {
            V0(obj);
        } else {
            f30 f30Var = (f30) obj;
            U0(f30Var.a, f30Var.a());
        }
    }

    @Override // defpackage.l80
    public z70 L() {
        return this.o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.k31
    public String T() {
        return ma0.a(this) + " was cancelled";
    }

    protected void T0(Object obj) {
        F(obj);
    }

    public final void W0(p80 p80Var, Object obj, zr0 zr0Var) {
        p80Var.b(zr0Var, obj, this);
    }

    @Override // defpackage.k31, defpackage.t21
    public boolean a() {
        return super.a();
    }

    @Override // defpackage.n70
    public final z70 e() {
        return this.o;
    }

    @Override // defpackage.n70
    public final void i(Object obj) {
        Object w0 = w0(j30.d(obj, null, 1, null));
        if (w0 == l31.b) {
            return;
        }
        T0(w0);
    }

    @Override // defpackage.k31
    public final void p0(Throwable th) {
        g80.a(this.o, th);
    }

    @Override // defpackage.k31
    public String y0() {
        String b = a80.b(this.o);
        if (b == null) {
            return super.y0();
        }
        return '\"' + b + "\":" + super.y0();
    }

    protected void V0(Object obj) {
    }

    protected void U0(Throwable th, boolean z) {
    }
}
