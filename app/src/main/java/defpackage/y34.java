package defpackage;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class y34 implements v34 {
    private static y34 c;
    private final Context a;
    private final ContentObserver b;

    private y34() {
        this.a = null;
        this.b = null;
    }

    static y34 b(Context context) {
        y34 y34Var;
        synchronized (y34.class) {
            try {
                if (c == null) {
                    c = a22.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new y34(context) : new y34();
                }
                y34Var = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y34Var;
    }

    static synchronized void e() {
        Context context;
        synchronized (y34.class) {
            try {
                y34 y34Var = c;
                if (y34Var != null && (context = y34Var.a) != null && y34Var.b != null) {
                    context.getContentResolver().unregisterContentObserver(c.b);
                }
                c = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.v34
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        Context context = this.a;
        if (context != null && !n34.a(context)) {
            try {
                return (String) t34.a(new u34() { // from class: w34
                    @Override // defpackage.u34
                    public final Object a() {
                        return y34.this.d(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e);
            }
        }
        return null;
    }

    final /* synthetic */ String d(String str) {
        return f34.a(this.a.getContentResolver(), str, null);
    }

    private y34(Context context) {
        this.a = context;
        x34 x34Var = new x34(this, null);
        this.b = x34Var;
        context.getContentResolver().registerContentObserver(f34.a, true, x34Var);
    }
}
