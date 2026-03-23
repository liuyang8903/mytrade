package defpackage;

import androidx.lifecycle.r;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class i80 extends r {
    private ye m;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends p70 {
        /* synthetic */ Object p;
        int r;

        a(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return i80.this.u(this);
        }
    }

    public i80(z70 z70Var, long j, zr0 zr0Var) {
        v11.e(z70Var, "context");
        v11.e(zr0Var, "block");
        this.m = new ye(this, zr0Var, j, m80.a(ae0.c().j0().N(z70Var).N(vj2.a((t21) z70Var.b(t21.d)))), new jr0() { // from class: h80
            @Override // defpackage.jr0
            public final Object b() {
                qu2 t;
                t = i80.t(i80.this);
                return t;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qu2 t(i80 i80Var) {
        i80Var.m = null;
        return qu2.a;
    }

    @Override // androidx.lifecycle.r, androidx.lifecycle.q
    protected void l() {
        super.l();
        ye yeVar = this.m;
        if (yeVar != null) {
            yeVar.h();
        }
    }

    @Override // androidx.lifecycle.r, androidx.lifecycle.q
    protected void m() {
        super.m();
        ye yeVar = this.m;
        if (yeVar != null) {
            yeVar.g();
        }
    }

    public final Object u(n70 n70Var) {
        a aVar;
        int i;
        if (n70Var instanceof a) {
            aVar = (a) n70Var;
            int i2 = aVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.r = i2 - Integer.MIN_VALUE;
                Object obj = aVar.p;
                w11.c();
                i = aVar.r;
                if (i == 0 && i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                return qu2.a;
            }
        }
        aVar = new a(n70Var);
        Object obj2 = aVar.p;
        w11.c();
        i = aVar.r;
        if (i == 0) {
        }
        g52.b(obj2);
        return qu2.a;
    }
}
