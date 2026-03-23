package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import defpackage.u5;
import defpackage.ut0;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class g73 extends y63 implements ut0.a, ut0.b {
    private static final u5.a l = m73.c;
    private final Context e;
    private final Handler f;
    private final u5.a g;
    private final Set h;
    private final m00 i;
    private r73 j;
    private f73 k;

    public g73(Context context, Handler handler, m00 m00Var) {
        u5.a aVar = l;
        this.e = context;
        this.f = handler;
        this.i = (m00) kw1.m(m00Var, "ClientSettings must not be null");
        this.h = m00Var.g();
        this.g = aVar;
    }

    static /* bridge */ /* synthetic */ void X(g73 g73Var, zak zakVar) {
        ConnectionResult c0 = zakVar.c0();
        if (c0.i0()) {
            zav zavVar = (zav) kw1.l(zakVar.d0());
            ConnectionResult c02 = zavVar.c0();
            if (!c02.i0()) {
                String valueOf = String.valueOf(c02);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                g73Var.k.b(c02);
                g73Var.j.disconnect();
                return;
            }
            g73Var.k.c(zavVar.d0(), g73Var.h);
        } else {
            g73Var.k.b(c0);
        }
        g73Var.j.disconnect();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [r73, u5$f] */
    public final void Y(f73 f73Var) {
        r73 r73Var = this.j;
        if (r73Var != null) {
            r73Var.disconnect();
        }
        this.i.k(Integer.valueOf(System.identityHashCode(this)));
        u5.a aVar = this.g;
        Context context = this.e;
        Handler handler = this.f;
        m00 m00Var = this.i;
        this.j = aVar.b(context, handler.getLooper(), m00Var, m00Var.h(), this, this);
        this.k = f73Var;
        Set set = this.h;
        if (set == null || set.isEmpty()) {
            this.f.post(new d73(this));
        } else {
            this.j.o();
        }
    }

    public final void Z() {
        r73 r73Var = this.j;
        if (r73Var != null) {
            r73Var.disconnect();
        }
    }

    @Override // defpackage.b50
    public final void e(int i) {
        this.k.d(i);
    }

    @Override // defpackage.kq1
    public final void g(ConnectionResult connectionResult) {
        this.k.b(connectionResult);
    }

    @Override // defpackage.b50
    public final void h(Bundle bundle) {
        this.j.c(this);
    }

    @Override // defpackage.s73
    public final void w(zak zakVar) {
        this.f.post(new e73(this, zakVar));
    }
}
