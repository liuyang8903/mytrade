package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class fd3 implements nd3, cd3 {
    final Map m = new HashMap();

    public final List a() {
        return new ArrayList(this.m.keySet());
    }

    @Override // defpackage.nd3
    public final nd3 d() {
        fd3 fd3Var = new fd3();
        for (Map.Entry entry : this.m.entrySet()) {
            if (entry.getValue() instanceof cd3) {
                fd3Var.m.put((String) entry.getKey(), (nd3) entry.getValue());
            } else {
                fd3Var.m.put((String) entry.getKey(), ((nd3) entry.getValue()).d());
            }
        }
        return fd3Var;
    }

    @Override // defpackage.nd3
    public final Double e() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fd3) {
            return this.m.equals(((fd3) obj).m);
        }
        return false;
    }

    @Override // defpackage.nd3
    public final String f() {
        return "[object Object]";
    }

    @Override // defpackage.nd3
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        return this.m.hashCode();
    }

    @Override // defpackage.nd3
    public final Iterator i() {
        return xc3.b(this.m);
    }

    @Override // defpackage.nd3
    public nd3 k(String str, rl3 rl3Var, List list) {
        return "toString".equals(str) ? new wd3(toString()) : xc3.a(this, new wd3(str), rl3Var, list);
    }

    @Override // defpackage.cd3
    public final boolean l(String str) {
        return this.m.containsKey(str);
    }

    @Override // defpackage.cd3
    public final void m(String str, nd3 nd3Var) {
        if (nd3Var == null) {
            this.m.remove(str);
        } else {
            this.m.put(str, nd3Var);
        }
    }

    @Override // defpackage.cd3
    public final nd3 o(String str) {
        return this.m.containsKey(str) ? (nd3) this.m.get(str) : nd3.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        if (!this.m.isEmpty()) {
            for (String str : this.m.keySet()) {
                sb.append(String.format("%s: %s,", str, this.m.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
