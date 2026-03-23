package defpackage;

import androidx.lifecycle.i;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import defpackage.v71;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ys1 extends RecyclerView.h {
    private boolean d;
    private final r8 e;
    private final vn0 f;
    private final vn0 g;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends RecyclerView.j {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i, int i2) {
            ys1.I(ys1.this);
            ys1.this.H(this);
            super.d(i, i2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements lr0 {
        private boolean m = true;

        b() {
        }

        public void a(e20 e20Var) {
            v11.e(e20Var, "loadStates");
            if (this.m) {
                this.m = false;
            } else if (e20Var.e().f() instanceof v71.c) {
                ys1.I(ys1.this);
                ys1.this.N(this);
            }
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((e20) obj);
            return qu2.a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ys1(e.f fVar) {
        this(fVar, null, null, 6, null);
        v11.e(fVar, "diffCallback");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(ys1 ys1Var) {
        if (ys1Var.k() != RecyclerView.h.a.PREVENT || ys1Var.d) {
            return;
        }
        ys1Var.G(RecyclerView.h.a.ALLOW);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void G(RecyclerView.h.a aVar) {
        v11.e(aVar, "strategy");
        this.d = true;
        super.G(aVar);
    }

    public final void K(lr0 lr0Var) {
        v11.e(lr0Var, "listener");
        this.e.k(lr0Var);
    }

    protected final Object L(int i) {
        return this.e.n(i);
    }

    public final Object M(int i) {
        return this.e.t(i);
    }

    public final void N(lr0 lr0Var) {
        v11.e(lr0Var, "listener");
        this.e.u(lr0Var);
    }

    public final void O(i iVar, xs1 xs1Var) {
        v11.e(iVar, "lifecycle");
        v11.e(xs1Var, "pagingData");
        this.e.v(iVar, xs1Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int a() {
        return this.e.o();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final long i(int i) {
        return super.i(i);
    }

    public /* synthetic */ ys1(e.f fVar, z70 z70Var, z70 z70Var2, int i, sa0 sa0Var) {
        this(fVar, (i & 2) != 0 ? ae0.c() : z70Var, (i & 4) != 0 ? ae0.a() : z70Var2);
    }

    public ys1(e.f fVar, z70 z70Var, z70 z70Var2) {
        v11.e(fVar, "diffCallback");
        v11.e(z70Var, "mainDispatcher");
        v11.e(z70Var2, "workerDispatcher");
        r8 r8Var = new r8(fVar, new androidx.recyclerview.widget.b(this), z70Var, z70Var2);
        this.e = r8Var;
        super.G(RecyclerView.h.a.PREVENT);
        E(new a());
        K(new b());
        this.f = r8Var.p();
        this.g = r8Var.r();
    }
}
