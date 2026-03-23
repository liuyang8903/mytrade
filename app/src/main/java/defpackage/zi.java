package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class zi {
    public static final void a(wi wiVar, ke0 ke0Var) {
        wiVar.k(new le0(ke0Var));
    }

    public static final xi b(n70 n70Var) {
        if (!(n70Var instanceof ud0)) {
            return new xi(n70Var, 1);
        }
        xi m = ((ud0) n70Var).m();
        if (m != null) {
            if (!m.N()) {
                m = null;
            }
            if (m != null) {
                return m;
            }
        }
        return new xi(n70Var, 2);
    }
}
