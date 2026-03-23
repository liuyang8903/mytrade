package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class lp2 implements yl1 {
    private final Fragment a;
    private final Fragment b;
    private final Fragment c;
    private final al1 d;
    private final ij1 e;
    private final ij1 f;
    private final ij1 g;

    public lp2(Fragment fragment, Fragment fragment2, Fragment fragment3, al1 al1Var) {
        v11.e(fragment, "leftHost");
        v11.e(fragment2, "rightHost");
        v11.e(fragment3, "bottomHost");
        v11.e(al1Var, "navGraphFactory");
        this.a = fragment;
        this.b = fragment2;
        this.c = fragment3;
        this.d = al1Var;
        NavHostFragment.a aVar = NavHostFragment.t0;
        this.e = aVar.a(fragment);
        this.f = aVar.a(fragment2);
        this.g = aVar.a(fragment3);
    }

    public static /* synthetic */ void c(lp2 lp2Var, Bundle bundle, Bundle bundle2, Bundle bundle3, int i, Object obj) {
        if ((i & 1) != 0) {
            bundle = null;
        }
        if ((i & 2) != 0) {
            bundle2 = null;
        }
        if ((i & 4) != 0) {
            bundle3 = null;
        }
        lp2Var.b(bundle, bundle2, bundle3);
    }

    private final boolean d(ij1 ij1Var, int i, Bundle bundle, jl1 jl1Var) {
        if (ij1Var.x().K(i) == null) {
            return false;
        }
        ij1Var.L(i, bundle, jl1Var);
        return true;
    }

    @Override // defpackage.yl1
    public boolean a(int i, int i2, Bundle bundle, jl1 jl1Var) {
        if (i == R.id.content) {
            return d(this.e, i2, bundle, jl1Var);
        }
        if (i == R.id.content_bottom) {
            return d(this.g, i2, bundle, jl1Var);
        }
        if (i != R.id.content_right) {
            return false;
        }
        return d(this.f, i2, bundle, jl1Var);
    }

    public final void b(Bundle bundle, Bundle bundle2, Bundle bundle3) {
        this.e.c0(this.d.a(this.e.z(), this.a.W()), bundle);
        this.f.c0(this.d.a(this.f.z(), this.b.W()), bundle2);
        this.g.c0(this.d.a(this.g.z(), this.c.W()), bundle3);
    }
}
