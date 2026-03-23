package androidx.work;

import android.content.Context;
import defpackage.ae0;
import defpackage.c30;
import defpackage.c80;
import defpackage.e31;
import defpackage.g52;
import defpackage.j71;
import defpackage.l80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.q71;
import defpackage.qu2;
import defpackage.v11;
import defpackage.w11;
import defpackage.z70;
import defpackage.zr0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class CoroutineWorker extends androidx.work.c {
    private final WorkerParameters e;
    private final c80 f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a extends c80 {
        public static final a o = new a();
        private static final c80 p = ae0.a();

        private a() {
        }

        @Override // defpackage.c80
        public void X(z70 z70Var, Runnable runnable) {
            v11.e(z70Var, "context");
            v11.e(runnable, "block");
            p.X(z70Var, runnable);
        }

        @Override // defpackage.c80
        public boolean h0(z70 z70Var) {
            v11.e(z70Var, "context");
            return p.h0(z70Var);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;

        b(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((b) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return CoroutineWorker.this.new b(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                return obj;
            }
            g52.b(obj);
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            this.q = 1;
            Object q = coroutineWorker.q(this);
            return q == c ? c : q;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends mk2 implements zr0 {
        int q;

        c(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((c) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return CoroutineWorker.this.new c(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                return obj;
            }
            g52.b(obj);
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            this.q = 1;
            Object o = coroutineWorker.o(this);
            return o == c ? c : o;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        v11.e(context, "appContext");
        v11.e(workerParameters, "params");
        this.e = workerParameters;
        this.f = a.o;
    }

    static /* synthetic */ Object r(CoroutineWorker coroutineWorker, n70 n70Var) {
        throw new IllegalStateException("Not implemented");
    }

    @Override // androidx.work.c
    public final j71 c() {
        c30 b2;
        c80 p = p();
        b2 = e31.b(null, 1, null);
        return q71.k(p.N(b2), null, new b(null), 2, null);
    }

    @Override // androidx.work.c
    public final void k() {
        super.k();
    }

    @Override // androidx.work.c
    public final j71 m() {
        c30 b2;
        z70 p = !v11.a(p(), a.o) ? p() : this.e.g();
        v11.d(p, "if (coroutineContext != …rkerContext\n            }");
        b2 = e31.b(null, 1, null);
        return q71.k(p.N(b2), null, new c(null), 2, null);
    }

    public abstract Object o(n70 n70Var);

    public c80 p() {
        return this.f;
    }

    public Object q(n70 n70Var) {
        return r(this, n70Var);
    }
}
