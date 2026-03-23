package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class si0 extends ze2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si0(t52 t52Var) {
        super(t52Var);
        v11.e(t52Var, "database");
    }

    protected abstract void i(lk2 lk2Var, Object obj);

    public final void j(Object obj) {
        lk2 b = b();
        try {
            i(b, obj);
            b.f0();
        } finally {
            h(b);
        }
    }
}
