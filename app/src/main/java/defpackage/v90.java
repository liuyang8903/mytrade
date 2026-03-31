package defpackage;

import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class v90 implements Executor, Closeable {
    public static final a t = new a(null);
    private static final /* synthetic */ AtomicLongFieldUpdater u = AtomicLongFieldUpdater.newUpdater(v90.class, "parkedWorkersStack$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater v = AtomicLongFieldUpdater.newUpdater(v90.class, "controlState$volatile");
    private static final /* synthetic */ AtomicIntegerFieldUpdater w = AtomicIntegerFieldUpdater.newUpdater(v90.class, "_isTerminated$volatile");
    public static final sw2 x = new sw2("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    public final int m;
    public final int n;
    public final long o;
    public final String p;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;
    public final nx0 q;
    public final nx0 r;
    public final ie2 s;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.m.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.q.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d {
        public static final d m = new d("CPU_ACQUIRED", 0);
        public static final d n = new d("BLOCKING", 1);
        public static final d o = new d("PARKING", 2);
        public static final d p = new d("DORMANT", 3);
        public static final d q = new d("TERMINATED", 4);
        private static final /* synthetic */ d[] r;
        private static final /* synthetic */ ll0 s;

        static {
            d[] d = d();
            r = d;
            s = ml0.a(d);
        }

        private d(String str, int i) {
        }

        private static final /* synthetic */ d[] d() {
            return new d[]{m, n, o, p, q};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) r.clone();
        }
    }

    public v90(int i, int i2, long j, String str) {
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
        this.q = new nx0();
        this.r = new nx0();
        this.s = new ie2((i + 1) * 2);
        this.controlState$volatile = i << 42;
        this._isTerminated$volatile = 0;
    }

    private final c A() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = u;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.s.b((int) (2097151 & j));
            if (cVar == null) {
                return null;
            }
            long j2 = (2097152 + j) & (-2097152);
            int x2 = x(cVar);
            if (x2 >= 0 && u.compareAndSet(this, j, x2 | j2)) {
                cVar.o(x);
                return cVar;
            }
        }
    }

    private final void U(long j, boolean z) {
        if (z || d0() || b0(j)) {
            return;
        }
        d0();
    }

    private final fz2 Y(c cVar, fz2 fz2Var, boolean z) {
        d dVar;
        if (cVar == null || (dVar = cVar.o) == d.q) {
            return fz2Var;
        }
        if (!fz2Var.n && dVar == d.n) {
            return fz2Var;
        }
        cVar.s = true;
        return cVar.m.a(fz2Var, z);
    }

    private final boolean b0(long j) {
        if (jc2.a(((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21)), 0) < this.m) {
            int e = e();
            if (e == 1 && this.m > 1) {
                e();
            }
            if (e > 0) {
                return true;
            }
        }
        return false;
    }

    private final boolean c(fz2 fz2Var) {
        return fz2Var.n ? this.r.a(fz2Var) : this.q.a(fz2Var);
    }

    static /* synthetic */ boolean c0(v90 v90Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = v.get(v90Var);
        }
        return v90Var.b0(j);
    }

    private final boolean d0() {
        c A;
        do {
            A = A();
            if (A == null) {
                return false;
            }
        } while (!c.u.compareAndSet(A, -1, 0));
        LockSupport.unpark(A);
        return true;
    }

    private final int e() {
        synchronized (this.s) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j = v.get(this);
                int i = (int) (j & 2097151);
                int a2 = jc2.a(i - ((int) ((j & 4398044413952L) >> 21)), 0);
                if (a2 >= this.m) {
                    return 0;
                }
                if (i >= this.n) {
                    return 0;
                }
                int i2 = ((int) (u().get(this) & 2097151)) + 1;
                if (i2 <= 0 || this.s.b(i2) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i2);
                this.s.c(i2, cVar);
                if (i2 != ((int) (2097151 & v.incrementAndGet(this)))) {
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

    private final c l() {
        Thread currentThread = Thread.currentThread();
        c cVar = currentThread instanceof c ? (c) currentThread : null;
        if (cVar == null || !k61.a(v90.this, this)) {
            return null;
        }
        return cVar;
    }

    public static /* synthetic */ void t(v90 v90Var, Runnable runnable, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        v90Var.q(runnable, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater u() {
        return v;
    }

    private final int x(c cVar) {
        Object g = cVar.g();
        while (g != x) {
            if (g == null) {
                return 0;
            }
            c cVar2 = (c) g;
            int f = cVar2.f();
            if (f != 0) {
                return f;
            }
            g = cVar2.g();
        }
        return -1;
    }

    public final boolean B(c cVar) {
        long j;
        int f;
        if (cVar.g() != x) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = u;
        do {
            j = atomicLongFieldUpdater.get(this);
            f = cVar.f();
            cVar.o(this.s.b((int) (2097151 & j)));
        } while (!u.compareAndSet(this, j, ((2097152 + j) & (-2097152)) | f));
        return true;
    }

    public final void E(c cVar, int i, int i2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = u;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                i3 = i2 == 0 ? x(cVar) : i2;
            }
            if (i3 >= 0) {
                if (u.compareAndSet(this, j, j2 | i3)) {
                    return;
                }
            }
        }
    }

    public final void R(fz2 fz2Var) {
        try {
            fz2Var.run();
        } catch (Throwable th) {
            try {
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
            } finally {
                c0.a();
            }
        }
    }

    public final void T(long j) {
        int i;
        fz2 fz2Var;
        if (w.compareAndSet(this, 0, 1)) {
            c l = l();
            synchronized (this.s) {
                i = (int) (u().get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b2 = this.s.b(i2);
                    k61.b(b2);
                    c cVar = (c) b2;
                    if (cVar != l) {
                        while (cVar.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cVar);
                            cVar.join(j);
                        }
                        cVar.m.j(this.r);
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
                if (l != null) {
                    fz2Var = l.e(true);
                    if (fz2Var != null) {
                        continue;
                        R(fz2Var);
                    }
                }
                fz2Var = (fz2) this.q.e();
                if (fz2Var == null && (fz2Var = (fz2) this.r.e()) == null) {
                    break;
                }
                R(fz2Var);
            }
            if (l != null) {
                l.r(d.q);
            }
            u.set(this, 0L);
            v.set(this, 0L);
        }
    }

    public final void V() {
        if (d0() || c0(this, 0L, 1, null)) {
            return;
        }
        d0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        T(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        t(this, runnable, false, false, 6, null);
    }

    public final boolean isTerminated() {
        return w.get(this) != 0;
    }

    public final fz2 j(Runnable runnable, boolean z) {
        long a2 = qz2.f.a();
        if (!(runnable instanceof fz2)) {
            return qz2.b(runnable, a2, z);
        }
        fz2 fz2Var = (fz2) runnable;
        fz2Var.m = a2;
        fz2Var.n = z;
        return fz2Var;
    }

    public final void q(Runnable runnable, boolean z, boolean z2) {
        c0.a();
        fz2 j = j(runnable, z);
        boolean z3 = j.n;
        long addAndGet = z3 ? v.addAndGet(this, 2097152L) : 0L;
        c l = l();
        fz2 Y = Y(l, j, z2);
        if (Y != null && !c(Y)) {
            throw new RejectedExecutionException(this.p + " was terminated");
        }
        boolean z4 = z2 && l != null;
        if (z3) {
            U(addAndGet, z4);
        } else {
            if (z4) {
                return;
            }
            V();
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
                int i7 = cVar.m.i();
                int i8 = b.a[cVar.o.ordinal()];
                if (i8 == 1) {
                    i3++;
                } else if (i8 == 2) {
                    i2++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i7);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i8 == 3) {
                    i++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i8 == 4) {
                    i4++;
                    if (i7 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i7);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i8 != 5) {
                        throw new yv1();
                    }
                    i5++;
                }
            }
        }
        long j = v.get(this);
        return this.p + '@' + kc0.b(this) + "[Pool Size {core = " + this.m + ", max = " + this.n + "}, Worker States {CPU = " + i + ", blocking = " + i2 + ", parked = " + i3 + ", dormant = " + i4 + ", terminated = " + i5 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.q.c() + ", global blocking queue size = " + this.r.c() + ", Control State {created workers= " + ((int) (2097151 & j)) + ", blocking tasks = " + ((int) ((4398044413952L & j) >> 21)) + ", CPUs acquired = " + (this.m - ((int) ((9223367638808264704L & j) >> 42))) + "}]";
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public final class c extends Thread {
        private static final /* synthetic */ AtomicIntegerFieldUpdater u = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");
        private volatile int indexInArray;
        public final vi3 m;
        private final hd2 n;
        private volatile Object nextParkedWorker;
        public d o;
        private long p;
        private long q;
        private int r;
        public boolean s;
        private volatile /* synthetic */ int workerCtl$volatile;

        private c() {
            setDaemon(true);
            setContextClassLoader(v90.this.getClass().getClassLoader());
            this.m = new vi3();
            this.n = new hd2();
            this.o = d.p;
            this.nextParkedWorker = v90.x;
            int nanoTime = (int) System.nanoTime();
            this.r = nanoTime == 0 ? 42 : nanoTime;
        }

        private final void b(fz2 fz2Var) {
            this.p = 0L;
            if (this.o == d.o) {
                this.o = d.n;
            }
            if (!fz2Var.n) {
                v90.this.R(fz2Var);
                return;
            }
            if (r(d.n)) {
                v90.this.V();
            }
            v90.this.R(fz2Var);
            v90.u().addAndGet(v90.this, -2097152L);
            if (this.o != d.q) {
                this.o = d.p;
            }
        }

        private final fz2 c(boolean z) {
            fz2 l;
            fz2 l2;
            if (z) {
                boolean z2 = j(v90.this.m * 2) == 0;
                if (z2 && (l2 = l()) != null) {
                    return l2;
                }
                fz2 k = this.m.k();
                if (k != null) {
                    return k;
                }
                if (!z2 && (l = l()) != null) {
                    return l;
                }
            } else {
                fz2 l3 = l();
                if (l3 != null) {
                    return l3;
                }
            }
            return s(3);
        }

        private final fz2 d() {
            fz2 l = this.m.l();
            if (l != null) {
                return l;
            }
            fz2 fz2Var = (fz2) v90.this.r.e();
            return fz2Var == null ? s(1) : fz2Var;
        }

        private final boolean i() {
            return this.nextParkedWorker != v90.x;
        }

        private final void k() {
            if (this.p == 0) {
                this.p = System.nanoTime() + v90.this.o;
            }
            LockSupport.parkNanos(v90.this.o);
            if (System.nanoTime() - this.p >= 0) {
                this.p = 0L;
                t();
            }
        }

        private final fz2 l() {
            if (j(2) == 0) {
                fz2 fz2Var = (fz2) v90.this.q.e();
                return fz2Var != null ? fz2Var : (fz2) v90.this.r.e();
            }
            fz2 fz2Var2 = (fz2) v90.this.r.e();
            return fz2Var2 != null ? fz2Var2 : (fz2) v90.this.q.e();
        }

        private final void m() {
            loop0: while (true) {
                boolean z = false;
                while (!v90.this.isTerminated() && this.o != d.q) {
                    fz2 e = e(this.s);
                    if (e != null) {
                        this.q = 0L;
                        b(e);
                    } else {
                        this.s = false;
                        if (this.q == 0) {
                            q();
                        } else if (z) {
                            r(d.o);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.q);
                            this.q = 0L;
                        } else {
                            z = true;
                        }
                    }
                }
            }
            r(d.q);
        }

        private final boolean p() {
            long j;
            if (this.o == d.m) {
                return true;
            }
            v90 v90Var = v90.this;
            AtomicLongFieldUpdater u2 = v90.u();
            do {
                j = u2.get(v90Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    return false;
                }
            } while (!v90.u().compareAndSet(v90Var, j, j - 4398046511104L));
            this.o = d.m;
            return true;
        }

        private final void q() {
            if (!i()) {
                v90.this.B(this);
                return;
            }
            u.set(this, -1);
            while (i() && u.get(this) == -1 && !v90.this.isTerminated() && this.o != d.q) {
                r(d.o);
                Thread.interrupted();
                k();
            }
        }

        private final fz2 s(int i) {
            int i2 = (int) (v90.u().get(v90.this) & 2097151);
            if (i2 < 2) {
                return null;
            }
            int j = j(i2);
            v90 v90Var = v90.this;
            long j2 = Long.MAX_VALUE;
            for (int i3 = 0; i3 < i2; i3++) {
                j++;
                if (j > i2) {
                    j = 1;
                }
                c cVar = (c) v90Var.s.b(j);
                if (cVar != null && cVar != this) {
                    long r = cVar.m.r(i, this.n);
                    if (r == -1) {
                        hd2 hd2Var = this.n;
                        fz2 fz2Var = (fz2) hd2Var.m;
                        hd2Var.m = null;
                        return fz2Var;
                    }
                    if (r > 0) {
                        j2 = Math.min(j2, r);
                    }
                }
            }
            if (j2 == Long.MAX_VALUE) {
                j2 = 0;
            }
            this.q = j2;
            return null;
        }

        private final void t() {
            v90 v90Var = v90.this;
            synchronized (v90Var.s) {
                try {
                    if (v90Var.isTerminated()) {
                        return;
                    }
                    if (((int) (v90.u().get(v90Var) & 2097151)) <= v90Var.m) {
                        return;
                    }
                    if (u.compareAndSet(this, -1, 1)) {
                        int i = this.indexInArray;
                        n(0);
                        v90Var.E(this, i, 0);
                        int andDecrement = (int) (2097151 & v90.u().getAndDecrement(v90Var));
                        if (andDecrement != i) {
                            Object b = v90Var.s.b(andDecrement);
                            k61.b(b);
                            c cVar = (c) b;
                            v90Var.s.c(i, cVar);
                            cVar.n(i);
                            v90Var.E(cVar, andDecrement, i);
                        }
                        v90Var.s.c(andDecrement, null);
                        b83 b83Var = b83.a;
                        this.o = d.q;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final fz2 e(boolean z) {
            return p() ? c(z) : d();
        }

        public final int f() {
            return this.indexInArray;
        }

        public final Object g() {
            return this.nextParkedWorker;
        }

        public final int j(int i) {
            int i2 = this.r;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >> 17);
            int i5 = i4 ^ (i4 << 5);
            this.r = i5;
            int i6 = i - 1;
            return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
        }

        public final void n(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(v90.this.p);
            sb.append("-worker-");
            sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        public final void o(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean r(d dVar) {
            d dVar2 = this.o;
            boolean z = dVar2 == d.m;
            if (z) {
                v90.u().addAndGet(v90.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.o = dVar;
            }
            return z;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m();
        }

        public c(v90 v90Var, int i) {
            this();
            n(i);
        }
    }
}
