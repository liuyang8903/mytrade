package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class k80 implements Executor, Closeable {
    public static final a t = new a(null);
    private static final AtomicLongFieldUpdater u = AtomicLongFieldUpdater.newUpdater(k80.class, "parkedWorkersStack");
    private static final AtomicLongFieldUpdater v = AtomicLongFieldUpdater.newUpdater(k80.class, "controlState");
    private static final AtomicIntegerFieldUpdater w = AtomicIntegerFieldUpdater.newUpdater(k80.class, "_isTerminated");
    public static final qk2 x = new qk2("NOT_IN_STACK");
    private volatile int _isTerminated;
    private volatile long controlState;
    public final int m;
    public final int n;
    public final long o;
    public final String p;
    private volatile long parkedWorkersStack;
    public final jt0 q;
    public final jt0 r;
    public final o42 s;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public k80(int i, int i2, long j, String str) {
        this.m = i;
        this.n = i2;
        this.o = j;
        this.p = str;
        if (i < 1) {
            throw new IllegalArgumentException(("Core pool size " + i + " should be at least 1").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(("Max pool size " + i2 + " should be greater than or equals to core pool size " + i).toString());
        }
        if (i2 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i2 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.q = new jt0();
        this.r = new jt0();
        this.s = new o42((i + 1) * 2);
        this.controlState = i << 42;
        this._isTerminated = 0;
    }

    private final void N(long j, boolean z) {
        if (z || X() || V(j)) {
            return;
        }
        X();
    }

    private final an2 S(c cVar, an2 an2Var, boolean z) {
        if (cVar == null || cVar.o == d.TERMINATED) {
            return an2Var;
        }
        if (an2Var.n.b() == 0 && cVar.o == d.BLOCKING) {
            return an2Var;
        }
        cVar.s = true;
        return cVar.m.a(an2Var, z);
    }

    private final boolean V(long j) {
        if (z22.a(((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21)), 0) < this.m) {
            int c2 = c();
            if (c2 == 1 && this.m > 1) {
                c();
            }
            if (c2 > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean W(k80 k80Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = v.get(k80Var);
        }
        return k80Var.V(j);
    }

    private final boolean X() {
        c s;
        do {
            s = s();
            if (s == null) {
                return false;
            }
        } while (!c.j().compareAndSet(s, -1, 0));
        LockSupport.unpark(s);
        return true;
    }

    private final boolean b(an2 an2Var) {
        return an2Var.n.b() == 1 ? this.r.a(an2Var) : this.q.a(an2Var);
    }

    private final int c() {
        synchronized (this.s) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = v;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int a2 = z22.a(i - ((int) ((j & 4398044413952L) >> 21)), 0);
                if (a2 >= this.m) {
                    return 0;
                }
                if (i >= this.n) {
                    return 0;
                }
                int i2 = ((int) (v.get(this) & 2097151)) + 1;
                if (i2 <= 0 || this.s.b(i2) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i2);
                this.s.c(i2, cVar);
                if (i2 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i3 = a2 + 1;
                cVar.start();
                return i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final c j() {
        Thread currentThread = Thread.currentThread();
        c cVar = currentThread instanceof c ? (c) currentThread : null;
        if (cVar == null || !v11.a(k80.this, this)) {
            return null;
        }
        return cVar;
    }

    public static /* synthetic */ void q(k80 k80Var, Runnable runnable, en2 en2Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            en2Var = nn2.g;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        k80Var.n(runnable, en2Var, z);
    }

    private final int r(c cVar) {
        Object i = cVar.i();
        while (i != x) {
            if (i == null) {
                return 0;
            }
            c cVar2 = (c) i;
            int h = cVar2.h();
            if (h != 0) {
                return h;
            }
            i = cVar2.i();
        }
        return -1;
    }

    private final c s() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = u;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.s.b((int) (2097151 & j));
            if (cVar == null) {
                return null;
            }
            long j2 = (2097152 + j) & (-2097152);
            int r = r(cVar);
            if (r >= 0 && u.compareAndSet(this, j, r | j2)) {
                cVar.r(x);
                return cVar;
            }
        }
    }

    public final void I(an2 an2Var) {
        try {
            an2Var.run();
        } catch (Throwable th) {
            try {
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
            } finally {
                z.a();
            }
        }
    }

    public final void M(long j) {
        int i;
        an2 an2Var;
        if (w.compareAndSet(this, 0, 1)) {
            c j2 = j();
            synchronized (this.s) {
                i = (int) (v.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b2 = this.s.b(i2);
                    v11.b(b2);
                    c cVar = (c) b2;
                    if (cVar != j2) {
                        while (cVar.isAlive()) {
                            LockSupport.unpark(cVar);
                            cVar.join(j);
                        }
                        cVar.m.f(this.r);
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.r.b();
            this.q.b();
            while (true) {
                if (j2 != null) {
                    an2Var = j2.g(true);
                    if (an2Var != null) {
                        continue;
                        I(an2Var);
                    }
                }
                an2Var = (an2) this.q.d();
                if (an2Var == null && (an2Var = (an2) this.r.d()) == null) {
                    break;
                }
                I(an2Var);
            }
            if (j2 != null) {
                j2.u(d.TERMINATED);
            }
            u.set(this, 0L);
            v.set(this, 0L);
        }
    }

    public final void P() {
        if (X() || W(this, 0L, 1, null)) {
            return;
        }
        X();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        M(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        q(this, runnable, null, false, 6, null);
    }

    public final an2 g(Runnable runnable, en2 en2Var) {
        long a2 = nn2.f.a();
        if (!(runnable instanceof an2)) {
            return new kn2(runnable, a2, en2Var);
        }
        an2 an2Var = (an2) runnable;
        an2Var.m = a2;
        an2Var.n = en2Var;
        return an2Var;
    }

    public final boolean isTerminated() {
        return w.get(this) != 0;
    }

    public final void n(Runnable runnable, en2 en2Var, boolean z) {
        z.a();
        an2 g = g(runnable, en2Var);
        boolean z2 = false;
        boolean z3 = g.n.b() == 1;
        long addAndGet = z3 ? v.addAndGet(this, 2097152L) : 0L;
        c j = j();
        an2 S = S(j, g, z);
        if (S != null && !b(S)) {
            throw new RejectedExecutionException(this.p + " was terminated");
        }
        if (z && j != null) {
            z2 = true;
        }
        if (z3) {
            N(addAndGet, z2);
        } else {
            if (z2) {
                return;
            }
            P();
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int a2 = this.s.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a2; i6++) {
            c cVar = (c) this.s.b(i6);
            if (cVar != null) {
                int e = cVar.m.e();
                int i7 = b.a[cVar.o.ordinal()];
                if (i7 == 1) {
                    i3++;
                } else if (i7 == 2) {
                    i2++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(e);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i7 == 3) {
                    i++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(e);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i7 == 4) {
                    i4++;
                    if (e > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(e);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (i7 == 5) {
                    i5++;
                }
            }
        }
        long j = v.get(this);
        return this.p + '@' + ma0.b(this) + "[Pool Size {core = " + this.m + ", max = " + this.n + "}, Worker States {CPU = " + i + ", blocking = " + i2 + ", parked = " + i3 + ", dormant = " + i4 + ", terminated = " + i5 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.q.c() + ", global blocking queue size = " + this.r.c() + ", Control State {created workers= " + ((int) (2097151 & j)) + ", blocking tasks = " + ((int) ((4398044413952L & j) >> 21)) + ", CPUs acquired = " + (this.m - ((int) ((9223367638808264704L & j) >> 42))) + "}]";
    }

    public final boolean v(c cVar) {
        long j;
        int h;
        if (cVar.i() != x) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = u;
        do {
            j = atomicLongFieldUpdater.get(this);
            h = cVar.h();
            cVar.r(this.s.b((int) (2097151 & j)));
        } while (!u.compareAndSet(this, j, ((2097152 + j) & (-2097152)) | h));
        return true;
    }

    public final void x(c cVar, int i, int i2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = u;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                i3 = i2 == 0 ? r(cVar) : i2;
            }
            if (i3 >= 0 && u.compareAndSet(this, j, j2 | i3)) {
                return;
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public final class c extends Thread {
        private static final AtomicIntegerFieldUpdater u = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");
        private volatile int indexInArray;
        public final v33 m;
        private final p32 n;
        private volatile Object nextParkedWorker;
        public d o;
        private long p;
        private long q;
        private int r;
        public boolean s;
        private volatile int workerCtl;

        private c() {
            setDaemon(true);
            this.m = new v33();
            this.n = new p32();
            this.o = d.DORMANT;
            this.nextParkedWorker = k80.x;
            this.r = x22.m.b();
        }

        private final void b(int i) {
            if (i == 0) {
                return;
            }
            k80.v.addAndGet(k80.this, -2097152L);
            if (this.o != d.TERMINATED) {
                this.o = d.DORMANT;
            }
        }

        private final void c(int i) {
            if (i != 0 && u(d.BLOCKING)) {
                k80.this.P();
            }
        }

        private final void d(an2 an2Var) {
            int b = an2Var.n.b();
            k(b);
            c(b);
            k80.this.I(an2Var);
            b(b);
        }

        private final an2 e(boolean z) {
            an2 o;
            an2 o2;
            if (z) {
                boolean z2 = m(k80.this.m * 2) == 0;
                if (z2 && (o2 = o()) != null) {
                    return o2;
                }
                an2 g = this.m.g();
                if (g != null) {
                    return g;
                }
                if (!z2 && (o = o()) != null) {
                    return o;
                }
            } else {
                an2 o3 = o();
                if (o3 != null) {
                    return o3;
                }
            }
            return v(3);
        }

        private final an2 f() {
            an2 h = this.m.h();
            if (h != null) {
                return h;
            }
            an2 an2Var = (an2) k80.this.r.d();
            return an2Var == null ? v(1) : an2Var;
        }

        public static final AtomicIntegerFieldUpdater j() {
            return u;
        }

        private final void k(int i) {
            this.p = 0L;
            if (this.o == d.PARKING) {
                this.o = d.BLOCKING;
            }
        }

        private final boolean l() {
            return this.nextParkedWorker != k80.x;
        }

        private final void n() {
            if (this.p == 0) {
                this.p = System.nanoTime() + k80.this.o;
            }
            LockSupport.parkNanos(k80.this.o);
            if (System.nanoTime() - this.p >= 0) {
                this.p = 0L;
                w();
            }
        }

        private final an2 o() {
            if (m(2) == 0) {
                an2 an2Var = (an2) k80.this.q.d();
                return an2Var != null ? an2Var : (an2) k80.this.r.d();
            }
            an2 an2Var2 = (an2) k80.this.r.d();
            return an2Var2 != null ? an2Var2 : (an2) k80.this.q.d();
        }

        private final void p() {
            loop0: while (true) {
                boolean z = false;
                while (!k80.this.isTerminated() && this.o != d.TERMINATED) {
                    an2 g = g(this.s);
                    if (g != null) {
                        this.q = 0L;
                        d(g);
                    } else {
                        this.s = false;
                        if (this.q == 0) {
                            t();
                        } else if (z) {
                            u(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.q);
                            this.q = 0L;
                        } else {
                            z = true;
                        }
                    }
                }
            }
            u(d.TERMINATED);
        }

        private final boolean s() {
            long j;
            if (this.o == d.CPU_ACQUIRED) {
                return true;
            }
            k80 k80Var = k80.this;
            AtomicLongFieldUpdater atomicLongFieldUpdater = k80.v;
            do {
                j = atomicLongFieldUpdater.get(k80Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    return false;
                }
            } while (!k80.v.compareAndSet(k80Var, j, j - 4398046511104L));
            this.o = d.CPU_ACQUIRED;
            return true;
        }

        private final void t() {
            if (!l()) {
                k80.this.v(this);
                return;
            }
            u.set(this, -1);
            while (l() && u.get(this) == -1 && !k80.this.isTerminated() && this.o != d.TERMINATED) {
                u(d.PARKING);
                Thread.interrupted();
                n();
            }
        }

        private final an2 v(int i) {
            int i2 = (int) (k80.v.get(k80.this) & 2097151);
            if (i2 < 2) {
                return null;
            }
            int m = m(i2);
            k80 k80Var = k80.this;
            long j = Long.MAX_VALUE;
            for (int i3 = 0; i3 < i2; i3++) {
                m++;
                if (m > i2) {
                    m = 1;
                }
                c cVar = (c) k80Var.s.b(m);
                if (cVar != null && cVar != this) {
                    long n = cVar.m.n(i, this.n);
                    if (n == -1) {
                        p32 p32Var = this.n;
                        an2 an2Var = (an2) p32Var.m;
                        p32Var.m = null;
                        return an2Var;
                    }
                    if (n > 0) {
                        j = Math.min(j, n);
                    }
                }
            }
            if (j == Long.MAX_VALUE) {
                j = 0;
            }
            this.q = j;
            return null;
        }

        private final void w() {
            k80 k80Var = k80.this;
            synchronized (k80Var.s) {
                try {
                    if (k80Var.isTerminated()) {
                        return;
                    }
                    if (((int) (k80.v.get(k80Var) & 2097151)) <= k80Var.m) {
                        return;
                    }
                    if (u.compareAndSet(this, -1, 1)) {
                        int i = this.indexInArray;
                        q(0);
                        k80Var.x(this, i, 0);
                        int andDecrement = (int) (2097151 & k80.v.getAndDecrement(k80Var));
                        if (andDecrement != i) {
                            Object b = k80Var.s.b(andDecrement);
                            v11.b(b);
                            c cVar = (c) b;
                            k80Var.s.c(i, cVar);
                            cVar.q(i);
                            k80Var.x(cVar, andDecrement, i);
                        }
                        k80Var.s.c(andDecrement, null);
                        qu2 qu2Var = qu2.a;
                        this.o = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final an2 g(boolean z) {
            return s() ? e(z) : f();
        }

        public final int h() {
            return this.indexInArray;
        }

        public final Object i() {
            return this.nextParkedWorker;
        }

        public final int m(int i) {
            int i2 = this.r;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.r = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
        }

        public final void q(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(k80.this.p);
            sb.append("-worker-");
            sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        public final void r(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            p();
        }

        public final boolean u(d dVar) {
            d dVar2 = this.o;
            boolean z = dVar2 == d.CPU_ACQUIRED;
            if (z) {
                k80.v.addAndGet(k80.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.o = dVar;
            }
            return z;
        }

        public c(k80 k80Var, int i) {
            this();
            q(i);
        }
    }
}
