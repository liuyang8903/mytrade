package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.ai;
import defpackage.aj3;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.k61;
import defpackage.l61;
import defpackage.mc1;
import defpackage.nw2;
import defpackage.rg3;
import defpackage.s80;
import defpackage.u60;
import defpackage.u80;
import defpackage.w90;
import defpackage.ym0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ConstraintTrackingWorker extends CoroutineWorker {
    private final WorkerParameters g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a extends CancellationException {
        private final int m;

        public a(int i) {
            this.m = i;
        }

        public final int a() {
            return this.m;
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
            return ConstraintTrackingWorker.this.new b(s80Var);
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
            ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
            this.n = 1;
            Object v = constraintTrackingWorker.v(this);
            return v == e ? e : v;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends u80 {
        /* synthetic */ Object m;
        int o;

        c(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= Integer.MIN_VALUE;
            return ConstraintTrackingWorker.this.u(null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends nw2 implements bw0 {
        Object n;
        Object o;
        int p;
        private /* synthetic */ Object q;
        final /* synthetic */ androidx.work.c r;
        final /* synthetic */ rg3 s;
        final /* synthetic */ aj3 t;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            final /* synthetic */ rg3 o;
            final /* synthetic */ aj3 p;
            final /* synthetic */ AtomicInteger q;
            final /* synthetic */ mc1 r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(rg3 rg3Var, aj3 aj3Var, AtomicInteger atomicInteger, mc1 mc1Var, s80 s80Var) {
                super(2, s80Var);
                this.o = rg3Var;
                this.p = aj3Var;
                this.q = atomicInteger;
                this.r = mc1Var;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new a(this.o, this.p, this.q, this.r, s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    rg3 rg3Var = this.o;
                    aj3 aj3Var = this.p;
                    this.n = 1;
                    obj = u60.c(rg3Var, aj3Var, this);
                    if (obj == e) {
                        return e;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bf2.b(obj);
                }
                this.q.set(((Number) obj).intValue());
                this.r.cancel(true);
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.work.c cVar, rg3 rg3Var, aj3 aj3Var, s80 s80Var) {
            super(2, s80Var);
            this.r = cVar;
            this.s = rg3Var;
            this.t = aj3Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            d dVar = new d(this.r, this.s, this.t, s80Var);
            dVar.q = obj;
            return dVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00e0  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00ec A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #3 {all -> 0x00a9, blocks: (B:28:0x0083, B:29:0x00a8, B:15:0x00ac, B:18:0x00da, B:21:0x00e2, B:22:0x00eb, B:24:0x00ec), top: B:2:0x000c }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00d9  */
        /* JADX WARN: Type inference failed for: r1v0, types: [int, p71] */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instructions count: 241
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((d) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class e extends u80 {
        Object m;
        /* synthetic */ Object n;
        int p;

        e(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return ConstraintTrackingWorker.this.v(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class f extends nw2 implements bw0 {
        int n;
        final /* synthetic */ androidx.work.c p;
        final /* synthetic */ rg3 q;
        final /* synthetic */ aj3 r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(androidx.work.c cVar, rg3 rg3Var, aj3 aj3Var, s80 s80Var) {
            super(2, s80Var);
            this.p = cVar;
            this.q = rg3Var;
            this.r = aj3Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return ConstraintTrackingWorker.this.new f(this.p, this.q, this.r, s80Var);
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
            ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
            androidx.work.c cVar = this.p;
            rg3 rg3Var = this.q;
            aj3 aj3Var = this.r;
            this.n = 1;
            Object u = constraintTrackingWorker.u(cVar, rg3Var, aj3Var, this);
            return u == e ? e : u;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((f) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k61.e(context, "appContext");
        k61.e(workerParameters, "workerParameters");
        this.g = workerParameters;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object u(androidx.work.c r5, defpackage.rg3 r6, defpackage.aj3 r7, defpackage.s80 r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof androidx.work.impl.workers.ConstraintTrackingWorker.c
            if (r0 == 0) goto L13
            r0 = r8
            androidx.work.impl.workers.ConstraintTrackingWorker$c r0 = (androidx.work.impl.workers.ConstraintTrackingWorker.c) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            androidx.work.impl.workers.ConstraintTrackingWorker$c r0 = new androidx.work.impl.workers.ConstraintTrackingWorker$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.m
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.o
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            defpackage.bf2.b(r8)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            defpackage.bf2.b(r8)
            androidx.work.impl.workers.ConstraintTrackingWorker$d r8 = new androidx.work.impl.workers.ConstraintTrackingWorker$d
            r2 = 0
            r8.<init>(r5, r6, r7, r2)
            r0.o = r3
            java.lang.Object r8 = defpackage.x90.d(r8, r0)
            if (r8 != r1) goto L43
            return r1
        L43:
            java.lang.String r5 = "coroutineScope(...)"
            defpackage.k61.d(r8, r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.u(androidx.work.c, rg3, aj3, s80):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.work.c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object v(defpackage.s80 r15) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.workers.ConstraintTrackingWorker.v(s80):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public Object o(s80 s80Var) {
        Executor b2 = b();
        k61.d(b2, "getBackgroundExecutor(...)");
        return ai.e(ym0.b(b2), new b(null), s80Var);
    }
}
