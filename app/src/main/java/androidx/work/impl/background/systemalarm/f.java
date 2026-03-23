package androidx.work.impl.background.systemalarm;

import android.content.Context;
import defpackage.a43;
import defpackage.b92;
import defpackage.e91;
import defpackage.g43;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class f implements b92 {
    private static final String n = e91.i("SystemAlarmScheduler");
    private final Context m;

    public f(Context context) {
        this.m = context.getApplicationContext();
    }

    private void a(a43 a43Var) {
        e91.e().a(n, "Scheduling work with workSpecId " + a43Var.a);
        this.m.startService(b.f(this.m, g43.a(a43Var)));
    }

    @Override // defpackage.b92
    public boolean c() {
        return true;
    }

    @Override // defpackage.b92
    public void d(String str) {
        this.m.startService(b.h(this.m, str));
    }

    @Override // defpackage.b92
    public void e(a43... a43VarArr) {
        for (a43 a43Var : a43VarArr) {
            a(a43Var);
        }
    }
}
