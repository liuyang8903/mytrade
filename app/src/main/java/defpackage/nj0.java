package defpackage;

import defpackage.mj0;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class nj0 extends lj0 {
    protected abstract Thread s0();

    protected void t0(long j, mj0.b bVar) {
        ta0.u.E0(j, bVar);
    }

    protected final void u0() {
        Thread s0 = s0();
        if (Thread.currentThread() != s0) {
            z.a();
            LockSupport.unpark(s0);
        }
    }
}
