package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ws3 implements rt3, gt3 {
    protected final String m;
    protected final Map n = new HashMap();

    public ws3(String str) {
        this.m = str;
    }

    @Override // defpackage.gt3
    public final boolean a(String str) {
        return this.n.containsKey(str);
    }

    public abstract rt3 b(v14 v14Var, List list);

    public final String c() {
        return this.m;
    }

    @Override // defpackage.rt3
    public final Double e() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ws3)) {
            return false;
        }
        ws3 ws3Var = (ws3) obj;
        String str = this.m;
        if (str != null) {
            return str.equals(ws3Var.m);
        }
        return false;
    }

    @Override // defpackage.rt3
    public final String f() {
        return this.m;
    }

    @Override // defpackage.rt3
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

    @Override // defpackage.rt3
    public final Iterator i() {
        return bt3.b(this.n);
    }

    @Override // defpackage.rt3
    public final rt3 k(String str, v14 v14Var, List list) {
        return "toString".equals(str) ? new au3(this.m) : bt3.a(this, new au3(str), v14Var, list);
    }

    @Override // defpackage.gt3
    public final void m(String str, rt3 rt3Var) {
        if (rt3Var == null) {
            this.n.remove(str);
        } else {
            this.n.put(str, rt3Var);
        }
    }

    @Override // defpackage.gt3
    public final rt3 n(String str) {
        return this.n.containsKey(str) ? (rt3) this.n.get(str) : rt3.e;
    }

    @Override // defpackage.rt3
    public rt3 d() {
        return this;
    }
}
