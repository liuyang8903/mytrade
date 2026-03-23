package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class mj0 extends nj0 implements ac0 {
    private static final AtomicReferenceFieldUpdater r = AtomicReferenceFieldUpdater.newUpdater(mj0.class, Object.class, "_queue");
    private static final AtomicReferenceFieldUpdater s = AtomicReferenceFieldUpdater.newUpdater(mj0.class, Object.class, "_delayed");
    private static final AtomicIntegerFieldUpdater t = AtomicIntegerFieldUpdater.newUpdater(mj0.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class a extends b {
        private final wi o;

        public a(long j, wi wiVar) {
            super(j);
            this.o = wiVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o.o(mj0.this, qu2.a);
        }

        @Override // mj0.b
        public String toString() {
            return super.toString() + this.o;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class b implements Runnable, Comparable, ke0, hp2 {
        private volatile Object _heap;
        public long m;
        private int n = -1;

        public b(long j) {
            this.m = j;
        }

        @Override // defpackage.hp2
        public gp2 a() {
            Object obj = this._heap;
            if (obj instanceof gp2) {
                return (gp2) obj;
            }
            return null;
        }

        @Override // defpackage.hp2
        public void b(gp2 gp2Var) {
            qk2 qk2Var;
            Object obj = this._heap;
            qk2Var = pj0.a;
            if (obj == qk2Var) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = gp2Var;
        }

        @Override // java.lang.Comparable
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            long j = this.m - bVar.m;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        public final int e(long j, c cVar, mj0 mj0Var) {
            qk2 qk2Var;
            synchronized (this) {
                Object obj = this._heap;
                qk2Var = pj0.a;
                if (obj == qk2Var) {
                    return 2;
                }
                synchronized (cVar) {
                    try {
                        b bVar = (b) cVar.b();
                        if (mj0Var.a0()) {
                            return 1;
                        }
                        if (bVar == null) {
                            cVar.c = j;
                        } else {
                            long j2 = bVar.m;
                            if (j2 - j < 0) {
                                j = j2;
                            }
                            if (j - cVar.c > 0) {
                                cVar.c = j;
                            }
                        }
                        long j3 = this.m;
                        long j4 = cVar.c;
                        if (j3 - j4 < 0) {
                            this.m = j4;
                        }
                        cVar.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean f(long j) {
            return j - this.m >= 0;
        }

        @Override // defpackage.hp2
        public int getIndex() {
            return this.n;
        }

        @Override // defpackage.ke0
        public final void h() {
            qk2 qk2Var;
            qk2 qk2Var2;
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    qk2Var = pj0.a;
                    if (obj == qk2Var) {
                        return;
                    }
                    c cVar = obj instanceof c ? (c) obj : null;
                    if (cVar != null) {
                        cVar.g(this);
                    }
                    qk2Var2 = pj0.a;
                    this._heap = qk2Var2;
                    qu2 qu2Var = qu2.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.hp2
        public void setIndex(int i) {
            this.n = i;
        }

        public String toString() {
            return "Delayed[nanos=" + this.m + ']';
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c extends gp2 {
        public long c;

        public c(long j) {
            this.c = j;
        }
    }

    private final void C0() {
        b bVar;
        z.a();
        long nanoTime = System.nanoTime();
        while (true) {
            c cVar = (c) s.get(this);
            if (cVar == null || (bVar = (b) cVar.i()) == null) {
                return;
            } else {
                t0(nanoTime, bVar);
            }
        }
    }

    private final int F0(long j, b bVar) {
        if (a0()) {
            return 1;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = s;
        c cVar = (c) atomicReferenceFieldUpdater.get(this);
        if (cVar == null) {
            u.a(atomicReferenceFieldUpdater, this, null, new c(j));
            Object obj = atomicReferenceFieldUpdater.get(this);
            v11.b(obj);
            cVar = (c) obj;
        }
        return bVar.e(j, cVar, this);
    }

    private final void G0(boolean z) {
        t.set(this, z ? 1 : 0);
    }

    private final boolean H0(b bVar) {
        c cVar = (c) s.get(this);
        return (cVar != null ? (b) cVar.e() : null) == bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a0() {
        return t.get(this) != 0;
    }

    private final void w0() {
        qk2 qk2Var;
        qk2 qk2Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = r;
                qk2Var = pj0.b;
                if (u.a(atomicReferenceFieldUpdater2, this, null, qk2Var)) {
                    return;
                }
            } else {
                if (obj instanceof s81) {
                    ((s81) obj).d();
                    return;
                }
                qk2Var2 = pj0.b;
                if (obj == qk2Var2) {
                    return;
                }
                s81 s81Var = new s81(8, true);
                v11.c(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                s81Var.a((Runnable) obj);
                if (u.a(r, this, obj, s81Var)) {
                    return;
                }
            }
        }
    }

    private final Runnable x0() {
        qk2 qk2Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof s81) {
                v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                s81 s81Var = (s81) obj;
                Object j = s81Var.j();
                if (j != s81.h) {
                    return (Runnable) j;
                }
                u.a(r, this, obj, s81Var.i());
            } else {
                qk2Var = pj0.b;
                if (obj == qk2Var) {
                    return null;
                }
                if (u.a(r, this, obj, null)) {
                    v11.c(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final boolean z0(Runnable runnable) {
        qk2 qk2Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (a0()) {
                return false;
            }
            if (obj == null) {
                if (u.a(r, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof s81) {
                v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                s81 s81Var = (s81) obj;
                int a2 = s81Var.a(runnable);
                if (a2 == 0) {
                    return true;
                }
                if (a2 == 1) {
                    u.a(r, this, obj, s81Var.i());
                } else if (a2 == 2) {
                    return false;
                }
            } else {
                qk2Var = pj0.b;
                if (obj == qk2Var) {
                    return false;
                }
                s81 s81Var2 = new s81(8, true);
                v11.c(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                s81Var2.a((Runnable) obj);
                s81Var2.a(runnable);
                if (u.a(r, this, obj, s81Var2)) {
                    return true;
                }
            }
        }
    }

    protected boolean A0() {
        qk2 qk2Var;
        if (!q0()) {
            return false;
        }
        c cVar = (c) s.get(this);
        if (cVar != null && !cVar.d()) {
            return false;
        }
        Object obj = r.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof s81) {
            return ((s81) obj).g();
        }
        qk2Var = pj0.b;
        return obj == qk2Var;
    }

    public long B0() {
        hp2 hp2Var;
        if (r0()) {
            return 0L;
        }
        c cVar = (c) s.get(this);
        if (cVar != null && !cVar.d()) {
            z.a();
            long nanoTime = System.nanoTime();
            do {
                synchronized (cVar) {
                    try {
                        hp2 b2 = cVar.b();
                        if (b2 != null) {
                            b bVar = (b) b2;
                            hp2Var = bVar.f(nanoTime) ? z0(bVar) : false ? cVar.h(0) : null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (((b) hp2Var) != null);
        }
        Runnable x0 = x0();
        if (x0 == null) {
            return m0();
        }
        x0.run();
        return 0L;
    }

    protected final void D0() {
        r.set(this, null);
        s.set(this, null);
    }

    public final void E0(long j, b bVar) {
        int F0 = F0(j, bVar);
        if (F0 == 0) {
            if (H0(bVar)) {
                u0();
            }
        } else if (F0 == 1) {
            t0(j, bVar);
        } else if (F0 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    @Override // defpackage.c80
    public final void X(z70 z70Var, Runnable runnable) {
        y0(runnable);
    }

    @Override // defpackage.lj0
    protected long m0() {
        b bVar;
        qk2 qk2Var;
        if (super.m0() == 0) {
            return 0L;
        }
        Object obj = r.get(this);
        if (obj != null) {
            if (!(obj instanceof s81)) {
                qk2Var = pj0.b;
                return obj == qk2Var ? Long.MAX_VALUE : 0L;
            }
            if (!((s81) obj).g()) {
                return 0L;
            }
        }
        c cVar = (c) s.get(this);
        if (cVar == null || (bVar = (b) cVar.e()) == null) {
            return Long.MAX_VALUE;
        }
        long j = bVar.m;
        z.a();
        return z22.b(j - System.nanoTime(), 0L);
    }

    @Override // defpackage.lj0
    public void shutdown() {
        bp2.a.b();
        G0(true);
        w0();
        while (B0() <= 0) {
        }
        C0();
    }

    @Override // defpackage.ac0
    public void x(long j, wi wiVar) {
        long c2 = pj0.c(j);
        if (c2 < 4611686018427387903L) {
            z.a();
            long nanoTime = System.nanoTime();
            a aVar = new a(c2 + nanoTime, wiVar);
            E0(nanoTime, aVar);
            zi.a(wiVar, aVar);
        }
    }

    public void y0(Runnable runnable) {
        if (z0(runnable)) {
            u0();
        } else {
            ta0.u.y0(runnable);
        }
    }
}
