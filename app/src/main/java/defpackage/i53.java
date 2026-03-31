package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class i53 implements js1 {
    private final Fragment a;
    private final Fragment b;
    private final ir1 c;
    private final qp1 d;
    private final qp1 e;

    public i53(Fragment fragment, Fragment fragment2, ir1 ir1Var) {
        k61.e(fragment, "leftHost");
        k61.e(fragment2, "rightHost");
        k61.e(ir1Var, "navGraphFactory");
        this.a = fragment;
        this.b = fragment2;
        this.c = ir1Var;
        NavHostFragment.a aVar = NavHostFragment.t0;
        this.d = aVar.a(fragment);
        this.e = aVar.a(fragment2);
    }

    public static /* synthetic */ void c(i53 i53Var, Bundle bundle, Bundle bundle2, int i, Object obj) {
        if ((i & 1) != 0) {
            bundle = null;
        }
        if ((i & 2) != 0) {
            bundle2 = null;
        }
        i53Var.b(bundle, bundle2);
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
            return d(this.d, i2, bundle, rr1Var);
        }
        if (i != R.id.content_right) {
            return false;
        }
        return d(this.e, i2, bundle, rr1Var);
    }

    public final void b(Bundle bundle, Bundle bundle2) {
        this.d.c0(this.c.a(this.d.z(), this.a.W()), bundle);
        this.e.c0(this.c.a(this.e.z(), this.b.W()), bundle2);
    }
}
