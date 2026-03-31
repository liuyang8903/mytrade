package net.metaquotes.metatrader4.ui.eula;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.k61;
import defpackage.s80;
import defpackage.u80;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class CheckCampaignWorker extends CoroutineWorker {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        /* synthetic */ Object m;
        int o;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= Integer.MIN_VALUE;
            return CheckCampaignWorker.this.o(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckCampaignWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k61.e(context, "context");
        k61.e(workerParameters, "params");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object o(defpackage.s80 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof net.metaquotes.metatrader4.ui.eula.CheckCampaignWorker.a
            if (r0 == 0) goto L13
            r0 = r6
            net.metaquotes.metatrader4.ui.eula.CheckCampaignWorker$a r0 = (net.metaquotes.metatrader4.ui.eula.CheckCampaignWorker.a) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            net.metaquotes.metatrader4.ui.eula.CheckCampaignWorker$a r0 = new net.metaquotes.metatrader4.ui.eula.CheckCampaignWorker$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.m
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.o
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            defpackage.bf2.b(r6)     // Catch: java.lang.Exception -> L55
            goto L4b
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            defpackage.bf2.b(r6)
            cj r6 = new cj     // Catch: java.lang.Exception -> L55
            r6.<init>()     // Catch: java.lang.Exception -> L55
            android.content.Context r2 = r5.a()     // Catch: java.lang.Exception -> L55
            java.lang.String r4 = "getApplicationContext(...)"
            defpackage.k61.d(r2, r4)     // Catch: java.lang.Exception -> L55
            r0.o = r3     // Catch: java.lang.Exception -> L55
            java.lang.Object r6 = r6.f(r2, r0)     // Catch: java.lang.Exception -> L55
            if (r6 != r1) goto L4b
            return r1
        L4b:
            androidx.work.c$a r6 = androidx.work.c.a.c()
            java.lang.String r0 = "success(...)"
            defpackage.k61.d(r6, r0)
            return r6
        L55:
            androidx.work.c$a r6 = androidx.work.c.a.a()
            java.lang.String r0 = "failure(...)"
            defpackage.k61.d(r6, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.eula.CheckCampaignWorker.o(s80):java.lang.Object");
    }
}
