package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class oj extends g implements mj {
    private final mj p;

    public oj(z70 z70Var, mj mjVar, boolean z, boolean z2) {
        super(z70Var, z, z2);
        this.p = mjVar;
    }

    @Override // defpackage.k31
    public void O(Throwable th) {
        CancellationException M0 = k31.M0(this, th, null, 1, null);
        this.p.c(M0);
        J(M0);
    }

    protected final mj Y0() {
        return this.p;
    }

    @Override // defpackage.k31, defpackage.t21
    public final void c(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new u21(T(), null, this);
        }
        O(cancellationException);
    }

    @Override // defpackage.kb2
    public void d(lr0 lr0Var) {
        this.p.d(lr0Var);
    }

    @Override // defpackage.k32
    public Object f(n70 n70Var) {
        Object f = this.p.f(n70Var);
        w11.c();
        return f;
    }

    @Override // defpackage.k32
    public wj iterator() {
        return this.p.iterator();
    }

    @Override // defpackage.kb2
    public Object l(Object obj, n70 n70Var) {
        return this.p.l(obj, n70Var);
    }

    @Override // defpackage.k32
    public Object m() {
        return this.p.m();
    }

    @Override // defpackage.kb2
    public boolean t(Throwable th) {
        return this.p.t(th);
    }

    @Override // defpackage.kb2
    public Object y(Object obj) {
        return this.p.y(obj);
    }

    @Override // defpackage.kb2
    public boolean z() {
        return this.p.z();
    }

    public final mj X0() {
        return this;
    }
}
