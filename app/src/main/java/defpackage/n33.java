package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class n33 {
    private final Context a;
    private final s60 b;
    private final gd c;
    private final s60 d;
    private final s60 e;

    public n33(Context context, kz2 kz2Var, s60 s60Var, gd gdVar, s60 s60Var2, s60 s60Var3) {
        k61.e(context, "context");
        k61.e(kz2Var, "taskExecutor");
        k61.e(s60Var, "batteryChargingTracker");
        k61.e(gdVar, "batteryNotLowTracker");
        k61.e(s60Var2, "networkStateTracker");
        k61.e(s60Var3, "storageNotLowTracker");
        this.a = context;
        this.b = s60Var;
        this.c = gdVar;
        this.d = s60Var2;
        this.e = s60Var3;
    }

    public final s60 a() {
        return this.b;
    }

    public final gd b() {
        return this.c;
    }

    public final Context c() {
        return this.a;
    }

    public final s60 d() {
        return this.d;
    }

    public final s60 e() {
        return this.e;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ n33(android.content.Context r8, defpackage.kz2 r9, defpackage.s60 r10, defpackage.gd r11, defpackage.s60 r12, defpackage.s60 r13, int r14, defpackage.qc0 r15) {
        /*
            r7 = this;
            r0 = r14 & 4
            java.lang.String r1 = "getApplicationContext(...)"
            if (r0 == 0) goto L14
            dd r0 = new dd
            android.content.Context r3 = r8.getApplicationContext()
            defpackage.k61.d(r3, r1)
            r0.<init>(r3, r9)
            r3 = r0
            goto L15
        L14:
            r3 = r10
        L15:
            r0 = r14 & 8
            if (r0 == 0) goto L27
            gd r0 = new gd
            android.content.Context r4 = r8.getApplicationContext()
            defpackage.k61.d(r4, r1)
            r0.<init>(r4, r9)
            r4 = r0
            goto L28
        L27:
            r4 = r11
        L28:
            r0 = r14 & 16
            if (r0 == 0) goto L39
            android.content.Context r0 = r8.getApplicationContext()
            defpackage.k61.d(r0, r1)
            s60 r0 = defpackage.wt1.a(r0, r9)
            r5 = r0
            goto L3a
        L39:
            r5 = r12
        L3a:
            r0 = r14 & 32
            if (r0 == 0) goto L4f
            ku2 r0 = new ku2
            android.content.Context r6 = r8.getApplicationContext()
            defpackage.k61.d(r6, r1)
            r0.<init>(r6, r9)
            r6 = r0
            r1 = r8
            r2 = r9
            r0 = r7
            goto L53
        L4f:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
        L53:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n33.<init>(android.content.Context, kz2, s60, gd, s60, s60, int, qc0):void");
    }
}
