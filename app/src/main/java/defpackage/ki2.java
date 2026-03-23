package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ki2 {
    private static final Lock c = new ReentrantLock();
    private static ki2 d;
    private final Lock a = new ReentrantLock();
    private final SharedPreferences b;

    ki2(Context context) {
        this.b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static ki2 b(Context context) {
        kw1.l(context);
        Lock lock = c;
        lock.lock();
        try {
            if (d == null) {
                d = new ki2(context.getApplicationContext());
            }
            ki2 ki2Var = d;
            lock.unlock();
            return ki2Var;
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
                return GoogleSignInAccount.o0(g);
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
                return GoogleSignInOptions.n0(g);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public String e() {
        return g("refreshToken");
    }

    public void f(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        kw1.l(googleSignInAccount);
        kw1.l(googleSignInOptions);
        h("defaultGoogleSignInAccount", googleSignInAccount.p0());
        kw1.l(googleSignInAccount);
        kw1.l(googleSignInOptions);
        String p0 = googleSignInAccount.p0();
        h(i("googleSignInAccount", p0), googleSignInAccount.q0());
        h(i("googleSignInOptions", p0), googleSignInOptions.r0());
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
