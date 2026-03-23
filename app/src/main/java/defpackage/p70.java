package defpackage;

import defpackage.z70;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class p70 extends cc {
    private final z70 n;
    private transient n70 o;

    public p70(n70 n70Var, z70 z70Var) {
        super(n70Var);
        this.n = z70Var;
    }

    @Override // defpackage.n70
    public z70 e() {
        z70 z70Var = this.n;
        v11.b(z70Var);
        return z70Var;
    }

    @Override // defpackage.cc
    protected void y() {
        n70 n70Var = this.o;
        if (n70Var != null && n70Var != this) {
            z70.b b = e().b(q70.b);
            v11.b(b);
            ((q70) b).j(n70Var);
        }
        this.o = e30.m;
    }

    public final n70 z() {
        n70 n70Var = this.o;
        if (n70Var == null) {
            q70 q70Var = (q70) e().b(q70.b);
            if (q70Var == null || (n70Var = q70Var.I(this)) == null) {
                n70Var = this;
            }
            this.o = n70Var;
        }
        return n70Var;
    }

    public p70(n70 n70Var) {
        this(n70Var, n70Var != null ? n70Var.e() : null);
    }
}
