package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ua2 extends s40 implements ho1 {
    private static final AtomicIntegerFieldUpdater p = AtomicIntegerFieldUpdater.newUpdater(ua2.class, "cleanedAndPointers");
    private volatile int cleanedAndPointers;
    public final long o;

    public ua2(long j, ua2 ua2Var, int i) {
        super(ua2Var);
        this.o = j;
        this.cleanedAndPointers = i << 16;
    }

    @Override // defpackage.s40
    public boolean h() {
        return p.get(this) == n() && !i();
    }

    public final boolean m() {
        return p.addAndGet(this, -65536) == n() && !i();
    }

    public abstract int n();

    public abstract void o(int i, Throwable th, z70 z70Var);

    public final void p() {
        if (p.incrementAndGet(this) == n()) {
            k();
        }
    }

    public final boolean q() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = p;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            if (i == n() && !i()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 65536 + i));
        return true;
    }
}
