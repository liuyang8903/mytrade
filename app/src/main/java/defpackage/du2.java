package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class du2 {
    private static final Lock c = new ReentrantLock();
    private static du2 d;
    private final Lock a = new ReentrantLock();
    private final SharedPreferences b;

    du2(Context context) {
        this.b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static du2 b(Context context) {
        x42.l(context);
        Lock lock = c;
        lock.lock();
        try {
            if (d == null) {
                d = new du2(context.getApplicationContext());
            }
            du2 du2Var = d;
            lock.unlock();
            return du2Var;
        } catch (Throwable th) {
            c.unlock();
            throw th;
        }
    }

    private static final String i(String str, String str2) {
        return str + ":" + str2;
    }

    public void a() {
        this.a.lock();
        try {
            this.b.edit().clear().apply();
        } finally {
            this.a.unlock();
        }
    }

    public GoogleSignInAccount c() {
        String g;
        String g2 = g("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(g2) && (g = g(i("googleSignInAccount", g2))) != null) {
            try {
                return GoogleSignInAccount.w0(g);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public GoogleSignInOptions d() {
        String g;
        String g2 = g("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(g2) && (g = g(i("googleSignInOptions", g2))) != null) {
            try {
                return GoogleSignInOptions.v0(g);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public String e() {
        return g("refreshToken");
    }

    public void f(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        x42.l(googleSignInAccount);
        x42.l(googleSignInOptions);
        h("defaultGoogleSignInAccount", googleSignInAccount.x0());
        x42.l(googleSignInAccount);
        x42.l(googleSignInOptions);
        String x0 = googleSignInAccount.x0();
        h(i("googleSignInAccount", x0), googleSignInAccount.y0());
        h(i("googleSignInOptions", x0), googleSignInOptions.z0());
    }

    protected final String g(String str) {
        this.a.lock();
        try {
            return this.b.getString(str, null);
        } finally {
            this.a.unlock();
        }
    }

    protected final void h(String str, String str2) {
        this.a.lock();
        try {
            this.b.edit().putString(str, str2).apply();
        } finally {
            this.a.unlock();
        }
    }
}
