package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class g extends e81 implements p71, s80, w90 {
    private final f90 o;

    public g(f90 f90Var, boolean z, boolean z2) {
        super(z2);
        if (z) {
            s0((p71) f90Var.c(p71.d));
        }
        this.o = f90Var.U(this);
    }

    @Override // defpackage.e81
    public String A0() {
        String g = j90.g(this.o);
        if (g == null) {
            return super.A0();
        }
        return '\"' + g + "\":" + super.A0();
    }

    @Override // defpackage.w90
    public f90 E() {
        return this.o;
    }

    @Override // defpackage.e81
    protected final void F0(Object obj) {
        if (!(obj instanceof f40)) {
            X0(obj);
        } else {
            f40 f40Var = (f40) obj;
            W0(f40Var.a, f40Var.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.e81
    public String N() {
        return kc0.a(this) + " was cancelled";
    }

    protected void V0(Object obj) {
        F(obj);
    }

    public final void Y0(aa0 aa0Var, Object obj, bw0 bw0Var) {
        aa0Var.e(bw0Var, obj, this);
    }

    @Override // defpackage.e81, defpackage.p71
    public boolean b() {
        return super.b();
    }

    @Override // defpackage.s80
    public final f90 getContext() {
        return this.o;
    }

    @Override // defpackage.e81
    public final void r0(Throwable th) {
        q90.a(this.o, th);
    }

    @Override // defpackage.s80
    public final void resumeWith(Object obj) {
        Object z0 = z0(h40.b(obj));
        if (z0 == f81.b) {
            return;
        }
        V0(z0);
    }

    protected void X0(Object obj) {
    }

    protected void W0(Throwable th, boolean z) {
    }
}
