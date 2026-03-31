package defpackage;

import androidx.lifecycle.f0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class tb3 {
    private final xb3 a;
    private final f0.c b;
    private final la0 c;
    private final kx2 d;

    public tb3(xb3 xb3Var, f0.c cVar, la0 la0Var) {
        k61.e(xb3Var, "store");
        k61.e(cVar, "factory");
        k61.e(la0Var, "defaultExtras");
        this.a = xb3Var;
        this.b = cVar;
        this.c = la0Var;
        this.d = new kx2();
    }

    public static /* synthetic */ lb3 e(tb3 tb3Var, w81 w81Var, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = vb3.a.e(w81Var);
        }
        return tb3Var.d(w81Var, str);
    }

    public final lb3 d(w81 w81Var, String str) {
        lb3 b;
        k61.e(w81Var, "modelClass");
        k61.e(str, "key");
        synchronized (this.d) {
            try {
                b = this.a.b(str);
                if (w81Var.c(b)) {
                    if (this.b instanceof f0.e) {
                        f0.e eVar = (f0.e) this.b;
                        k61.b(b);
                        eVar.d(b);
                    }
                    k61.c(b, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                } else {
                    do1 do1Var = new do1(this.c);
                    do1Var.c(f0.c, str);
                    b = ub3.a(this.b, w81Var, do1Var);
                    this.a.d(str, b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }
}
