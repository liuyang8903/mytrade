package defpackage;

import androidx.lifecycle.r;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class s90 extends r {
    private gf m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        /* synthetic */ Object m;
        int o;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= Integer.MIN_VALUE;
            return s90.this.u(this);
        }
    }

    public s90(f90 f90Var, long j, bw0 bw0Var) {
        k61.e(f90Var, "context");
        k61.e(bw0Var, "block");
        this.m = new gf(this, bw0Var, j, x90.a(dg0.c().s0().U(f90Var).U(uv2.a((p71) f90Var.c(p71.d)))), new lv0() { // from class: r90
            @Override // defpackage.lv0
            public final Object invoke() {
                b83 t;
                t = s90.t(s90.this);
                return t;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 t(s90 s90Var) {
        s90Var.m = null;
        return b83.a;
    }

    @Override // androidx.lifecycle.r, androidx.lifecycle.q
    protected void l() {
        super.l();
        gf gfVar = this.m;
        if (gfVar != null) {
            gfVar.h();
        }
    }

    @Override // androidx.lifecycle.r, androidx.lifecycle.q
    protected void m() {
        super.m();
        gf gfVar = this.m;
        if (gfVar != null) {
            gfVar.g();
        }
    }

    public final Object u(s80 s80Var) {
        a aVar;
        int i;
        if (s80Var instanceof a) {
            aVar = (a) s80Var;
            int i2 = aVar.o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.o = i2 - Integer.MIN_VALUE;
                Object obj = aVar.m;
                l61.e();
                i = aVar.o;
                if (i == 0 && i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                return b83.a;
            }
        }
        aVar = new a(s80Var);
        Object obj2 = aVar.m;
        l61.e();
        i = aVar.o;
        if (i == 0) {
        }
        bf2.b(obj2);
        return b83.a;
    }
}
