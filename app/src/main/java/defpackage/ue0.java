package defpackage;

import defpackage.xw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ue0 implements m41 {
    public static final ue0 a = new ue0();
    private static final fc2 b = new yw1("kotlin.Double", xw1.d.a);

    private ue0() {
    }

    @Override // defpackage.m41, defpackage.sc2
    public fc2 a() {
        return b;
    }

    @Override // defpackage.sc2
    public /* bridge */ /* synthetic */ void c(ei0 ei0Var, Object obj) {
        e(ei0Var, ((Number) obj).doubleValue());
    }

    public void e(ei0 ei0Var, double d) {
        v11.e(ei0Var, "encoder");
        ei0Var.a(d);
    }
}
