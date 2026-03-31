package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class gk extends g implements ek {
    private final ek p;

    public gk(f90 f90Var, ek ekVar, boolean z, boolean z2) {
        super(f90Var, z, z2);
        this.p = ekVar;
    }

    @Override // defpackage.e81
    public void K(Throwable th) {
        CancellationException O0 = e81.O0(this, th, null, 1, null);
        this.p.e(O0);
        I(O0);
    }

    @Override // defpackage.jm2
    public void a(nv0 nv0Var) {
        this.p.a(nv0Var);
    }

    protected final ek a1() {
        return this.p;
    }

    @Override // defpackage.ad2
    public Object d(s80 s80Var) {
        Object d = this.p.d(s80Var);
        l61.e();
        return d;
    }

    @Override // defpackage.e81, defpackage.p71
    public final void e(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new q71(N(), null, this);
        }
        K(cancellationException);
    }

    @Override // defpackage.jm2
    public Object g(Object obj, s80 s80Var) {
        return this.p.g(obj, s80Var);
    }

    @Override // defpackage.ad2
    public Object h() {
        return this.p.h();
    }

    @Override // defpackage.ad2
    public ok iterator() {
        return this.p.iterator();
    }

    @Override // defpackage.jm2
    public boolean m(Throwable th) {
        return this.p.m(th);
    }

    @Override // defpackage.ad2
    public Object o(s80 s80Var) {
        return this.p.o(s80Var);
    }

    @Override // defpackage.jm2
    public Object r(Object obj) {
        return this.p.r(obj);
    }

    @Override // defpackage.jm2
    public boolean s() {
        return this.p.s();
    }

    public final ek Z0() {
        return this;
    }
}
