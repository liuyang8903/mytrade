package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class sc3 implements nd3, cd3 {
    protected final String m;
    protected final Map n = new HashMap();

    public sc3(String str) {
        this.m = str;
    }

    public abstract nd3 a(rl3 rl3Var, List list);

    public final String b() {
        return this.m;
    }

    @Override // defpackage.nd3
    public final Double e() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sc3)) {
            return false;
        }
        sc3 sc3Var = (sc3) obj;
        String str = this.m;
        if (str != null) {
            return str.equals(sc3Var.m);
        }
        return false;
    }

    @Override // defpackage.nd3
    public final String f() {
        return this.m;
    }

    @Override // defpackage.nd3
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        String str = this.m;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // defpackage.nd3
    public final Iterator i() {
        return xc3.b(this.n);
    }

    @Override // defpackage.nd3
    public final nd3 k(String str, rl3 rl3Var, List list) {
        return "toString".equals(str) ? new wd3(this.m) : xc3.a(this, new wd3(str), rl3Var, list);
    }

    @Override // defpackage.cd3
    public final boolean l(String str) {
        return this.n.containsKey(str);
    }

    @Override // defpackage.cd3
    public final void m(String str, nd3 nd3Var) {
        if (nd3Var == null) {
            this.n.remove(str);
        } else {
            this.n.put(str, nd3Var);
        }
    }

    @Override // defpackage.cd3
    public final nd3 o(String str) {
        return this.n.containsKey(str) ? (nd3) this.n.get(str) : nd3.e;
    }

    @Override // defpackage.nd3
    public nd3 d() {
        return this;
    }
}
