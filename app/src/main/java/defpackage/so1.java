package defpackage;

import defpackage.so1;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class so1 extends dm2 implements no1 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater u = AtomicReferenceFieldUpdater.newUpdater(so1.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;
    private final dw0 t;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    final class a implements mj, nd3 {
        public final oj m;
        public final Object n;

        public a(oj ojVar, Object obj) {
            this.m = ojVar;
            this.n = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b83 e(so1 so1Var, a aVar, Throwable th) {
            so1Var.e(aVar.n);
            return b83.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b83 j(so1 so1Var, a aVar, Throwable th, b83 b83Var, f90 f90Var) {
            so1.z().set(so1Var, aVar.n);
            so1Var.e(aVar.n);
            return b83.a;
        }

        @Override // defpackage.nd3
        public void a(ql2 ql2Var, int i) {
            this.m.a(ql2Var, i);
        }

        @Override // defpackage.mj
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void n(b83 b83Var, dw0 dw0Var) {
            so1.z().set(so1.this, this.n);
            oj ojVar = this.m;
            final so1 so1Var = so1.this;
            ojVar.P(b83Var, new nv0() { // from class: ro1
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    b83 e;
                    e = so1.a.e(so1.this, this, (Throwable) obj);
                    return e;
                }
            });
        }

        @Override // defpackage.mj
        public void f(nv0 nv0Var) {
            this.m.f(nv0Var);
        }

        @Override // defpackage.mj
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void i(m90 m90Var, b83 b83Var) {
            this.m.i(m90Var, b83Var);
        }

        @Override // defpackage.s80
        public f90 getContext() {
            return this.m.getContext();
        }

        @Override // defpackage.mj
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Object k(b83 b83Var, Object obj, dw0 dw0Var) {
            final so1 so1Var = so1.this;
            Object k = this.m.k(b83Var, obj, new dw0() { // from class: qo1
                @Override // defpackage.dw0
                public final Object b(Object obj2, Object obj3, Object obj4) {
                    b83 j;
                    j = so1.a.j(so1.this, this, (Throwable) obj2, (b83) obj3, (f90) obj4);
                    return j;
                }
            });
            if (k != null) {
                so1.z().set(so1.this, this.n);
            }
            return k;
        }

        @Override // defpackage.mj
        public boolean p(Throwable th) {
            return this.m.p(th);
        }

        @Override // defpackage.s80
        public void resumeWith(Object obj) {
            this.m.resumeWith(obj);
        }

        @Override // defpackage.mj
        public void y(Object obj) {
            this.m.y(obj);
        }
    }

    public so1(boolean z) {
        super(1, z ? 1 : 0);
        this.owner$volatile = z ? null : to1.a;
        this.t = new dw0() { // from class: oo1
            @Override // defpackage.dw0
            public final Object b(Object obj, Object obj2, Object obj3) {
                dw0 E;
                so1 so1Var = so1.this;
                he3.a(obj);
                E = so1.E(so1Var, null, obj2, obj3);
                return E;
            }
        };
    }

    private final int A(Object obj) {
        sw2 sw2Var;
        while (B()) {
            Object obj2 = u.get(this);
            sw2Var = to1.a;
            if (obj2 != sw2Var) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    static /* synthetic */ Object C(so1 so1Var, Object obj, s80 s80Var) {
        if (so1Var.c(obj)) {
            return b83.a;
        }
        Object D = so1Var.D(obj, s80Var);
        return D == l61.e() ? D : b83.a;
    }

    private final Object D(Object obj, s80 s80Var) {
        oj b = qj.b(l61.c(s80Var));
        try {
            i(new a(b, obj));
            Object x = b.x();
            if (x == l61.e()) {
                jc0.c(s80Var);
            }
            return x == l61.e() ? x : b83.a;
        } catch (Throwable th) {
            b.N();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dw0 E(final so1 so1Var, sl2 sl2Var, final Object obj, Object obj2) {
        return new dw0() { // from class: po1
            @Override // defpackage.dw0
            public final Object b(Object obj3, Object obj4, Object obj5) {
                b83 F;
                F = so1.F(so1.this, obj, (Throwable) obj3, obj4, (f90) obj5);
                return F;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 F(so1 so1Var, Object obj, Throwable th, Object obj2, f90 f90Var) {
        so1Var.e(obj);
        return b83.a;
    }

    private final int G(Object obj) {
        while (!t()) {
            if (obj == null) {
                return 1;
            }
            int A = A(obj);
            if (A == 1) {
                return 2;
            }
            if (A == 2) {
                return 1;
            }
        }
        u.set(this, obj);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater z() {
        return u;
    }

    public boolean B() {
        return b() == 0;
    }

    @Override // defpackage.no1
    public boolean c(Object obj) {
        int G = G(obj);
        if (G == 0) {
            return true;
        }
        if (G == 1) {
            return false;
        }
        if (G != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @Override // defpackage.no1
    public void e(Object obj) {
        sw2 sw2Var;
        sw2 sw2Var2;
        while (B()) {
            Object obj2 = u.get(this);
            sw2Var = to1.a;
            if (obj2 != sw2Var) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u;
                sw2Var2 = to1.a;
                if (x.a(atomicReferenceFieldUpdater, this, obj2, sw2Var2)) {
                    a();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    @Override // defpackage.no1
    public Object g(Object obj, s80 s80Var) {
        return C(this, obj, s80Var);
    }

    public String toString() {
        return "Mutex@" + kc0.b(this) + "[isLocked=" + B() + ",owner=" + u.get(this) + ']';
    }
}
