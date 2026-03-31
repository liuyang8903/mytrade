package defpackage;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.b;
import defpackage.f10;
import defpackage.v5;
import java.util.Collections;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class sx0 {
    private final Context a;
    private final String b;
    private final v5 c;
    private final v5.d d;
    private final d6 e;
    private final Looper f;
    private final int g;
    private final yx0 h;
    private final wt2 i;
    protected final zx0 j;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a {
        public static final a c = new C0182a().a();
        public final wt2 a;
        public final Looper b;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: sx0$a$a, reason: collision with other inner class name */
        public static class C0182a {
            private wt2 a;
            private Looper b;

            public a a() {
                if (this.a == null) {
                    this.a = new b6();
                }
                if (this.b == null) {
                    this.b = Looper.getMainLooper();
                }
                return new a(this.a, this.b);
            }

            public C0182a b(wt2 wt2Var) {
                x42.m(wt2Var, "StatusExceptionMapper must not be null.");
                this.a = wt2Var;
                return this;
            }
        }

        private a(wt2 wt2Var, Account account, Looper looper) {
            this.a = wt2Var;
            this.b = looper;
        }
    }

    private sx0(Context context, Activity activity, v5 v5Var, v5.d dVar, a aVar) {
        x42.m(context, "Null context is not permitted.");
        x42.m(v5Var, "Api must not be null.");
        x42.m(aVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) x42.m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.a = context2;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : f(context);
        this.b = attributionTag;
        this.c = v5Var;
        this.d = dVar;
        this.f = aVar.b;
        d6 a2 = d6.a(v5Var, dVar, attributionTag);
        this.e = a2;
        this.h = new wm3(this);
        zx0 u = zx0.u(context2);
        this.j = u;
        this.g = u.l();
        this.i = aVar.a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            fm3.u(activity, u, a2);
        }
        u.F(this);
    }

    private final com.google.android.gms.common.api.internal.a o(int i, com.google.android.gms.common.api.internal.a aVar) {
        aVar.i();
        this.j.A(this, i, aVar);
        return aVar;
    }

    private final gz2 p(int i, hz2 hz2Var) {
        iz2 iz2Var = new iz2();
        this.j.B(this, i, hz2Var, iz2Var, this.i);
        return iz2Var.a();
    }

    public yx0 b() {
        return this.h;
    }

    protected f10.a c() {
        f10.a aVar = new f10.a();
        aVar.d(null);
        aVar.c(Collections.EMPTY_SET);
        aVar.e(this.a.getClass().getName());
        aVar.b(this.a.getPackageName());
        return aVar;
    }

    public gz2 d(hz2 hz2Var) {
        return p(2, hz2Var);
    }

    public com.google.android.gms.common.api.internal.a e(com.google.android.gms.common.api.internal.a aVar) {
        o(1, aVar);
        return aVar;
    }

    protected String f(Context context) {
        return null;
    }

    public final d6 g() {
        return this.e;
    }

    public v5.d h() {
        return this.d;
    }

    public Context i() {
        return this.a;
    }

    protected String j() {
        return this.b;
    }

    public Looper k() {
        return this.f;
    }

    public final int l() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final v5.f m(Looper looper, rm3 rm3Var) {
        f10 a2 = c().a();
        v5.f b = ((v5.a) x42.l(this.c.a())).b(this.a, looper, a2, this.d, rm3Var, rm3Var);
        String j = j();
        if (j != null && (b instanceof b)) {
            ((b) b).O(j);
        }
        if (j == null || !(b instanceof cw1)) {
            return b;
        }
        he3.a(b);
        throw null;
    }

    public final kn3 n(Context context, Handler handler) {
        return new kn3(context, handler, c().a());
    }

    public sx0(Context context, v5 v5Var, v5.d dVar, a aVar) {
        this(context, null, v5Var, dVar, aVar);
    }
}
