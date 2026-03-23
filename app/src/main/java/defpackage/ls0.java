package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ls0 extends fi implements ks0, e41 {
    private final int t;
    private final int u;

    public ls0(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.t = i;
        this.u = i2 >> 1;
    }

    @Override // defpackage.ks0
    public int c() {
        return this.t;
    }

    @Override // defpackage.fi
    protected b41 d() {
        return s32.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ls0) {
            ls0 ls0Var = (ls0) obj;
            return h().equals(ls0Var.h()) && j().equals(ls0Var.j()) && this.u == ls0Var.u && this.t == ls0Var.t && v11.a(e(), ls0Var.e()) && v11.a(i(), ls0Var.i());
        }
        if (obj instanceof e41) {
            return obj.equals(a());
        }
        return false;
    }

    public int hashCode() {
        return (((i() == null ? 0 : i().hashCode() * 31) + h().hashCode()) * 31) + j().hashCode();
    }

    public String toString() {
        b41 a = a();
        if (a != this) {
            return a.toString();
        }
        if ("<init>".equals(h())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + h() + " (Kotlin reflection is not available)";
    }
}
