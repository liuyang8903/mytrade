package defpackage;

import androidx.lifecycle.i;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import defpackage.yc1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class y02 extends RecyclerView.h {
    private boolean d;
    private final o8 e;
    private final nr0 f;
    private final nr0 g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends RecyclerView.j {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i, int i2) {
            y02.I(y02.this);
            y02.this.H(this);
            super.d(i, i2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements nv0 {
        private boolean m = true;

        b() {
        }

        public void a(e30 e30Var) {
            k61.e(e30Var, "loadStates");
            if (this.m) {
                this.m = false;
            } else if (e30Var.e().f() instanceof yc1.c) {
                y02.I(y02.this);
                y02.this.N(this);
            }
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((e30) obj);
            return b83.a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y02(e.f fVar) {
        this(fVar, null, null, 6, null);
        k61.e(fVar, "diffCallback");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(y02 y02Var) {
        if (y02Var.k() != RecyclerView.h.a.PREVENT || y02Var.d) {
            return;
        }
        y02Var.G(RecyclerView.h.a.ALLOW);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void G(RecyclerView.h.a aVar) {
        k61.e(aVar, "strategy");
        this.d = true;
        super.G(aVar);
    }

    public final void K(nv0 nv0Var) {
        k61.e(nv0Var, "listener");
        this.e.k(nv0Var);
    }

    protected final Object L(int i) {
        return this.e.n(i);
    }

    public final Object M(int i) {
        return this.e.t(i);
    }

    public final void N(nv0 nv0Var) {
        k61.e(nv0Var, "listener");
        this.e.u(nv0Var);
    }

    public final void O(i iVar, x02 x02Var) {
        k61.e(iVar, "lifecycle");
        k61.e(x02Var, "pagingData");
        this.e.v(iVar, x02Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int a() {
        return this.e.o();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final long i(int i) {
        return super.i(i);
    }

    public /* synthetic */ y02(e.f fVar, f90 f90Var, f90 f90Var2, int i, qc0 qc0Var) {
        this(fVar, (i & 2) != 0 ? dg0.c() : f90Var, (i & 4) != 0 ? dg0.a() : f90Var2);
    }

    public y02(e.f fVar, f90 f90Var, f90 f90Var2) {
        k61.e(fVar, "diffCallback");
        k61.e(f90Var, "mainDispatcher");
        k61.e(f90Var2, "workerDispatcher");
        o8 o8Var = new o8(fVar, new androidx.recyclerview.widget.b(this), f90Var, f90Var2);
        this.e = o8Var;
        super.G(RecyclerView.h.a.PREVENT);
        E(new a());
        K(new b());
        this.f = o8Var.p();
        this.g = o8Var.r();
    }
}
