package defpackage;

import defpackage.vy0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class to2 {
    public static final void a(ty0 ty0Var, vy0 vy0Var, float f) {
        k61.e(ty0Var, "<this>");
        k61.e(vy0Var, "guideline");
        if (vy0Var instanceof vy0.b) {
            ty0Var.h(f);
            return;
        }
        if (vy0Var instanceof vy0.c) {
            ty0Var.h(((vy0.c) vy0Var).a());
        } else {
            if (!(vy0Var instanceof vy0.a)) {
                throw new yv1();
            }
            if (ty0Var instanceof jn0) {
                ((jn0) ty0Var).l(((vy0.a) vy0Var).a());
            }
        }
    }

    public static /* synthetic */ void b(ty0 ty0Var, vy0 vy0Var, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.5f;
        }
        a(ty0Var, vy0Var, f);
    }
}
