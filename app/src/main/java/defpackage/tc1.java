package defpackage;

import defpackage.p71;
import defpackage.xi;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class tc1 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ bw0 p;
        final /* synthetic */ xi.a q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(bw0 bw0Var, xi.a aVar, s80 s80Var) {
            super(2, s80Var);
            this.p = bw0Var;
            this.q = aVar;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = new a(this.p, this.q, s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            try {
                if (i == 0) {
                    bf2.b(obj);
                    w90 w90Var = (w90) this.o;
                    bw0 bw0Var = this.p;
                    this.n = 1;
                    obj = bw0Var.invoke(w90Var, this);
                    if (obj == e) {
                        return e;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bf2.b(obj);
                }
                this.q.c(obj);
            } catch (CancellationException unused) {
                this.q.d();
            } catch (Throwable th) {
                this.q.f(th);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final mc1 f(final Executor executor, final String str, final lv0 lv0Var) {
        k61.e(executor, "<this>");
        k61.e(str, "debugTag");
        k61.e(lv0Var, "block");
        mc1 a2 = xi.a(new xi.c() { // from class: pc1
            @Override // xi.c
            public final Object a(xi.a aVar) {
                Object g;
                g = tc1.g(executor, str, lv0Var, aVar);
                return g;
            }
        });
        k61.d(a2, "getFuture(...)");
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(Executor executor, String str, final lv0 lv0Var, final xi.a aVar) {
        k61.e(aVar, "completer");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        aVar.a(new Runnable() { // from class: qc1
            @Override // java.lang.Runnable
            public final void run() {
                tc1.h(atomicBoolean);
            }
        }, tf0.m);
        executor.execute(new Runnable() { // from class: rc1
            @Override // java.lang.Runnable
            public final void run() {
                tc1.i(atomicBoolean, aVar, lv0Var);
            }
        });
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(AtomicBoolean atomicBoolean, xi.a aVar, lv0 lv0Var) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(lv0Var.invoke());
        } catch (Throwable th) {
            aVar.f(th);
        }
    }

    public static final mc1 j(final f90 f90Var, final aa0 aa0Var, final bw0 bw0Var) {
        k61.e(f90Var, "context");
        k61.e(aa0Var, "start");
        k61.e(bw0Var, "block");
        mc1 a2 = xi.a(new xi.c() { // from class: nc1
            @Override // xi.c
            public final Object a(xi.a aVar) {
                Object l;
                l = tc1.l(f90.this, aa0Var, bw0Var, aVar);
                return l;
            }
        });
        k61.d(a2, "getFuture(...)");
        return a2;
    }

    public static /* synthetic */ mc1 k(f90 f90Var, aa0 aa0Var, bw0 bw0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f90Var = fk0.m;
        }
        if ((i & 2) != 0) {
            aa0Var = aa0.m;
        }
        return j(f90Var, aa0Var, bw0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object l(f90 f90Var, aa0 aa0Var, bw0 bw0Var, xi.a aVar) {
        p71 b;
        k61.e(aVar, "completer");
        final p71 p71Var = (p71) f90Var.c(p71.d);
        aVar.a(new Runnable() { // from class: oc1
            @Override // java.lang.Runnable
            public final void run() {
                tc1.m(p71.this);
            }
        }, tf0.m);
        b = ci.b(x90.a(f90Var), null, aa0Var, new a(bw0Var, aVar, null), 1, null);
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(p71 p71Var) {
        if (p71Var != null) {
            p71.a.a(p71Var, null, 1, null);
        }
    }
}
