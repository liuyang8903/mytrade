package defpackage;

import android.content.Context;
import android.os.Build;
import androidx.work.c;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class u23 {
    private static final String a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        int q;
        final /* synthetic */ c r;
        final /* synthetic */ a43 s;
        final /* synthetic */ ip0 t;
        final /* synthetic */ Context u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c cVar, a43 a43Var, ip0 ip0Var, Context context, n70 n70Var) {
            super(2, n70Var);
            this.r = cVar;
            this.s = a43Var;
            this.t = ip0Var;
            this.u = context;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return new a(this.r, this.s, this.t, this.u, n70Var);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
        
            if (r8 == r0) goto L18;
         */
        @Override // defpackage.cc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object x(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.w11.c()
                int r1 = r7.q
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                defpackage.g52.b(r8)
                return r8
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                defpackage.g52.b(r8)
                goto L37
            L1e:
                defpackage.g52.b(r8)
                androidx.work.c r8 = r7.r
                j71 r8 = r8.c()
                java.lang.String r1 = "worker.getForegroundInfoAsync()"
                defpackage.v11.d(r8, r1)
                androidx.work.c r1 = r7.r
                r7.q = r3
                java.lang.Object r8 = defpackage.a53.d(r8, r1, r7)
                if (r8 != r0) goto L37
                goto L76
            L37:
                gp0 r8 = (defpackage.gp0) r8
                if (r8 == 0) goto L78
                java.lang.String r1 = defpackage.u23.a()
                a43 r3 = r7.s
                e91 r4 = defpackage.e91.e()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r6 = "Updating notification for "
                r5.append(r6)
                java.lang.String r3 = r3.c
                r5.append(r3)
                java.lang.String r3 = r5.toString()
                r4.a(r1, r3)
                ip0 r1 = r7.t
                android.content.Context r3 = r7.u
                androidx.work.c r4 = r7.r
                java.util.UUID r4 = r4.d()
                j71 r8 = r1.a(r3, r4, r8)
                java.lang.String r1 = "foregroundUpdater.setFor…orker.id, foregroundInfo)"
                defpackage.v11.d(r8, r1)
                r7.q = r2
                java.lang.Object r8 = defpackage.p71.b(r8, r7)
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
                a43 r0 = r7.s
                java.lang.String r0 = r0.c
                r8.append(r0)
                java.lang.String r0 = ") but did not provide ForegroundInfo"
                r8.append(r0)
                java.lang.String r8 = r8.toString()
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>(r8)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: u23.a.x(java.lang.Object):java.lang.Object");
        }
    }

    static {
        String i = e91.i("WorkForegroundRunnable");
        v11.d(i, "tagWithPrefix(\"WorkForegroundRunnable\")");
        a = i;
    }

    public static final Object b(Context context, a43 a43Var, c cVar, ip0 ip0Var, hn2 hn2Var, n70 n70Var) {
        if (!a43Var.q || Build.VERSION.SDK_INT >= 31) {
            return qu2.a;
        }
        Executor b = hn2Var.b();
        v11.d(b, "taskExecutor.mainThreadExecutor");
        Object c = nh.c(jk0.b(b), new a(cVar, a43Var, ip0Var, context, null), n70Var);
        return c == w11.c() ? c : qu2.a;
    }
}
