package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class i21 extends v21 {
    private static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(i21.class, "_invoked");
    private volatile int _invoked;
    private final lr0 q;

    public i21(lr0 lr0Var) {
        this.q = lr0Var;
    }

    @Override // defpackage.lr0
    public /* bridge */ /* synthetic */ Object g(Object obj) {
        z((Throwable) obj);
        return qu2.a;
    }

    @Override // defpackage.h30
    public void z(Throwable th) {
        if (r.compareAndSet(this, 0, 1)) {
            this.q.g(th);
        }
    }
}
