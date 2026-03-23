package defpackage;

import defpackage.qu0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class rd2 {
    public static final void a(ou0 ou0Var, qu0 qu0Var, float f) {
        v11.e(ou0Var, "<this>");
        v11.e(qu0Var, "guideline");
        if (qu0Var instanceof qu0.b) {
            ou0Var.h(f);
            return;
        }
        if (qu0Var instanceof qu0.c) {
            ou0Var.h(((qu0.c) qu0Var).a());
        } else {
            if (!(qu0Var instanceof qu0.a)) {
                throw new bo1();
            }
            if (ou0Var instanceof vk0) {
                ((vk0) ou0Var).l(((qu0.a) qu0Var).a());
            }
        }
    }

    public static /* synthetic */ void b(ou0 ou0Var, qu0 qu0Var, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.5f;
        }
        a(ou0Var, qu0Var, f);
    }
}
