package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class jt3 implements rt3, gt3 {
    final Map m = new HashMap();

    @Override // defpackage.gt3
    public final boolean a(String str) {
        return this.m.containsKey(str);
    }

    public final List b() {
        return new ArrayList(this.m.keySet());
    }

    @Override // defpackage.rt3
    public final rt3 d() {
        jt3 jt3Var = new jt3();
        for (Map.Entry entry : this.m.entrySet()) {
            if (entry.getValue() instanceof gt3) {
                jt3Var.m.put((String) entry.getKey(), (rt3) entry.getValue());
            } else {
                jt3Var.m.put((String) entry.getKey(), ((rt3) entry.getValue()).d());
            }
        }
        return jt3Var;
    }

    @Override // defpackage.rt3
    public final Double e() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jt3) {
            return this.m.equals(((jt3) obj).m);
        }
        return false;
    }

    @Override // defpackage.rt3
    public final String f() {
        return "[object Object]";
    }

    @Override // defpackage.rt3
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        return this.m.hashCode();
    }

    @Override // defpackage.rt3
    public final Iterator i() {
        return bt3.b(this.m);
    }

    @Override // defpackage.rt3
    public rt3 k(String str, v14 v14Var, List list) {
        return "toString".equals(str) ? new au3(toString()) : bt3.a(this, new au3(str), v14Var, list);
    }

    @Override // defpackage.gt3
    public final void m(String str, rt3 rt3Var) {
        if (rt3Var == null) {
            this.m.remove(str);
        } else {
            this.m.put(str, rt3Var);
        }
    }

    @Override // defpackage.gt3
    public final rt3 n(String str) {
        return this.m.containsKey(str) ? (rt3) this.m.get(str) : rt3.e;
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
