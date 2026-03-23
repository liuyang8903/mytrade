package defpackage;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.b;
import defpackage.m00;
import defpackage.u5;
import java.util.Collections;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ot0 {
    private final Context a;
    private final String b;
    private final u5 c;
    private final u5.d d;
    private final c6 e;
    private final Looper f;
    private final int g;
    private final ut0 h;
    private final fi2 i;
    protected final vt0 j;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a {
        public static final a c = new C0166a().a();
        public final fi2 a;
        public final Looper b;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ot0$a$a, reason: collision with other inner class name */
        public static class C0166a {
            private fi2 a;
            private Looper b;

            public a a() {
                if (this.a == null) {
                    this.a = new a6();
                }
                if (this.b == null) {
                    this.b = Looper.getMainLooper();
                }
                return new a(this.a, this.b);
            }

            public C0166a b(fi2 fi2Var) {
                kw1.m(fi2Var, "StatusExceptionMapper must not be null.");
                this.a = fi2Var;
                return this;
            }
        }

        private a(fi2 fi2Var, Account account, Looper looper) {
            this.a = fi2Var;
            this.b = looper;
        }
    }

    private ot0(Context context, Activity activity, u5 u5Var, u5.d dVar, a aVar) {
        kw1.m(context, "Null context is not permitted.");
        kw1.m(u5Var, "Api must not be null.");
        kw1.m(aVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) kw1.m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.a = context2;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : f(context);
        this.b = attributionTag;
        this.c = u5Var;
        this.d = dVar;
        this.f = aVar.b;
        c6 a2 = c6.a(u5Var, dVar, attributionTag);
        this.e = a2;
        this.h = new s63(this);
        vt0 u = vt0.u(context2);
        this.j = u;
        this.g = u.l();
        this.i = aVar.a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            b63.u(activity, u, a2);
        }
        u.F(this);
    }

    private final com.google.android.gms.common.api.internal.a o(int i, com.google.android.gms.common.api.internal.a aVar) {
        aVar.i();
        this.j.A(this, i, aVar);
        return aVar;
    }

    private final bn2 p(int i, cn2 cn2Var) {
        dn2 dn2Var = new dn2();
        this.j.B(this, i, cn2Var, dn2Var, this.i);
        return dn2Var.a();
    }

    public ut0 b() {
        return this.h;
    }

    protected m00.a c() {
        m00.a aVar = new m00.a();
        aVar.d(null);
        aVar.c(Collections.EMPTY_SET);
        aVar.e(this.a.getClass().getName());
        aVar.b(this.a.getPackageName());
        return aVar;
    }

    public bn2 d(cn2 cn2Var) {
        return p(2, cn2Var);
    }

    public com.google.android.gms.common.api.internal.a e(com.google.android.gms.common.api.internal.a aVar) {
        o(1, aVar);
        return aVar;
    }

    protected String f(Context context) {
        return null;
    }

    public final c6 g() {
        return this.e;
    }

    public u5.d h() {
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
    public final u5.f m(Looper looper, n63 n63Var) {
        m00 a2 = c().a();
        u5.f b = ((u5.a) kw1.l(this.c.a())).b(this.a, looper, a2, this.d, n63Var, n63Var);
        String j = j();
        if (j != null && (b instanceof b)) {
            ((b) b).O(j);
        }
        if (j == null || !(b instanceof fo1)) {
            return b;
        }
        g03.a(b);
        throw null;
    }

    public final g73 n(Context context, Handler handler) {
        return new g73(context, handler, c().a());
    }

    public ot0(Context context, u5 u5Var, u5.d dVar, a aVar) {
        this(context, null, u5Var, dVar, aVar);
    }
}
