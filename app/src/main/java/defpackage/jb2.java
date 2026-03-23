package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class jb2 {
    private final pe1 a;
    private final wd2 b;
    private final xg1 c;
    private final nu2 d;
    private final cq2 e;
    private final Handler f = new Handler();
    private Runnable g = null;
    private final aq2 h;

    public jb2(pe1 pe1Var, wd2 wd2Var, xg1 xg1Var, nu2 nu2Var, cq2 cq2Var, aq2 aq2Var) {
        this.a = pe1Var;
        this.b = wd2Var;
        this.c = xg1Var;
        this.d = nu2Var;
        this.e = cq2Var;
        this.h = aq2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void h(Context context, boolean z) {
        if (!f() && !z) {
            this.b.putInt("GCM.Status", 0);
            return;
        }
        this.b.putString("BIND_LAST_HASH", this.h.b(this.e.b()));
        i(context);
    }

    private boolean d() {
        return !TextUtils.isEmpty(this.c.get());
    }

    private boolean e() {
        return !TextUtils.isEmpty(this.d.a());
    }

    private boolean f() {
        boolean d = d();
        if (!g() && d) {
            return false;
        }
        boolean e = e();
        boolean a = this.a.a();
        boolean z = e && !TextUtils.isEmpty(this.e.b());
        return (!a && z) || (!d && (a && z));
    }

    private boolean g() {
        return !this.h.b(this.e.b()).equals(this.b.getString("BIND_LAST_HASH", null));
    }

    private void i(Context context) {
        Intent intent = new Intent("net.metaquotes.channels.intent.BIND");
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
    }

    public synchronized void b(final Context context, final boolean z) {
        try {
            Runnable runnable = this.g;
            if (runnable != null) {
                this.f.removeCallbacks(runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: ib2
                @Override // java.lang.Runnable
                public final void run() {
                    jb2.this.h(context, z);
                }
            };
            this.g = runnable2;
            this.f.postDelayed(runnable2, 5000L);
        } catch (Throwable th) {
            throw th;
        }
    }
}
