package defpackage;

import defpackage.xw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class wk implements m41 {
    public static final wk a = new wk();
    private static final fc2 b = new yw1("kotlin.Char", xw1.c.a);

    private wk() {
    }

    @Override // defpackage.m41, defpackage.sc2
    public fc2 a() {
        return b;
    }

    @Override // defpackage.sc2
    public /* bridge */ /* synthetic */ void c(ei0 ei0Var, Object obj) {
        e(ei0Var, ((Character) obj).charValue());
    }

    public void e(ei0 ei0Var, char c) {
        v11.e(ei0Var, "encoder");
        ei0Var.l(c);
    }
}
