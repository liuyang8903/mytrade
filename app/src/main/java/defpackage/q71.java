package defpackage;

import defpackage.hi;
import defpackage.t21;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class q71 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        private /* synthetic */ Object r;
        final /* synthetic */ zr0 s;
        final /* synthetic */ hi.a t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(zr0 zr0Var, hi.a aVar, n70 n70Var) {
            super(2, n70Var);
            this.s = zr0Var;
            this.t = aVar;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            a aVar = new a(this.s, this.t, n70Var);
            aVar.r = obj;
            return aVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            try {
                if (i == 0) {
                    g52.b(obj);
                    l80 l80Var = (l80) this.r;
                    zr0 zr0Var = this.s;
                    this.q = 1;
                    obj = zr0Var.r(l80Var, this);
                    if (obj == c) {
                        return c;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g52.b(obj);
                }
                this.t.c(obj);
            } catch (CancellationException unused) {
                this.t.d();
            } catch (Throwable th) {
                this.t.f(th);
            }
            return qu2.a;
        }
    }

    public static final j71 f(final Executor executor, final String str, final jr0 jr0Var) {
        v11.e(executor, "<this>");
        v11.e(str, "debugTag");
        v11.e(jr0Var, "block");
        j71 a2 = hi.a(new hi.c() { // from class: m71
            @Override // hi.c
            public final Object a(hi.a aVar) {
                Object g;
                g = q71.g(executor, str, jr0Var, aVar);
                return g;
            }
        });
        v11.d(a2, "getFuture { completer ->… }\n        debugTag\n    }");
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(Executor executor, String str, final jr0 jr0Var, final hi.a aVar) {
        v11.e(aVar, "completer");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        aVar.a(new Runnable() { // from class: n71
            @Override // java.lang.Runnable
            public final void run() {
                q71.h(atomicBoolean);
            }
        }, qd0.INSTANCE);
        executor.execute(new Runnable() { // from class: o71
            @Override // java.lang.Runnable
            public final void run() {
                q71.i(atomicBoolean, aVar, jr0Var);
            }
        });
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(AtomicBoolean atomicBoolean, hi.a aVar, jr0 jr0Var) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(jr0Var.b());
        } catch (Throwable th) {
            aVar.f(th);
        }
    }

    public static final j71 j(final z70 z70Var, final p80 p80Var, final zr0 zr0Var) {
        v11.e(z70Var, "context");
        v11.e(p80Var, "start");
        v11.e(zr0Var, "block");
        j71 a2 = hi.a(new hi.c() { // from class: k71
            @Override // hi.c
            public final Object a(hi.a aVar) {
                Object l;
                l = q71.l(z70.this, p80Var, zr0Var, aVar);
                return l;
            }
        });
        v11.d(a2, "getFuture { completer ->…owable)\n        }\n    }\n}");
        return a2;
    }

    public static /* synthetic */ j71 k(z70 z70Var, p80 p80Var, zr0 zr0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z70Var = sh0.m;
        }
        if ((i & 2) != 0) {
            p80Var = p80.DEFAULT;
        }
        return j(z70Var, p80Var, zr0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object l(z70 z70Var, p80 p80Var, zr0 zr0Var, hi.a aVar) {
        t21 b;
        v11.e(aVar, "completer");
        final t21 t21Var = (t21) z70Var.b(t21.d);
        aVar.a(new Runnable() { // from class: l71
            @Override // java.lang.Runnable
            public final void run() {
                q71.m(t21.this);
            }
        }, qd0.INSTANCE);
        b = oh.b(m80.a(z70Var), null, p80Var, new a(zr0Var, aVar, null), 1, null);
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(t21 t21Var) {
        if (t21Var != null) {
            t21.a.a(t21Var, null, 1, null);
        }
    }
}
