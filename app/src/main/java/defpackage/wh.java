package defpackage;

import defpackage.xw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class wh implements m41 {
    public static final wh a = new wh();
    private static final fc2 b = new yw1("kotlin.Byte", xw1.b.a);

    private wh() {
    }

    @Override // defpackage.m41, defpackage.sc2
    public fc2 a() {
        return b;
    }

    @Override // defpackage.sc2
    public /* bridge */ /* synthetic */ void c(ei0 ei0Var, Object obj) {
        e(ei0Var, ((Number) obj).byteValue());
    }

    public void e(ei0 ei0Var, byte b2) {
        v11.e(ei0Var, "encoder");
        ei0Var.e(b2);
    }
}
