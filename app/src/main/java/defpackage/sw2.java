package defpackage;

import defpackage.xw1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class sw2 implements m41 {
    public static final sw2 a = new sw2();
    private static final fc2 b = new yw1("kotlin.uuid.Uuid", xw1.i.a);

    private sw2() {
    }

    @Override // defpackage.m41, defpackage.sc2
    public fc2 a() {
        return b;
    }

    @Override // defpackage.sc2
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(ei0 ei0Var, pw2 pw2Var) {
        v11.e(ei0Var, "encoder");
        v11.e(pw2Var, "value");
        ei0Var.v(pw2Var.toString());
    }
}
