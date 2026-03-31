package androidx.work;

import android.content.Context;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.c40;
import defpackage.dg0;
import defpackage.f90;
import defpackage.k61;
import defpackage.l61;
import defpackage.m90;
import defpackage.mc1;
import defpackage.nw2;
import defpackage.s80;
import defpackage.tc1;
import defpackage.w90;
import defpackage.y71;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class CoroutineWorker extends androidx.work.c {
    private final WorkerParameters e;
    private final m90 f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a extends m90 {
        public static final a o = new a();
        private static final m90 p = dg0.a();

        private a() {
        }

        @Override // defpackage.m90
        public void m0(f90 f90Var, Runnable runnable) {
            k61.e(f90Var, "context");
            k61.e(runnable, "block");
            p.m0(f90Var, runnable);
        }

        @Override // defpackage.m90
        public boolean o0(f90 f90Var) {
            k61.e(f90Var, "context");
            return p.o0(f90Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;

        b(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return CoroutineWorker.this.new b(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                return obj;
            }
            bf2.b(obj);
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            this.n = 1;
            Object q = coroutineWorker.q(this);
            return q == e ? e : q;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;

        c(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return CoroutineWorker.this.new c(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                return obj;
            }
            bf2.b(obj);
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            this.n = 1;
            Object o = coroutineWorker.o(this);
            return o == e ? e : o;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((c) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k61.e(context, "appContext");
        k61.e(workerParameters, "params");
        this.e = workerParameters;
        this.f = a.o;
    }

    static /* synthetic */ Object r(CoroutineWorker coroutineWorker, s80 s80Var) {
        throw new IllegalStateException("Not implemented");
    }

    @Override // androidx.work.c
    public final mc1 c() {
        c40 b2;
        m90 p = p();
        b2 = y71.b(null, 1, null);
        return tc1.k(p.U(b2), null, new b(null), 2, null);
    }

    @Override // androidx.work.c
    public final void k() {
        super.k();
    }

    @Override // androidx.work.c
    public final mc1 m() {
        c40 b2;
        f90 p = !k61.a(p(), a.o) ? p() : this.e.g();
        k61.b(p);
        b2 = y71.b(null, 1, null);
        return tc1.k(p.U(b2), null, new c(null), 2, null);
    }

    public abstract Object o(s80 s80Var);

    public m90 p() {
        return this.f;
    }

    public Object q(s80 s80Var) {
        return r(this, s80Var);
    }
}
