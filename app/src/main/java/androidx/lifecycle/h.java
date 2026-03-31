package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.i;
import defpackage.fj2;
import defpackage.k61;
import defpackage.kj2;
import defpackage.lb3;
import defpackage.ob1;
import defpackage.xb3;
import defpackage.yb3;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h {
    public static final h a = new h();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements fj2.a {
        @Override // fj2.a
        public void a(kj2 kj2Var) {
            k61.e(kj2Var, "owner");
            if (!(kj2Var instanceof yb3)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + kj2Var).toString());
            }
            xb3 r = ((yb3) kj2Var).r();
            fj2 u = kj2Var.u();
            Iterator it = r.c().iterator();
            while (it.hasNext()) {
                lb3 b = r.b((String) it.next());
                if (b != null) {
                    h.a(b, u, kj2Var.G());
                }
            }
            if (r.c().isEmpty()) {
                return;
            }
            u.d(a.class);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements l {
        final /* synthetic */ i m;
        final /* synthetic */ fj2 n;

        b(i iVar, fj2 fj2Var) {
            this.m = iVar;
            this.n = fj2Var;
        }

        @Override // androidx.lifecycle.l
        public void b(ob1 ob1Var, i.a aVar) {
            k61.e(ob1Var, "source");
            k61.e(aVar, "event");
            if (aVar == i.a.ON_START) {
                this.m.d(this);
                this.n.d(a.class);
            }
        }
    }

    private h() {
    }

    public static final void a(lb3 lb3Var, fj2 fj2Var, i iVar) {
        k61.e(lb3Var, "viewModel");
        k61.e(fj2Var, "registry");
        k61.e(iVar, "lifecycle");
        z zVar = (z) lb3Var.e("androidx.lifecycle.savedstate.vm.tag");
        if (zVar == null || zVar.v()) {
            return;
        }
        zVar.t(fj2Var, iVar);
        a.c(fj2Var, iVar);
    }

    public static final z b(fj2 fj2Var, i iVar, String str, Bundle bundle) {
        k61.e(fj2Var, "registry");
        k61.e(iVar, "lifecycle");
        k61.b(str);
        z zVar = new z(str, x.c.a(fj2Var.a(str), bundle));
        zVar.t(fj2Var, iVar);
        a.c(fj2Var, iVar);
        return zVar;
    }

    private final void c(fj2 fj2Var, i iVar) {
        i.b b2 = iVar.b();
        if (b2 == i.b.n || b2.e(i.b.p)) {
            fj2Var.d(a.class);
        } else {
            iVar.a(new b(iVar, fj2Var));
        }
    }
}
