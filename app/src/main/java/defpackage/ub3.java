package defpackage;

import androidx.lifecycle.f0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ub3 {
    public static final lb3 a(f0.c cVar, w81 w81Var, la0 la0Var) {
        k61.e(cVar, "factory");
        k61.e(w81Var, "modelClass");
        k61.e(la0Var, "extras");
        try {
            try {
                return cVar.c(w81Var, la0Var);
            } catch (AbstractMethodError unused) {
                return cVar.b(t81.a(w81Var), la0Var);
            }
        } catch (AbstractMethodError unused2) {
            return cVar.a(t81.a(w81Var));
        }
    }
}
