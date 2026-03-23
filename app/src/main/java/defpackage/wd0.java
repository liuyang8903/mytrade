package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class wd0 extends s92 {
    private static final AtomicIntegerFieldUpdater q = AtomicIntegerFieldUpdater.newUpdater(wd0.class, "_decision");
    private volatile int _decision;

    public wd0(z70 z70Var, n70 n70Var) {
        super(z70Var, n70Var);
    }

    private final boolean Y0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = q;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!q.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean Z0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = q;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!q.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // defpackage.s92, defpackage.k31
    protected void F(Object obj) {
        T0(obj);
    }

    @Override // defpackage.s92, defpackage.g
    protected void T0(Object obj) {
        if (Y0()) {
            return;
        }
        vd0.c(w11.b(this.p), j30.a(obj, this.p), null, 2, null);
    }

    public final Object X0() {
        if (Z0()) {
            return w11.c();
        }
        Object h = l31.h(n0());
        if (h instanceof f30) {
            throw ((f30) h).a;
        }
        return h;
    }
}
