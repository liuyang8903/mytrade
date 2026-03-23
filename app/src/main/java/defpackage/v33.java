package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class v33 {
    private static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(v33.class, Object.class, "lastScheduledTask");
    private static final AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(v33.class, "producerIndex");
    private static final AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(v33.class, "consumerIndex");
    private static final AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(v33.class, "blockingTasksInBuffer");
    private final AtomicReferenceArray a = new AtomicReferenceArray(ChatMessage.IS_IMAGE);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    private final an2 b(an2 an2Var) {
        if (d() == 127) {
            return an2Var;
        }
        if (an2Var.n.b() == 1) {
            e.incrementAndGet(this);
        }
        int i = c.get(this) & 127;
        while (this.a.get(i) != null) {
            Thread.yield();
        }
        this.a.lazySet(i, an2Var);
        c.incrementAndGet(this);
        return null;
    }

    private final void c(an2 an2Var) {
        if (an2Var == null || an2Var.n.b() != 1) {
            return;
        }
        e.decrementAndGet(this);
    }

    private final int d() {
        return c.get(this) - d.get(this);
    }

    private final an2 i() {
        an2 an2Var;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (an2Var = (an2) this.a.getAndSet(i2, null)) != null) {
                c(an2Var);
                return an2Var;
            }
        }
    }

    private final boolean j(jt0 jt0Var) {
        an2 i = i();
        if (i == null) {
            return false;
        }
        jt0Var.a(i);
        return true;
    }

    private final an2 k(boolean z) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        an2 an2Var;
        do {
            atomicReferenceFieldUpdater = b;
            an2Var = (an2) atomicReferenceFieldUpdater.get(this);
            if (an2Var != null) {
                if ((an2Var.n.b() == 1) == z) {
                }
            }
            int i = d.get(this);
            int i2 = c.get(this);
            while (i != i2) {
                if (z && e.get(this) == 0) {
                    return null;
                }
                i2--;
                an2 m = m(i2, z);
                if (m != null) {
                    return m;
                }
            }
            return null;
        } while (!u.a(atomicReferenceFieldUpdater, this, an2Var, null));
        return an2Var;
    }

    private final an2 l(int i) {
        int i2 = d.get(this);
        int i3 = c.get(this);
        boolean z = i == 1;
        while (i2 != i3) {
            if (z && e.get(this) == 0) {
                return null;
            }
            int i4 = i2 + 1;
            an2 m = m(i2, z);
            if (m != null) {
                return m;
            }
            i2 = i4;
        }
        return null;
    }

    private final an2 m(int i, boolean z) {
        int i2 = i & 127;
        an2 an2Var = (an2) this.a.get(i2);
        if (an2Var != null) {
            if ((an2Var.n.b() == 1) == z && ak.a(this.a, i2, an2Var, null)) {
                if (z) {
                    e.decrementAndGet(this);
                }
                return an2Var;
            }
        }
        return null;
    }

    private final long o(int i, p32 p32Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        an2 an2Var;
        do {
            atomicReferenceFieldUpdater = b;
            an2Var = (an2) atomicReferenceFieldUpdater.get(this);
            if (an2Var == null) {
                return -2L;
            }
            if (((an2Var.n.b() != 1 ? 2 : 1) & i) == 0) {
                return -2L;
            }
            long a = nn2.f.a() - an2Var.m;
            long j = nn2.b;
            if (a < j) {
                return j - a;
            }
        } while (!u.a(atomicReferenceFieldUpdater, this, an2Var, null));
        p32Var.m = an2Var;
        return -1L;
    }

    public final an2 a(an2 an2Var, boolean z) {
        if (z) {
            return b(an2Var);
        }
        an2 an2Var2 = (an2) b.getAndSet(this, an2Var);
        if (an2Var2 == null) {
            return null;
        }
        return b(an2Var2);
    }

    public final int e() {
        return b.get(this) != null ? d() + 1 : d();
    }

    public final void f(jt0 jt0Var) {
        an2 an2Var = (an2) b.getAndSet(this, null);
        if (an2Var != null) {
            jt0Var.a(an2Var);
        }
        while (j(jt0Var)) {
        }
    }

    public final an2 g() {
        an2 an2Var = (an2) b.getAndSet(this, null);
        return an2Var == null ? i() : an2Var;
    }

    public final an2 h() {
        return k(true);
    }

    public final long n(int i, p32 p32Var) {
        an2 i2 = i == 3 ? i() : l(i);
        if (i2 == null) {
            return o(i, p32Var);
        }
        p32Var.m = i2;
        return -1L;
    }
}
