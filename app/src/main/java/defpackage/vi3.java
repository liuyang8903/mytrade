package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class vi3 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(vi3.class, Object.class, "lastScheduledTask$volatile");
    private static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(vi3.class, "producerIndex$volatile");
    private static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(vi3.class, "consumerIndex$volatile");
    private static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(vi3.class, "blockingTasksInBuffer$volatile");
    private final AtomicReferenceArray a = new AtomicReferenceArray(ChatMessage.IS_IMAGE);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    private final fz2 b(fz2 fz2Var) {
        if (e() == 127) {
            return fz2Var;
        }
        if (fz2Var.n) {
            e.incrementAndGet(this);
        }
        int i = c.get(this) & 127;
        while (this.a.get(i) != null) {
            Thread.yield();
        }
        this.a.lazySet(i, fz2Var);
        c.incrementAndGet(this);
        return null;
    }

    private final void c(fz2 fz2Var) {
        if (fz2Var == null || !fz2Var.n) {
            return;
        }
        e.decrementAndGet(this);
    }

    private final int e() {
        return c.get(this) - d.get(this);
    }

    private final fz2 m() {
        fz2 fz2Var;
        while (true) {
            int i = d.get(this);
            if (i - c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (d.compareAndSet(this, i, i + 1) && (fz2Var = (fz2) this.a.getAndSet(i2, null)) != null) {
                c(fz2Var);
                return fz2Var;
            }
        }
    }

    private final boolean n(nx0 nx0Var) {
        fz2 m = m();
        if (m == null) {
            return false;
        }
        nx0Var.a(m);
        return true;
    }

    private final fz2 o(boolean z) {
        fz2 fz2Var;
        do {
            fz2Var = (fz2) b.get(this);
            if (fz2Var == null || fz2Var.n != z) {
                int i = d.get(this);
                int i2 = c.get(this);
                while (i != i2) {
                    if (z && e.get(this) == 0) {
                        return null;
                    }
                    i2--;
                    fz2 q = q(i2, z);
                    if (q != null) {
                        return q;
                    }
                }
                return null;
            }
        } while (!x.a(b, this, fz2Var, null));
        return fz2Var;
    }

    private final fz2 p(int i) {
        int i2 = d.get(this);
        int i3 = c.get(this);
        boolean z = i == 1;
        while (i2 != i3) {
            if (z && e.get(this) == 0) {
                return null;
            }
            int i4 = i2 + 1;
            fz2 q = q(i2, z);
            if (q != null) {
                return q;
            }
            i2 = i4;
        }
        return null;
    }

    private final fz2 q(int i, boolean z) {
        int i2 = i & 127;
        fz2 fz2Var = (fz2) this.a.get(i2);
        if (fz2Var == null || fz2Var.n != z || !sk.a(this.a, i2, fz2Var, null)) {
            return null;
        }
        if (z) {
            e.decrementAndGet(this);
        }
        return fz2Var;
    }

    private final long s(int i, hd2 hd2Var) {
        fz2 fz2Var;
        do {
            fz2Var = (fz2) b.get(this);
            if (fz2Var == null) {
                return -2L;
            }
            if (((fz2Var.n ? 1 : 2) & i) == 0) {
                return -2L;
            }
            long a = qz2.f.a() - fz2Var.m;
            long j = qz2.b;
            if (a < j) {
                return j - a;
            }
        } while (!x.a(b, this, fz2Var, null));
        hd2Var.m = fz2Var;
        return -1L;
    }

    public final fz2 a(fz2 fz2Var, boolean z) {
        if (z) {
            return b(fz2Var);
        }
        fz2 fz2Var2 = (fz2) b.getAndSet(this, fz2Var);
        if (fz2Var2 == null) {
            return null;
        }
        return b(fz2Var2);
    }

    public final int i() {
        return b.get(this) != null ? e() + 1 : e();
    }

    public final void j(nx0 nx0Var) {
        fz2 fz2Var = (fz2) b.getAndSet(this, null);
        if (fz2Var != null) {
            nx0Var.a(fz2Var);
        }
        while (n(nx0Var)) {
        }
    }

    public final fz2 k() {
        fz2 fz2Var = (fz2) b.getAndSet(this, null);
        return fz2Var == null ? m() : fz2Var;
    }

    public final fz2 l() {
        return o(true);
    }

    public final long r(int i, hd2 hd2Var) {
        fz2 m = i == 3 ? m() : p(i);
        if (m == null) {
            return s(i, hd2Var);
        }
        hd2Var.m = m;
        return -1L;
    }
}
