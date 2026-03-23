package defpackage;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class vn3 implements sn3 {
    private static vn3 c;
    private final Context a;
    private final ContentObserver b;

    private vn3() {
        this.a = null;
        this.b = null;
    }

    static vn3 b(Context context) {
        vn3 vn3Var;
        synchronized (vn3.class) {
            try {
                if (c == null) {
                    c = st1.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new vn3(context) : new vn3();
                }
                vn3Var = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vn3Var;
    }

    static synchronized void e() {
        Context context;
        synchronized (vn3.class) {
            try {
                vn3 vn3Var = c;
                if (vn3Var != null && (context = vn3Var.a) != null && vn3Var.b != null) {
                    context.getContentResolver().unregisterContentObserver(c.b);
                }
                c = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.sn3
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        Context context = this.a;
        if (context != null && !kn3.a(context)) {
            try {
                return (String) qn3.a(new rn3() { // from class: tn3
                    @Override // defpackage.rn3
                    public final Object a() {
                        return vn3.this.d(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e);
            }
        }
        return null;
    }

    final /* synthetic */ String d(String str) {
        return bn3.a(this.a.getContentResolver(), str, null);
    }

    private vn3(Context context) {
        this.a = context;
        un3 un3Var = new un3(this, null);
        this.b = un3Var;
        context.getContentResolver().registerContentObserver(bn3.a, true, un3Var);
    }
}
