package defpackage;

import defpackage.z70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class s72 extends p70 implements wn0, o80 {
    public final wn0 p;
    public final z70 q;
    public final int r;
    private z70 s;
    private n70 t;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements zr0 {
        public static final a n = new a();

        a() {
            super(2);
        }

        public final Integer a(int i, z70.b bVar) {
            return Integer.valueOf(i + 1);
        }

        @Override // defpackage.zr0
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (z70.b) obj2);
        }
    }

    public s72(wn0 wn0Var, z70 z70Var) {
        super(zn1.m, sh0.m);
        this.p = wn0Var;
        this.q = z70Var;
        this.r = ((Number) z70Var.s(0, a.n)).intValue();
    }

    private final void B(z70 z70Var, z70 z70Var2, Object obj) {
        if (z70Var2 instanceof ef0) {
            D((ef0) z70Var2, obj);
        }
        u72.a(this, z70Var);
    }

    private final Object C(n70 n70Var, Object obj) {
        bs0 bs0Var;
        z70 e = n70Var.e();
        c31.f(e);
        z70 z70Var = this.s;
        if (z70Var != e) {
            B(e, z70Var, obj);
            this.s = e;
        }
        this.t = n70Var;
        bs0Var = t72.a;
        wn0 wn0Var = this.p;
        v11.c(wn0Var, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        v11.c(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object f = bs0Var.f(wn0Var, obj, this);
        if (!v11.a(f, w11.c())) {
            this.t = null;
        }
        return f;
    }

    private final void D(ef0 ef0Var, Object obj) {
        throw new IllegalStateException(yi2.j("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ef0Var.m + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // defpackage.wn0
    public Object a(Object obj, n70 n70Var) {
        try {
            Object C = C(n70Var, obj);
            if (C == w11.c()) {
                la0.c(n70Var);
            }
            return C == w11.c() ? C : qu2.a;
        } catch (Throwable th) {
            this.s = new ef0(th, n70Var.e());
            throw th;
        }
    }

    @Override // defpackage.p70, defpackage.n70
    public z70 e() {
        z70 z70Var = this.s;
        return z70Var == null ? sh0.m : z70Var;
    }

    @Override // defpackage.cc, defpackage.o80
    public o80 h() {
        n70 n70Var = this.t;
        if (n70Var instanceof o80) {
            return (o80) n70Var;
        }
        return null;
    }

    @Override // defpackage.cc
    public StackTraceElement v() {
        return null;
    }

    @Override // defpackage.cc
    public Object x(Object obj) {
        Throwable b = b52.b(obj);
        if (b != null) {
            this.s = new ef0(b, e());
        }
        n70 n70Var = this.t;
        if (n70Var != null) {
            n70Var.i(obj);
        }
        return w11.c();
    }

    @Override // defpackage.p70, defpackage.cc
    public void y() {
        super.y();
    }
}
