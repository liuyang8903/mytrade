package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class u13 implements js1 {
    private final Fragment a;
    private final Fragment b;
    private final Fragment c;
    private final ir1 d;
    private final qp1 e;
    private final qp1 f;
    private final qp1 g;

    public u13(Fragment fragment, Fragment fragment2, Fragment fragment3, ir1 ir1Var) {
        k61.e(fragment, "leftHost");
        k61.e(fragment2, "rightHost");
        k61.e(fragment3, "bottomHost");
        k61.e(ir1Var, "navGraphFactory");
        this.a = fragment;
        this.b = fragment2;
        this.c = fragment3;
        this.d = ir1Var;
        NavHostFragment.a aVar = NavHostFragment.t0;
        this.e = aVar.a(fragment);
        this.f = aVar.a(fragment2);
        this.g = aVar.a(fragment3);
    }

    public static /* synthetic */ void c(u13 u13Var, Bundle bundle, Bundle bundle2, Bundle bundle3, int i, Object obj) {
        if ((i & 1) != 0) {
            bundle = null;
        }
        if ((i & 2) != 0) {
            bundle2 = null;
        }
        if ((i & 4) != 0) {
            bundle3 = null;
        }
        u13Var.b(bundle, bundle2, bundle3);
    }

    private final boolean d(qp1 qp1Var, int i, Bundle bundle, rr1 rr1Var) {
        if (qp1Var.x().M(i) == null) {
            return false;
        }
        qp1Var.L(i, bundle, rr1Var);
        return true;
    }

    @Override // defpackage.js1
    public boolean a(int i, int i2, Bundle bundle, rr1 rr1Var) {
        if (i == R.id.content) {
            return d(this.e, i2, bundle, rr1Var);
        }
        if (i == R.id.content_bottom) {
            return d(this.g, i2, bundle, rr1Var);
        }
        if (i != R.id.content_right) {
            return false;
        }
        return d(this.f, i2, bundle, rr1Var);
    }

    public final void b(Bundle bundle, Bundle bundle2, Bundle bundle3) {
        this.e.c0(this.d.a(this.e.z(), this.a.W()), bundle);
        this.f.c0(this.d.a(this.f.z(), this.b.W()), bundle2);
        this.g.c0(this.d.a(this.g.z(), this.c.W()), bundle3);
    }
}
