package defpackage;

import androidx.lifecycle.f0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class by2 {
    private final fy2 a;
    private final f0.c b;
    private final z80 c;
    private final il2 d;

    public by2(fy2 fy2Var, f0.c cVar, z80 z80Var) {
        v11.e(fy2Var, "store");
        v11.e(cVar, "factory");
        v11.e(z80Var, "defaultExtras");
        this.a = fy2Var;
        this.b = cVar;
        this.c = z80Var;
        this.d = new il2();
    }

    public static /* synthetic */ tx2 e(by2 by2Var, c41 c41Var, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = dy2.a.e(c41Var);
        }
        return by2Var.d(c41Var, str);
    }

    public final tx2 d(c41 c41Var, String str) {
        tx2 b;
        v11.e(c41Var, "modelClass");
        v11.e(str, "key");
        synchronized (this.d) {
            try {
                b = this.a.b(str);
                if (c41Var.c(b)) {
                    if (this.b instanceof f0.e) {
                        f0.e eVar = (f0.e) this.b;
                        v11.b(b);
                        eVar.d(b);
                    }
                    v11.c(b, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                } else {
                    fi1 fi1Var = new fi1(this.c);
                    fi1Var.c(f0.c, str);
                    b = cy2.a(this.b, c41Var, fi1Var);
                    this.a.d(str, b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }
}
