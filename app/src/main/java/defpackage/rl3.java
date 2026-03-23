package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class rl3 {
    public final rl3 a;
    final ge3 b;
    final Map c = new HashMap();
    final Map d = new HashMap();

    public rl3(rl3 rl3Var, ge3 ge3Var) {
        this.a = rl3Var;
        this.b = ge3Var;
    }

    public final rl3 a() {
        return new rl3(this, this.b);
    }

    public final nd3 b(nd3 nd3Var) {
        return this.b.a(this, nd3Var);
    }

    public final nd3 c(bc3 bc3Var) {
        nd3 nd3Var = nd3.e;
        Iterator u = bc3Var.u();
        while (u.hasNext()) {
            nd3Var = this.b.a(this, bc3Var.s(((Integer) u.next()).intValue()));
            if (nd3Var instanceof jc3) {
                break;
            }
        }
        return nd3Var;
    }

    public final nd3 d(String str) {
        if (this.c.containsKey(str)) {
            return (nd3) this.c.get(str);
        }
        rl3 rl3Var = this.a;
        if (rl3Var != null) {
            return rl3Var.d(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }

    public final void e(String str, nd3 nd3Var) {
        if (this.d.containsKey(str)) {
            return;
        }
        if (nd3Var == null) {
            this.c.remove(str);
        } else {
            this.c.put(str, nd3Var);
        }
    }

    public final void f(String str, nd3 nd3Var) {
        e(str, nd3Var);
        this.d.put(str, Boolean.TRUE);
    }

    public final void g(String str, nd3 nd3Var) {
        rl3 rl3Var;
        if (!this.c.containsKey(str) && (rl3Var = this.a) != null && rl3Var.h(str)) {
            this.a.g(str, nd3Var);
        } else {
            if (this.d.containsKey(str)) {
                return;
            }
            if (nd3Var == null) {
                this.c.remove(str);
            } else {
                this.c.put(str, nd3Var);
            }
        }
    }

    public final boolean h(String str) {
        if (this.c.containsKey(str)) {
            return true;
        }
        rl3 rl3Var = this.a;
        if (rl3Var != null) {
            return rl3Var.h(str);
        }
        return false;
    }
}
