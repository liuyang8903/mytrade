package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class fk extends hk {
    private static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(fk.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;
    private final ad2 p;
    private final boolean q;

    public /* synthetic */ fk(ad2 ad2Var, boolean z, f90 f90Var, int i, th thVar, int i2, qc0 qc0Var) {
        this(ad2Var, z, (i2 & 4) != 0 ? fk0.m : f90Var, (i2 & 8) != 0 ? -3 : i, (i2 & 16) != 0 ? th.m : thVar);
    }

    private final void q() {
        if (this.q && r.getAndSet(this, 1) != 0) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
    }

    @Override // defpackage.hk, defpackage.nr0
    public Object b(or0 or0Var, s80 s80Var) {
        if (this.n != -3) {
            Object b = super.b(or0Var, s80Var);
            return b == l61.e() ? b : b83.a;
        }
        q();
        Object d = vr0.d(or0Var, this.p, this.q, s80Var);
        return d == l61.e() ? d : b83.a;
    }

    @Override // defpackage.hk
    protected String f() {
        return "channel=" + this.p;
    }

    @Override // defpackage.hk
    protected Object i(t62 t62Var, s80 s80Var) {
        Object d = vr0.d(new sm2(t62Var), this.p, this.q, s80Var);
        return d == l61.e() ? d : b83.a;
    }

    @Override // defpackage.hk
    protected hk k(f90 f90Var, int i, th thVar) {
        return new fk(this.p, this.q, f90Var, i, thVar);
    }

    @Override // defpackage.hk
    public nr0 l() {
        return new fk(this.p, this.q, null, 0, null, 28, null);
    }

    @Override // defpackage.hk
    public ad2 o(w90 w90Var) {
        q();
        return this.n == -3 ? this.p : super.o(w90Var);
    }

    public fk(ad2 ad2Var, boolean z, f90 f90Var, int i, th thVar) {
        super(f90Var, i, thVar);
        this.p = ad2Var;
        this.q = z;
        this.consumed$volatile = 0;
    }
}
