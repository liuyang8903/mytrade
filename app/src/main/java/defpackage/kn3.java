package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import defpackage.v5;
import defpackage.yx0;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class kn3 extends cn3 implements yx0.a, yx0.b {
    private static final v5.a l = qn3.c;
    private final Context e;
    private final Handler f;
    private final v5.a g;
    private final Set h;
    private final f10 i;
    private vn3 j;
    private jn3 k;

    public kn3(Context context, Handler handler, f10 f10Var) {
        v5.a aVar = l;
        this.e = context;
        this.f = handler;
        this.i = (f10) x42.m(f10Var, "ClientSettings must not be null");
        this.h = f10Var.g();
        this.g = aVar;
    }

    static /* bridge */ /* synthetic */ void X(kn3 kn3Var, zak zakVar) {
        ConnectionResult m0 = zakVar.m0();
        if (m0.q0()) {
            zav zavVar = (zav) x42.l(zakVar.n0());
            ConnectionResult m02 = zavVar.m0();
            if (!m02.q0()) {
                String valueOf = String.valueOf(m02);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                kn3Var.k.b(m02);
                kn3Var.j.disconnect();
                return;
            }
            kn3Var.k.c(zavVar.n0(), kn3Var.h);
        } else {
            kn3Var.k.b(m0);
        }
        kn3Var.j.disconnect();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [v5$f, vn3] */
    public final void Y(jn3 jn3Var) {
        vn3 vn3Var = this.j;
        if (vn3Var != null) {
            vn3Var.disconnect();
        }
        this.i.k(Integer.valueOf(System.identityHashCode(this)));
        v5.a aVar = this.g;
        Context context = this.e;
        Handler handler = this.f;
        f10 f10Var = this.i;
        this.j = aVar.b(context, handler.getLooper(), f10Var, f10Var.h(), this, this);
        this.k = jn3Var;
        Set set = this.h;
        if (set == null || set.isEmpty()) {
            this.f.post(new hn3(this));
        } else {
            this.j.o();
        }
    }

    public final void Z() {
        vn3 vn3Var = this.j;
        if (vn3Var != null) {
            vn3Var.disconnect();
        }
    }

    @Override // defpackage.z50
    public final void e(int i) {
        this.k.d(i);
    }

    @Override // defpackage.ly1
    public final void g(ConnectionResult connectionResult) {
        this.k.b(connectionResult);
    }

    @Override // defpackage.z50
    public final void h(Bundle bundle) {
        this.j.c(this);
    }

    @Override // defpackage.wn3
    public final void w(zak zakVar) {
        this.f.post(new in3(this, zakVar));
    }
}
