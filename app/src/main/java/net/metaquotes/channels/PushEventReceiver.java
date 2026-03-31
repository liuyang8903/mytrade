package net.metaquotes.channels;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.c40;
import defpackage.ci;
import defpackage.dg0;
import defpackage.k61;
import defpackage.l61;
import defpackage.nw2;
import defpackage.qc0;
import defpackage.s80;
import defpackage.u80;
import defpackage.uv2;
import defpackage.w90;
import defpackage.x90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class PushEventReceiver extends Hilt_PushEventReceiver {
    public static final a f = new a(null);
    private final c40 c;
    private final w90 d;
    public c2 e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends u80 {
        Object m;
        Object n;
        /* synthetic */ Object o;
        int q;

        b(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return PushEventReceiver.this.d(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends nw2 implements bw0 {
        int n;
        final /* synthetic */ Intent p;
        final /* synthetic */ Context q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Intent intent, Context context, s80 s80Var) {
            super(2, s80Var);
            this.p = intent;
            this.q = context;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return PushEventReceiver.this.new c(this.p, this.q, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                PushEventReceiver pushEventReceiver = PushEventReceiver.this;
                Intent intent = this.p;
                Context context = this.q;
                this.n = 1;
                if (pushEventReceiver.d(intent, context, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((c) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public PushEventReceiver() {
        c40 b2 = uv2.b(null, 1, null);
        this.c = b2;
        this.d = x90.a(dg0.b().U(b2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(4:19|(2:21|(1:23))|13|14)|12|13|14))|25|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(android.content.Intent r5, android.content.Context r6, defpackage.s80 r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof net.metaquotes.channels.PushEventReceiver.b
            if (r0 == 0) goto L13
            r0 = r7
            net.metaquotes.channels.PushEventReceiver$b r0 = (net.metaquotes.channels.PushEventReceiver.b) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            net.metaquotes.channels.PushEventReceiver$b r0 = new net.metaquotes.channels.PushEventReceiver$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.o
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.q
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.n
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Object r5 = r0.m
            android.content.Intent r5 = (android.content.Intent) r5
            defpackage.bf2.b(r7)     // Catch: java.lang.RuntimeException -> L57
            goto L57
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            defpackage.bf2.b(r7)
            if (r5 == 0) goto L57
            net.metaquotes.channels.c2 r7 = r4.c()     // Catch: java.lang.RuntimeException -> L57
            java.lang.Object r2 = defpackage.hs2.a(r5)     // Catch: java.lang.RuntimeException -> L57
            r0.m = r2     // Catch: java.lang.RuntimeException -> L57
            java.lang.Object r2 = defpackage.hs2.a(r6)     // Catch: java.lang.RuntimeException -> L57
            r0.n = r2     // Catch: java.lang.RuntimeException -> L57
            r0.q = r3     // Catch: java.lang.RuntimeException -> L57
            java.lang.Object r5 = r7.c(r5, r6, r0)     // Catch: java.lang.RuntimeException -> L57
            if (r5 != r1) goto L57
            return r1
        L57:
            b83 r5 = defpackage.b83.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.channels.PushEventReceiver.d(android.content.Intent, android.content.Context, s80):java.lang.Object");
    }

    public final c2 c() {
        c2 c2Var = this.e;
        if (c2Var != null) {
            return c2Var;
        }
        k61.r("messageHandler");
        return null;
    }

    @Override // net.metaquotes.channels.Hilt_PushEventReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        k61.e(context, "context");
        k61.e(intent, "intent");
        String str = intent.getPackage();
        String packageName = context.getPackageName();
        if (str == null || !k61.a(str, packageName)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            PushJobService.s.a(context, intent);
        } else {
            ci.b(this.d, null, null, new c(intent, context, null), 3, null);
        }
    }
}
