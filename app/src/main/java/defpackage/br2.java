package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class br2 {
    private final Context a;
    private final l50 b;
    private final yc c;
    private final l50 d;
    private final l50 e;

    public br2(Context context, hn2 hn2Var, l50 l50Var, yc ycVar, l50 l50Var2, l50 l50Var3) {
        v11.e(context, "context");
        v11.e(hn2Var, "taskExecutor");
        v11.e(l50Var, "batteryChargingTracker");
        v11.e(ycVar, "batteryNotLowTracker");
        v11.e(l50Var2, "networkStateTracker");
        v11.e(l50Var3, "storageNotLowTracker");
        this.a = context;
        this.b = l50Var;
        this.c = ycVar;
        this.d = l50Var2;
        this.e = l50Var3;
    }

    public final l50 a() {
        return this.b;
    }

    public final yc b() {
        return this.c;
    }

    public final Context c() {
        return this.a;
    }

    public final l50 d() {
        return this.d;
    }

    public final l50 e() {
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
    public /* synthetic */ br2(android.content.Context r8, defpackage.hn2 r9, defpackage.l50 r10, defpackage.yc r11, defpackage.l50 r12, defpackage.l50 r13, int r14, defpackage.sa0 r15) {
        /*
            r7 = this;
            r0 = r14 & 4
            java.lang.String r1 = "context.applicationContext"
            if (r0 == 0) goto L14
            vc r0 = new vc
            android.content.Context r3 = r8.getApplicationContext()
            defpackage.v11.d(r3, r1)
            r0.<init>(r3, r9)
            r3 = r0
            goto L15
        L14:
            r3 = r10
        L15:
            r0 = r14 & 8
            if (r0 == 0) goto L27
            yc r0 = new yc
            android.content.Context r4 = r8.getApplicationContext()
            defpackage.v11.d(r4, r1)
            r0.<init>(r4, r9)
            r4 = r0
            goto L28
        L27:
            r4 = r11
        L28:
            r0 = r14 & 16
            if (r0 == 0) goto L39
            android.content.Context r0 = r8.getApplicationContext()
            defpackage.v11.d(r0, r1)
            l50 r0 = defpackage.kn1.a(r0, r9)
            r5 = r0
            goto L3a
        L39:
            r5 = r12
        L3a:
            r0 = r14 & 32
            if (r0 == 0) goto L4f
            ni2 r0 = new ni2
            android.content.Context r6 = r8.getApplicationContext()
            defpackage.v11.d(r6, r1)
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.br2.<init>(android.content.Context, hn2, l50, yc, l50, l50, int, sa0):void");
    }
}
