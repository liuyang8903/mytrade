package defpackage;

import defpackage.yd0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class zl0 extends am0 implements yd0 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater r = AtomicReferenceFieldUpdater.newUpdater(zl0.class, Object.class, "_queue$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater s = AtomicReferenceFieldUpdater.newUpdater(zl0.class, Object.class, "_delayed$volatile");
    private static final /* synthetic */ AtomicIntegerFieldUpdater t = AtomicIntegerFieldUpdater.newUpdater(zl0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private final class a extends c {
        private final mj o;

        public a(long j, mj mjVar) {
            super(j);
            this.o = mjVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o.i(zl0.this, b83.a);
        }

        @Override // zl0.c
        public String toString() {
            return super.toString() + this.o;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b extends c {
        private final Runnable o;

        public b(long j, Runnable runnable) {
            super(j);
            this.o = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o.run();
        }

        @Override // zl0.c
        public String toString() {
            return super.toString() + this.o;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class c implements Runnable, Comparable, og0, q13 {
        private volatile Object _heap;
        public long m;
        private int n = -1;

        public c(long j) {
            this.m = j;
        }

        @Override // defpackage.q13
        public p13 e() {
            Object obj = this._heap;
            if (obj instanceof p13) {
                return (p13) obj;
            }
            return null;
        }

        @Override // defpackage.og0
        public final void f() {
            sw2 sw2Var;
            sw2 sw2Var2;
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    sw2Var = cm0.a;
                    if (obj == sw2Var) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.h(this);
                    }
                    sw2Var2 = cm0.a;
                    this._heap = sw2Var2;
                    b83 b83Var = b83.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.q13
        public void g(p13 p13Var) {
            sw2 sw2Var;
            Object obj = this._heap;
            sw2Var = cm0.a;
            if (obj == sw2Var) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = p13Var;
        }

        @Override // defpackage.q13
        public int getIndex() {
            return this.n;
        }

        @Override // java.lang.Comparable
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            long j = this.m - cVar.m;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        public final int j(long j, d dVar, zl0 zl0Var) {
            sw2 sw2Var;
            synchronized (this) {
                Object obj = this._heap;
                sw2Var = cm0.a;
                if (obj == sw2Var) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVar = (c) dVar.b();
                        if (zl0Var.d0()) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.c = j;
                        } else {
                            long j2 = cVar.m;
                            if (j2 - j < 0) {
                                j = j2;
                            }
                            if (j - dVar.c > 0) {
                                dVar.c = j;
                            }
                        }
                        long j3 = this.m;
                        long j4 = dVar.c;
                        if (j3 - j4 < 0) {
                            this.m = j4;
                        }
                        dVar.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean k(long j) {
            return j - this.m >= 0;
        }

        @Override // defpackage.q13
        public void setIndex(int i) {
            this.n = i;
        }

        public String toString() {
            return "Delayed[nanos=" + this.m + ']';
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d extends p13 {
        public long c;

        public d(long j) {
            this.c = j;
        }
    }

    private final void I0() {
        sw2 sw2Var;
        sw2 sw2Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = r;
                sw2Var = cm0.b;
                if (x.a(atomicReferenceFieldUpdater2, this, null, sw2Var)) {
                    return;
                }
            } else {
                if (obj instanceof ud1) {
                    ((ud1) obj).d();
                    return;
                }
                sw2Var2 = cm0.b;
                if (obj == sw2Var2) {
                    return;
                }
                ud1 ud1Var = new ud1(8, true);
                k61.c(obj, "null cannot be cast to non-null type java.lang.Runnable");
                ud1Var.a((Runnable) obj);
                if (x.a(r, this, obj, ud1Var)) {
                    return;
                }
            }
        }
    }

    private final Runnable J0() {
        sw2 sw2Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof ud1) {
                k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                ud1 ud1Var = (ud1) obj;
                Object m = ud1Var.m();
                if (m != ud1.h) {
                    return (Runnable) m;
                }
                x.a(r, this, obj, ud1Var.l());
            } else {
                sw2Var = cm0.b;
                if (obj == sw2Var) {
                    return null;
                }
                if (x.a(r, this, obj, null)) {
                    k61.c(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final void L0() {
        q13 q13Var;
        d dVar = (d) s.get(this);
        if (dVar == null || dVar.e()) {
            return;
        }
        c0.a();
        long nanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    q13 b2 = dVar.b();
                    if (b2 != null) {
                        c cVar = (c) b2;
                        q13Var = cVar.k(nanoTime) ? M0(cVar) : false ? dVar.i(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (((c) q13Var) != null);
    }

    private final boolean M0(Runnable runnable) {
        sw2 sw2Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (d0()) {
                return false;
            }
            if (obj == null) {
                if (x.a(r, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof ud1) {
                k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                ud1 ud1Var = (ud1) obj;
                int a2 = ud1Var.a(runnable);
                if (a2 == 0) {
                    return true;
                }
                if (a2 == 1) {
                    x.a(r, this, obj, ud1Var.l());
                } else if (a2 == 2) {
                    return false;
                }
            } else {
                sw2Var = cm0.b;
                if (obj == sw2Var) {
                    return false;
                }
                ud1 ud1Var2 = new ud1(8, true);
                k61.c(obj, "null cannot be cast to non-null type java.lang.Runnable");
                ud1Var2.a((Runnable) obj);
                ud1Var2.a(runnable);
                if (x.a(r, this, obj, ud1Var2)) {
                    return true;
                }
            }
        }
    }

    private final void R0() {
        c cVar;
        c0.a();
        long nanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) s.get(this);
            if (dVar == null || (cVar = (c) dVar.j()) == null) {
                return;
            } else {
                F0(nanoTime, cVar);
            }
        }
    }

    private final int U0(long j, c cVar) {
        if (d0()) {
            return 1;
        }
        d dVar = (d) s.get(this);
        if (dVar == null) {
            x.a(s, this, null, new d(j));
            Object obj = s.get(this);
            k61.b(obj);
            dVar = (d) obj;
        }
        return cVar.j(j, dVar, this);
    }

    private final void W0(boolean z) {
        t.set(this, z ? 1 : 0);
    }

    private final boolean X0(c cVar) {
        d dVar = (d) s.get(this);
        return (dVar != null ? (c) dVar.f() : null) == cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d0() {
        return t.get(this) != 0;
    }

    @Override // defpackage.yl0
    public long B0() {
        if (C0()) {
            return 0L;
        }
        L0();
        Runnable J0 = J0();
        if (J0 == null) {
            return w0();
        }
        J0.run();
        return 0L;
    }

    @Override // defpackage.yd0
    public void E(long j, mj mjVar) {
        long c2 = cm0.c(j);
        if (c2 < 4611686018427387903L) {
            c0.a();
            long nanoTime = System.nanoTime();
            a aVar = new a(c2 + nanoTime, mjVar);
            T0(nanoTime, aVar);
            qj.a(mjVar, aVar);
        }
    }

    public void K0(Runnable runnable) {
        L0();
        if (M0(runnable)) {
            G0();
        } else {
            rc0.u.K0(runnable);
        }
    }

    protected boolean Q0() {
        sw2 sw2Var;
        if (!A0()) {
            return false;
        }
        d dVar = (d) s.get(this);
        if (dVar != null && !dVar.e()) {
            return false;
        }
        Object obj = r.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof ud1) {
            return ((ud1) obj).j();
        }
        sw2Var = cm0.b;
        return obj == sw2Var;
    }

    protected final void S0() {
        r.set(this, null);
        s.set(this, null);
    }

    public final void T0(long j, c cVar) {
        int U0 = U0(j, cVar);
        if (U0 == 0) {
            if (X0(cVar)) {
                G0();
            }
        } else if (U0 == 1) {
            F0(j, cVar);
        } else if (U0 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    protected final og0 V0(long j, Runnable runnable) {
        long c2 = cm0.c(j);
        if (c2 >= 4611686018427387903L) {
            return bw1.m;
        }
        c0.a();
        long nanoTime = System.nanoTime();
        b bVar = new b(c2 + nanoTime, runnable);
        T0(nanoTime, bVar);
        return bVar;
    }

    @Override // defpackage.m90
    public final void m0(f90 f90Var, Runnable runnable) {
        K0(runnable);
    }

    @Override // defpackage.yl0
    public void shutdown() {
        i13.a.c();
        W0(true);
        I0();
        while (B0() <= 0) {
        }
        R0();
    }

    public og0 w(long j, Runnable runnable, f90 f90Var) {
        return yd0.a.a(this, j, runnable, f90Var);
    }

    @Override // defpackage.yl0
    protected long w0() {
        c cVar;
        sw2 sw2Var;
        if (super.w0() == 0) {
            return 0L;
        }
        Object obj = r.get(this);
        if (obj != null) {
            if (!(obj instanceof ud1)) {
                sw2Var = cm0.b;
                return obj == sw2Var ? Long.MAX_VALUE : 0L;
            }
            if (!((ud1) obj).j()) {
                return 0L;
            }
        }
        d dVar = (d) s.get(this);
        if (dVar == null || (cVar = (c) dVar.f()) == null) {
            return Long.MAX_VALUE;
        }
        long j = cVar.m;
        c0.a();
        return jc2.b(j - System.nanoTime(), 0L);
    }
}
