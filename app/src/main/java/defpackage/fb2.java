package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class fb2 {
    private static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(fb2.class, Object.class, "head");
    private static final AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(fb2.class, "deqIdx");
    private static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(fb2.class, Object.class, "tail");
    private static final AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(fb2.class, "enqIdx");
    private static final AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(fb2.class, "_availablePermits");
    private volatile int _availablePermits;
    private final int a;
    private final lr0 b;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* synthetic */ class a extends ms0 implements zr0 {
        public static final a v = new a();

        a() {
            super(2, gb2.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final hb2 k(long j, hb2 hb2Var) {
            hb2 h;
            h = gb2.h(j, hb2Var);
            return h;
        }

        @Override // defpackage.zr0
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2) {
            return k(((Number) obj).longValue(), (hb2) obj2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements lr0 {
        b() {
            super(1);
        }

        public final void a(Throwable th) {
            fb2.this.h();
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((Throwable) obj);
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* synthetic */ class c extends ms0 implements zr0 {
        public static final c v = new c();

        c() {
            super(2, gb2.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final hb2 k(long j, hb2 hb2Var) {
            hb2 h;
            h = gb2.h(j, hb2Var);
            return h;
        }

        @Override // defpackage.zr0
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2) {
            return k(((Number) obj).longValue(), (hb2) obj2);
        }
    }

    public fb2(int i, int i2) {
        this.a = i;
        if (i <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i).toString());
        }
        if (i2 < 0 || i2 > i) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i).toString());
        }
        hb2 hb2Var = new hb2(0L, null, 2);
        this.head = hb2Var;
        this.tail = hb2Var;
        this._availablePermits = i - i2;
        this.b = new b();
    }

    private final boolean d(sz2 sz2Var) {
        int i;
        Object c2;
        int i2;
        qk2 qk2Var;
        qk2 qk2Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        hb2 hb2Var = (hb2) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f.getAndIncrement(this);
        a aVar = a.v;
        i = gb2.f;
        long j = andIncrement / i;
        loop0: while (true) {
            c2 = r40.c(hb2Var, j, aVar);
            if (!va2.c(c2)) {
                ua2 b2 = va2.b(c2);
                while (true) {
                    ua2 ua2Var = (ua2) atomicReferenceFieldUpdater.get(this);
                    if (ua2Var.o >= b2.o) {
                        break loop0;
                    }
                    if (!b2.q()) {
                        break;
                    }
                    if (u.a(atomicReferenceFieldUpdater, this, ua2Var, b2)) {
                        if (ua2Var.m()) {
                            ua2Var.k();
                        }
                    } else if (b2.m()) {
                        b2.k();
                    }
                }
            } else {
                break;
            }
        }
        hb2 hb2Var2 = (hb2) va2.b(c2);
        i2 = gb2.f;
        int i3 = (int) (andIncrement % i2);
        if (ak.a(hb2Var2.r(), i3, null, sz2Var)) {
            sz2Var.a(hb2Var2, i3);
            return true;
        }
        qk2Var = gb2.b;
        qk2Var2 = gb2.c;
        if (!ak.a(hb2Var2.r(), i3, qk2Var, qk2Var2)) {
            return false;
        }
        if (sz2Var instanceof wi) {
            v11.c(sz2Var, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((wi) sz2Var).p(qu2.a, this.b);
            return true;
        }
        throw new IllegalStateException(("unexpected: " + sz2Var).toString());
    }

    private final void e() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        int i2;
        do {
            atomicIntegerFieldUpdater = g;
            i = atomicIntegerFieldUpdater.get(this);
            i2 = this.a;
            if (i <= i2) {
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
    }

    private final int f() {
        int andDecrement;
        do {
            andDecrement = g.getAndDecrement(this);
        } while (andDecrement > this.a);
        return andDecrement;
    }

    private final boolean j(Object obj) {
        if (!(obj instanceof wi)) {
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        v11.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        wi wiVar = (wi) obj;
        Object w = wiVar.w(qu2.a, null, this.b);
        if (w == null) {
            return false;
        }
        wiVar.A(w);
        return true;
    }

    private final boolean k() {
        int i;
        Object c2;
        int i2;
        qk2 qk2Var;
        qk2 qk2Var2;
        int i3;
        qk2 qk2Var3;
        qk2 qk2Var4;
        qk2 qk2Var5;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        hb2 hb2Var = (hb2) atomicReferenceFieldUpdater.get(this);
        long andIncrement = d.getAndIncrement(this);
        i = gb2.f;
        long j = andIncrement / i;
        c cVar = c.v;
        loop0: while (true) {
            c2 = r40.c(hb2Var, j, cVar);
            if (va2.c(c2)) {
                break;
            }
            ua2 b2 = va2.b(c2);
            while (true) {
                ua2 ua2Var = (ua2) atomicReferenceFieldUpdater.get(this);
                if (ua2Var.o >= b2.o) {
                    break loop0;
                }
                if (!b2.q()) {
                    break;
                }
                if (u.a(atomicReferenceFieldUpdater, this, ua2Var, b2)) {
                    if (ua2Var.m()) {
                        ua2Var.k();
                    }
                } else if (b2.m()) {
                    b2.k();
                }
            }
        }
        hb2 hb2Var2 = (hb2) va2.b(c2);
        hb2Var2.b();
        if (hb2Var2.o > j) {
            return false;
        }
        i2 = gb2.f;
        int i4 = (int) (andIncrement % i2);
        qk2Var = gb2.b;
        Object andSet = hb2Var2.r().getAndSet(i4, qk2Var);
        if (andSet != null) {
            qk2Var2 = gb2.e;
            if (andSet == qk2Var2) {
                return false;
            }
            return j(andSet);
        }
        i3 = gb2.a;
        for (int i5 = 0; i5 < i3; i5++) {
            Object obj = hb2Var2.r().get(i4);
            qk2Var5 = gb2.c;
            if (obj == qk2Var5) {
                return true;
            }
        }
        qk2Var3 = gb2.b;
        qk2Var4 = gb2.d;
        return !ak.a(hb2Var2.r(), i4, qk2Var3, qk2Var4);
    }

    protected final void c(wi wiVar) {
        while (f() <= 0) {
            v11.c(wiVar, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (d((sz2) wiVar)) {
                return;
            }
        }
        wiVar.p(qu2.a, this.b);
    }

    public int g() {
        return Math.max(g.get(this), 0);
    }

    public void h() {
        do {
            int andIncrement = g.getAndIncrement(this);
            if (andIncrement >= this.a) {
                e();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!k());
    }

    public boolean i() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i > this.a) {
                e();
            } else {
                if (i <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i, i - 1)) {
                    return true;
                }
            }
        }
    }
}
