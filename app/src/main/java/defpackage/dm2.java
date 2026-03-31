package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class dm2 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater o = AtomicReferenceFieldUpdater.newUpdater(dm2.class, Object.class, "head$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater p = AtomicLongFieldUpdater.newUpdater(dm2.class, "deqIdx$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater q = AtomicReferenceFieldUpdater.newUpdater(dm2.class, Object.class, "tail$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(dm2.class, "enqIdx$volatile");
    private static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(dm2.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private final int m;
    private final dw0 n;
    private volatile /* synthetic */ Object tail$volatile;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class a extends ow0 implements bw0 {
        public static final a v = new a();

        a() {
            super(2, fm2.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // defpackage.bw0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return k(((Number) obj).longValue(), (gm2) obj2);
        }

        public final gm2 k(long j, gm2 gm2Var) {
            gm2 j2;
            j2 = fm2.j(j, gm2Var);
            return j2;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class b extends ow0 implements bw0 {
        public static final b v = new b();

        b() {
            super(2, fm2.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // defpackage.bw0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return k(((Number) obj).longValue(), (gm2) obj2);
        }

        public final gm2 k(long j, gm2 gm2Var) {
            gm2 j2;
            j2 = fm2.j(j, gm2Var);
            return j2;
        }
    }

    public dm2(int i, int i2) {
        this.m = i;
        if (i <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i).toString());
        }
        if (i2 < 0 || i2 > i) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i).toString());
        }
        gm2 gm2Var = new gm2(0L, null, 2);
        this.head$volatile = gm2Var;
        this.tail$volatile = gm2Var;
        this._availablePermits$volatile = i - i2;
        this.n = new dw0() { // from class: cm2
            @Override // defpackage.dw0
            public final Object b(Object obj, Object obj2, Object obj3) {
                b83 s2;
                s2 = dm2.s(dm2.this, (Throwable) obj, (b83) obj2, (f90) obj3);
                return s2;
            }
        };
    }

    private final Object j(s80 s80Var) {
        oj b2 = qj.b(l61.c(s80Var));
        try {
            if (!k(b2)) {
                i(b2);
            }
            Object x = b2.x();
            if (x == l61.e()) {
                jc0.c(s80Var);
            }
            return x == l61.e() ? x : b83.a;
        } catch (Throwable th) {
            b2.N();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean k(nd3 nd3Var) {
        int i;
        Object c;
        int i2;
        sw2 sw2Var;
        sw2 sw2Var2;
        gm2 gm2Var = (gm2) q.get(this);
        long andIncrement = r.getAndIncrement(this);
        a aVar = a.v;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = q;
        i = fm2.f;
        long j = andIncrement / i;
        loop0: while (true) {
            c = o50.c(gm2Var, j, aVar);
            if (!rl2.c(c)) {
                ql2 b2 = rl2.b(c);
                while (true) {
                    ql2 ql2Var = (ql2) atomicReferenceFieldUpdater.get(this);
                    if (ql2Var.c >= b2.c) {
                        break loop0;
                    }
                    if (!b2.u()) {
                        break;
                    }
                    if (x.a(atomicReferenceFieldUpdater, this, ql2Var, b2)) {
                        if (ql2Var.p()) {
                            ql2Var.n();
                        }
                    } else if (b2.p()) {
                        b2.n();
                    }
                }
            } else {
                break;
            }
        }
        gm2 gm2Var2 = (gm2) rl2.b(c);
        i2 = fm2.f;
        int i3 = (int) (andIncrement % i2);
        if (sk.a(gm2Var2.v(), i3, null, nd3Var)) {
            nd3Var.a(gm2Var2, i3);
            return true;
        }
        sw2Var = fm2.b;
        sw2Var2 = fm2.c;
        if (!sk.a(gm2Var2.v(), i3, sw2Var, sw2Var2)) {
            return false;
        }
        if (nd3Var instanceof mj) {
            k61.c(nd3Var, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((mj) nd3Var).n(b83.a, this.n);
            return true;
        }
        throw new IllegalStateException(("unexpected: " + nd3Var).toString());
    }

    private final void l() {
        int i;
        do {
            i = s.get(this);
            if (i <= this.m) {
                return;
            }
        } while (!s.compareAndSet(this, i, this.m));
    }

    private final int m() {
        int andDecrement;
        do {
            andDecrement = s.getAndDecrement(this);
        } while (andDecrement > this.m);
        return andDecrement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 s(dm2 dm2Var, Throwable th, b83 b83Var, f90 f90Var) {
        dm2Var.a();
        return b83.a;
    }

    private final boolean u(Object obj) {
        if (!(obj instanceof mj)) {
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        k61.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        mj mjVar = (mj) obj;
        Object k = mjVar.k(b83.a, null, this.n);
        if (k == null) {
            return false;
        }
        mjVar.y(k);
        return true;
    }

    private final boolean v() {
        int i;
        Object c;
        int i2;
        sw2 sw2Var;
        sw2 sw2Var2;
        int i3;
        sw2 sw2Var3;
        sw2 sw2Var4;
        sw2 sw2Var5;
        gm2 gm2Var = (gm2) o.get(this);
        long andIncrement = p.getAndIncrement(this);
        i = fm2.f;
        long j = andIncrement / i;
        b bVar = b.v;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o;
        loop0: while (true) {
            c = o50.c(gm2Var, j, bVar);
            if (rl2.c(c)) {
                break;
            }
            ql2 b2 = rl2.b(c);
            while (true) {
                ql2 ql2Var = (ql2) atomicReferenceFieldUpdater.get(this);
                if (ql2Var.c >= b2.c) {
                    break loop0;
                }
                if (!b2.u()) {
                    break;
                }
                if (x.a(atomicReferenceFieldUpdater, this, ql2Var, b2)) {
                    if (ql2Var.p()) {
                        ql2Var.n();
                    }
                } else if (b2.p()) {
                    b2.n();
                }
            }
        }
        gm2 gm2Var2 = (gm2) rl2.b(c);
        gm2Var2.c();
        if (gm2Var2.c > j) {
            return false;
        }
        i2 = fm2.f;
        int i4 = (int) (andIncrement % i2);
        sw2Var = fm2.b;
        Object andSet = gm2Var2.v().getAndSet(i4, sw2Var);
        if (andSet != null) {
            sw2Var2 = fm2.e;
            if (andSet == sw2Var2) {
                return false;
            }
            return u(andSet);
        }
        i3 = fm2.a;
        for (int i5 = 0; i5 < i3; i5++) {
            Object obj = gm2Var2.v().get(i4);
            sw2Var5 = fm2.c;
            if (obj == sw2Var5) {
                return true;
            }
        }
        sw2Var3 = fm2.b;
        sw2Var4 = fm2.d;
        return !sk.a(gm2Var2.v(), i4, sw2Var3, sw2Var4);
    }

    public final void a() {
        do {
            int andIncrement = s.getAndIncrement(this);
            if (andIncrement >= this.m) {
                l();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.m).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!v());
    }

    public final int b() {
        return Math.max(s.get(this), 0);
    }

    public final Object d(s80 s80Var) {
        if (m() > 0) {
            return b83.a;
        }
        Object j = j(s80Var);
        return j == l61.e() ? j : b83.a;
    }

    protected final void i(mj mjVar) {
        while (m() <= 0) {
            k61.c(mjVar, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (k((nd3) mjVar)) {
                return;
            }
        }
        mjVar.n(b83.a, this.n);
    }

    public final boolean t() {
        while (true) {
            int i = s.get(this);
            if (i > this.m) {
                l();
            } else {
                if (i <= 0) {
                    return false;
                }
                if (s.compareAndSet(this, i, i - 1)) {
                    return true;
                }
            }
        }
    }
}
