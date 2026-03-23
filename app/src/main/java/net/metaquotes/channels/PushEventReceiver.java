package net.metaquotes.channels;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import defpackage.ae0;
import defpackage.c30;
import defpackage.g52;
import defpackage.l80;
import defpackage.m80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.oh;
import defpackage.p70;
import defpackage.qu2;
import defpackage.sa0;
import defpackage.v11;
import defpackage.vj2;
import defpackage.w11;
import defpackage.zr0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class PushEventReceiver extends Hilt_PushEventReceiver {
    public static final a f = new a(null);
    private final c30 c;
    private final l80 d;
    public b2 e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends p70 {
        Object p;
        Object q;
        /* synthetic */ Object r;
        int t;

        b(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return PushEventReceiver.this.d(null, null, this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends mk2 implements zr0 {
        int q;
        final /* synthetic */ Intent s;
        final /* synthetic */ Context t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Intent intent, Context context, n70 n70Var) {
            super(2, n70Var);
            this.s = intent;
            this.t = context;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((c) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return PushEventReceiver.this.new c(this.s, this.t, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                PushEventReceiver pushEventReceiver = PushEventReceiver.this;
                Intent intent = this.s;
                Context context = this.t;
                this.q = 1;
                if (pushEventReceiver.d(intent, context, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    public PushEventReceiver() {
        c30 b2 = vj2.b(null, 1, null);
        this.c = b2;
        this.d = m80.a(ae0.b().N(b2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(4:19|(2:21|(1:23))|13|14)|12|13|14))|25|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(android.content.Intent r5, android.content.Context r6, defpackage.n70 r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof net.metaquotes.channels.PushEventReceiver.b
            if (r0 == 0) goto L13
            r0 = r7
            net.metaquotes.channels.PushEventReceiver$b r0 = (net.metaquotes.channels.PushEventReceiver.b) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            net.metaquotes.channels.PushEventReceiver$b r0 = new net.metaquotes.channels.PushEventReceiver$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.r
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.t
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.q
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Object r5 = r0.p
            android.content.Intent r5 = (android.content.Intent) r5
            defpackage.g52.b(r7)     // Catch: java.lang.RuntimeException -> L57
            goto L57
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            defpackage.g52.b(r7)
            if (r5 == 0) goto L57
            net.metaquotes.channels.b2 r7 = r4.c()     // Catch: java.lang.RuntimeException -> L57
            java.lang.Object r2 = defpackage.zg2.a(r5)     // Catch: java.lang.RuntimeException -> L57
            r0.p = r2     // Catch: java.lang.RuntimeException -> L57
            java.lang.Object r2 = defpackage.zg2.a(r6)     // Catch: java.lang.RuntimeException -> L57
            r0.q = r2     // Catch: java.lang.RuntimeException -> L57
            r0.t = r3     // Catch: java.lang.RuntimeException -> L57
            java.lang.Object r5 = r7.c(r5, r6, r0)     // Catch: java.lang.RuntimeException -> L57
            if (r5 != r1) goto L57
            return r1
        L57:
            qu2 r5 = defpackage.qu2.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.channels.PushEventReceiver.d(android.content.Intent, android.content.Context, n70):java.lang.Object");
    }

    public final b2 c() {
        b2 b2Var = this.e;
        if (b2Var != null) {
            return b2Var;
        }
        v11.r("messageHandler");
        return null;
    }

    @Override // net.metaquotes.channels.Hilt_PushEventReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        v11.e(context, "context");
        v11.e(intent, "intent");
        String str = intent.getPackage();
        String packageName = context.getPackageName();
        if (str == null || !v11.a(str, packageName)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            PushJobService.s.a(context, intent);
        } else {
            oh.b(this.d, null, null, new c(intent, context, null), 3, null);
        }
    }
}
