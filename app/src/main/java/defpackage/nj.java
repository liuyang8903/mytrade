package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class nj extends pj {
    private static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(nj.class, "consumed");
    private volatile int consumed;
    private final k32 p;
    private final boolean q;

    public /* synthetic */ nj(k32 k32Var, boolean z, z70 z70Var, int i, jh jhVar, int i2, sa0 sa0Var) {
        this(k32Var, z, (i2 & 4) != 0 ? sh0.m : z70Var, (i2 & 8) != 0 ? -3 : i, (i2 & 16) != 0 ? jh.SUSPEND : jhVar);
    }

    private final void p() {
        if (this.q && r.getAndSet(this, 1) != 0) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
    }

    @Override // defpackage.pj, defpackage.vn0
    public Object b(wn0 wn0Var, n70 n70Var) {
        if (this.n != -3) {
            Object b = super.b(wn0Var, n70Var);
            return b == w11.c() ? b : qu2.a;
        }
        p();
        Object d = do0.d(wn0Var, this.p, this.q, n70Var);
        return d == w11.c() ? d : qu2.a;
    }

    @Override // defpackage.pj
    protected String e() {
        return "channel=" + this.p;
    }

    @Override // defpackage.pj
    protected Object g(px1 px1Var, n70 n70Var) {
        Object d = do0.d(new tb2(px1Var), this.p, this.q, n70Var);
        return d == w11.c() ? d : qu2.a;
    }

    @Override // defpackage.pj
    protected pj h(z70 z70Var, int i, jh jhVar) {
        return new nj(this.p, this.q, z70Var, i, jhVar);
    }

    @Override // defpackage.pj
    public vn0 i() {
        return new nj(this.p, this.q, null, 0, null, 28, null);
    }

    @Override // defpackage.pj
    public k32 o(l80 l80Var) {
        p();
        return this.n == -3 ? this.p : super.o(l80Var);
    }

    public nj(k32 k32Var, boolean z, z70 z70Var, int i, jh jhVar) {
        super(z70Var, i, jhVar);
        this.p = k32Var;
        this.q = z;
        this.consumed = 0;
    }
}
