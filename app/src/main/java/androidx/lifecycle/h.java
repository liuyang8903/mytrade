package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.i;
import defpackage.fy2;
import defpackage.gy2;
import defpackage.p61;
import defpackage.p82;
import defpackage.tx2;
import defpackage.u82;
import defpackage.v11;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class h {
    public static final h a = new h();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements p82.a {
        @Override // p82.a
        public void a(u82 u82Var) {
            v11.e(u82Var, "owner");
            if (!(u82Var instanceof gy2)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + u82Var).toString());
            }
            fy2 r = ((gy2) u82Var).r();
            p82 u = u82Var.u();
            Iterator it = r.c().iterator();
            while (it.hasNext()) {
                tx2 b = r.b((String) it.next());
                if (b != null) {
                    h.a(b, u, u82Var.E());
                }
            }
            if (r.c().isEmpty()) {
                return;
            }
            u.d(a.class);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements l {
        final /* synthetic */ i m;
        final /* synthetic */ p82 n;

        b(i iVar, p82 p82Var) {
            this.m = iVar;
            this.n = p82Var;
        }

        @Override // androidx.lifecycle.l
        public void b(p61 p61Var, i.a aVar) {
            v11.e(p61Var, "source");
            v11.e(aVar, "event");
            if (aVar == i.a.ON_START) {
                this.m.d(this);
                this.n.d(a.class);
            }
        }
    }

    private h() {
    }

    public static final void a(tx2 tx2Var, p82 p82Var, i iVar) {
        v11.e(tx2Var, "viewModel");
        v11.e(p82Var, "registry");
        v11.e(iVar, "lifecycle");
        z zVar = (z) tx2Var.k("androidx.lifecycle.savedstate.vm.tag");
        if (zVar == null || zVar.r()) {
            return;
        }
        zVar.a(p82Var, iVar);
        a.c(p82Var, iVar);
    }

    public static final z b(p82 p82Var, i iVar, String str, Bundle bundle) {
        v11.e(p82Var, "registry");
        v11.e(iVar, "lifecycle");
        v11.b(str);
        z zVar = new z(str, x.c.a(p82Var.a(str), bundle));
        zVar.a(p82Var, iVar);
        a.c(p82Var, iVar);
        return zVar;
    }

    private final void c(p82 p82Var, i iVar) {
        i.b b2 = iVar.b();
        if (b2 == i.b.n || b2.b(i.b.p)) {
            p82Var.d(a.class);
        } else {
            iVar.a(new b(iVar, p82Var));
        }
    }
}
