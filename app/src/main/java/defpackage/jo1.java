package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class jo1 implements m41 {
    public static final jo1 a = new jo1();
    private static final fc2 b = io1.a;

    private jo1() {
    }

    @Override // defpackage.m41, defpackage.sc2
    public fc2 a() {
        return b;
    }

    @Override // defpackage.sc2
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(ei0 ei0Var, Void r3) {
        v11.e(ei0Var, "encoder");
        v11.e(r3, "value");
        throw new rc2("'kotlin.Nothing' cannot be serialized");
    }
}
