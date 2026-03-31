package defpackage;

import android.content.Context;
import android.os.Build;
import androidx.work.c;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class rh3 {
    private static final String a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        final /* synthetic */ c o;
        final /* synthetic */ aj3 p;
        final /* synthetic */ ft0 q;
        final /* synthetic */ Context r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c cVar, aj3 aj3Var, ft0 ft0Var, Context context, s80 s80Var) {
            super(2, s80Var);
            this.o = cVar;
            this.p = aj3Var;
            this.q = ft0Var;
            this.r = context;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new a(this.o, this.p, this.q, this.r, s80Var);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
        
            if (r8 == r0) goto L18;
         */
        @Override // defpackage.hc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.l61.e()
                int r1 = r7.n
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.bf2.b(r8)
                return r8
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                defpackage.bf2.b(r8)
                goto L37
            L1e:
                defpackage.bf2.b(r8)
                androidx.work.c r8 = r7.o
                mc1 r8 = r8.c()
                java.lang.String r1 = "getForegroundInfoAsync(...)"
                defpackage.k61.d(r8, r1)
                androidx.work.c r1 = r7.o
                r7.n = r3
                java.lang.Object r8 = defpackage.fl3.d(r8, r1, r7)
                if (r8 != r0) goto L37
                goto L76
            L37:
                dt0 r8 = (defpackage.dt0) r8
                if (r8 == 0) goto L78
                java.lang.String r1 = defpackage.rh3.a()
                aj3 r3 = r7.p
                ge1 r4 = defpackage.ge1.e()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r6 = "Updating notification for "
                r5.append(r6)
                java.lang.String r3 = r3.c
                r5.append(r3)
                java.lang.String r3 = r5.toString()
                r4.a(r1, r3)
                ft0 r1 = r7.q
                android.content.Context r3 = r7.r
                androidx.work.c r4 = r7.o
                java.util.UUID r4 = r4.d()
                mc1 r8 = r1.a(r3, r4, r8)
                java.lang.String r1 = "setForegroundAsync(...)"
                defpackage.k61.d(r8, r1)
                r7.n = r2
                java.lang.Object r8 = defpackage.sc1.b(r8, r7)
                if (r8 != r0) goto L77
            L76:
                return r0
            L77:
                return r8
            L78:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r0 = "Worker was marked important ("
                r8.append(r0)
                aj3 r0 = r7.p
                java.lang.String r0 = r0.c
                r8.append(r0)
                java.lang.String r0 = ") but did not provide ForegroundInfo"
                r8.append(r0)
                java.lang.String r8 = r8.toString()
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>(r8)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: rh3.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    static {
        String i = ge1.i("WorkForegroundRunnable");
        k61.d(i, "tagWithPrefix(...)");
        a = i;
    }

    public static final Object b(Context context, aj3 aj3Var, c cVar, ft0 ft0Var, kz2 kz2Var, s80 s80Var) {
        if (!aj3Var.q || Build.VERSION.SDK_INT >= 31) {
            return b83.a;
        }
        Executor b = kz2Var.b();
        k61.d(b, "getMainThreadExecutor(...)");
        Object e = ai.e(ym0.b(b), new a(cVar, aj3Var, ft0Var, context, null), s80Var);
        return e == l61.e() ? e : b83.a;
    }
}
