package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class li1 extends fb2 implements ki1 {
    private static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(li1.class, Object.class, "owner");
    private final bs0 h;
    private volatile Object owner;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class a implements wi, sz2 {
        public final xi m;
        public final Object n;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: li1$a$a, reason: collision with other inner class name */
        static final class C0111a extends z41 implements lr0 {
            final /* synthetic */ li1 n;
            final /* synthetic */ a o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0111a(li1 li1Var, a aVar) {
                super(1);
                this.n = li1Var;
                this.o = aVar;
            }

            public final void a(Throwable th) {
                this.n.a(this.o.n);
            }

            @Override // defpackage.lr0
            public /* bridge */ /* synthetic */ Object g(Object obj) {
                a((Throwable) obj);
                return qu2.a;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class b extends z41 implements lr0 {
            final /* synthetic */ li1 n;
            final /* synthetic */ a o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(li1 li1Var, a aVar) {
                super(1);
                this.n = li1Var;
                this.o = aVar;
            }

            public final void a(Throwable th) {
                li1.i.set(this.n, this.o.n);
                this.n.a(this.o.n);
            }

            @Override // defpackage.lr0
            public /* bridge */ /* synthetic */ Object g(Object obj) {
                a((Throwable) obj);
                return qu2.a;
            }
        }

        public a(xi xiVar, Object obj) {
            this.m = xiVar;
            this.n = obj;
        }

        @Override // defpackage.wi
        public void A(Object obj) {
            this.m.A(obj);
        }

        @Override // defpackage.sz2
        public void a(ua2 ua2Var, int i) {
            this.m.a(ua2Var, i);
        }

        @Override // defpackage.wi
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void p(qu2 qu2Var, lr0 lr0Var) {
            li1.i.set(li1.this, this.n);
            this.m.p(qu2Var, new C0111a(li1.this, this));
        }

        @Override // defpackage.wi
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void o(c80 c80Var, qu2 qu2Var) {
            this.m.o(c80Var, qu2Var);
        }

        @Override // defpackage.wi
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Object w(qu2 qu2Var, Object obj, lr0 lr0Var) {
            Object w = this.m.w(qu2Var, obj, new b(li1.this, this));
            if (w != null) {
                li1.i.set(li1.this, this.n);
            }
            return w;
        }

        @Override // defpackage.n70
        public z70 e() {
            return this.m.e();
        }

        @Override // defpackage.n70
        public void i(Object obj) {
            this.m.i(obj);
        }

        @Override // defpackage.wi
        public void k(lr0 lr0Var) {
            this.m.k(lr0Var);
        }

        @Override // defpackage.wi
        public boolean u(Throwable th) {
            return this.m.u(th);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements bs0 {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends z41 implements lr0 {
            final /* synthetic */ li1 n;
            final /* synthetic */ Object o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(li1 li1Var, Object obj) {
                super(1);
                this.n = li1Var;
                this.o = obj;
            }

            public final void a(Throwable th) {
                this.n.a(this.o);
            }

            @Override // defpackage.lr0
            public /* bridge */ /* synthetic */ Object g(Object obj) {
                a((Throwable) obj);
                return qu2.a;
            }
        }

        b() {
            super(3);
        }

        public final lr0 a(wa2 wa2Var, Object obj, Object obj2) {
            return new a(li1.this, obj);
        }

        @Override // defpackage.bs0
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2, Object obj3) {
            g03.a(obj);
            return a(null, obj2, obj3);
        }
    }

    public li1(boolean z) {
        super(1, z ? 1 : 0);
        this.owner = z ? null : mi1.a;
        this.h = new b();
    }

    private final int m(Object obj) {
        qk2 qk2Var;
        while (n()) {
            Object obj2 = i.get(this);
            qk2Var = mi1.a;
            if (obj2 != qk2Var) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    static /* synthetic */ Object o(li1 li1Var, Object obj, n70 n70Var) {
        if (li1Var.q(obj)) {
            return qu2.a;
        }
        Object p = li1Var.p(obj, n70Var);
        return p == w11.c() ? p : qu2.a;
    }

    private final Object p(Object obj, n70 n70Var) {
        xi b2 = zi.b(w11.b(n70Var));
        try {
            c(new a(b2, obj));
            Object z = b2.z();
            if (z == w11.c()) {
                la0.c(n70Var);
            }
            return z == w11.c() ? z : qu2.a;
        } catch (Throwable th) {
            b2.M();
            throw th;
        }
    }

    private final int r(Object obj) {
        while (!i()) {
            if (obj == null) {
                return 1;
            }
            int m = m(obj);
            if (m == 1) {
                return 2;
            }
            if (m == 2) {
                return 1;
            }
        }
        i.set(this, obj);
        return 0;
    }

    @Override // defpackage.ki1
    public void a(Object obj) {
        qk2 qk2Var;
        qk2 qk2Var2;
        while (n()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            qk2Var = mi1.a;
            if (obj2 != qk2Var) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                qk2Var2 = mi1.a;
                if (u.a(atomicReferenceFieldUpdater, this, obj2, qk2Var2)) {
                    h();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    @Override // defpackage.ki1
    public Object b(Object obj, n70 n70Var) {
        return o(this, obj, n70Var);
    }

    public boolean n() {
        return g() == 0;
    }

    public boolean q(Object obj) {
        int r = r(obj);
        if (r == 0) {
            return true;
        }
        if (r == 1) {
            return false;
        }
        if (r != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    public String toString() {
        return "Mutex@" + ma0.b(this) + "[isLocked=" + n() + ",owner=" + i.get(this) + ']';
    }
}
