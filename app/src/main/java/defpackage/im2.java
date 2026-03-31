package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class im2 {
    private final mk1 a;
    private final yo2 b;
    private final ym1 c;
    private final y73 d;
    private final o23 e;
    private final Handler f = new Handler();
    private Runnable g = null;
    private final m23 h;

    public im2(mk1 mk1Var, yo2 yo2Var, ym1 ym1Var, y73 y73Var, o23 o23Var, m23 m23Var) {
        this.a = mk1Var;
        this.b = yo2Var;
        this.c = ym1Var;
        this.d = y73Var;
        this.e = o23Var;
        this.h = m23Var;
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
            Runnable runnable2 = new Runnable() { // from class: hm2
                @Override // java.lang.Runnable
                public final void run() {
                    im2.this.h(context, z);
                }
            };
            this.g = runnable2;
            this.f.postDelayed(runnable2, 5000L);
        } catch (Throwable th) {
            throw th;
        }
    }
}
