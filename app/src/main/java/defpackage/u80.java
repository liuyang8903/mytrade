package defpackage;

import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class u80 extends hc {
    private final f90 _context;
    private transient s80 intercepted;

    public u80(s80 s80Var, f90 f90Var) {
        super(s80Var);
        this._context = f90Var;
    }

    @Override // defpackage.s80
    public f90 getContext() {
        f90 f90Var = this._context;
        k61.b(f90Var);
        return f90Var;
    }

    public final s80 intercepted() {
        s80 s80Var = this.intercepted;
        if (s80Var == null) {
            v80 v80Var = (v80) getContext().c(v80.b);
            if (v80Var == null || (s80Var = v80Var.B(this)) == null) {
                s80Var = this;
            }
            this.intercepted = s80Var;
        }
        return s80Var;
    }

    @Override // defpackage.hc
    protected void releaseIntercepted() {
        s80 s80Var = this.intercepted;
        if (s80Var != null && s80Var != this) {
            f90.b c = getContext().c(v80.b);
            k61.b(c);
            ((v80) c).q(s80Var);
        }
        this.intercepted = e40.m;
    }

    public u80(s80 s80Var) {
        this(s80Var, s80Var != null ? s80Var.getContext() : null);
    }
}
