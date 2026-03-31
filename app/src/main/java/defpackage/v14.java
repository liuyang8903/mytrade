package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class v14 {
    public final v14 a;
    final ku3 b;
    final Map c = new HashMap();
    final Map d = new HashMap();

    public v14(v14 v14Var, ku3 ku3Var) {
        this.a = v14Var;
        this.b = ku3Var;
    }

    public final v14 a() {
        return new v14(this, this.b);
    }

    public final rt3 b(rt3 rt3Var) {
        return this.b.a(this, rt3Var);
    }

    public final rt3 c(fs3 fs3Var) {
        rt3 rt3Var = rt3.e;
        Iterator t = fs3Var.t();
        while (t.hasNext()) {
            rt3Var = this.b.a(this, fs3Var.r(((Integer) t.next()).intValue()));
            if (rt3Var instanceof ns3) {
                break;
            }
        }
        return rt3Var;
    }

    public final rt3 d(String str) {
        if (this.c.containsKey(str)) {
            return (rt3) this.c.get(str);
        }
        v14 v14Var = this.a;
        if (v14Var != null) {
            return v14Var.d(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }

    public final void e(String str, rt3 rt3Var) {
        if (this.d.containsKey(str)) {
            return;
        }
        if (rt3Var == null) {
            this.c.remove(str);
        } else {
            this.c.put(str, rt3Var);
        }
    }

    public final void f(String str, rt3 rt3Var) {
        e(str, rt3Var);
        this.d.put(str, Boolean.TRUE);
    }

    public final void g(String str, rt3 rt3Var) {
        v14 v14Var;
        if (!this.c.containsKey(str) && (v14Var = this.a) != null && v14Var.h(str)) {
            this.a.g(str, rt3Var);
        } else {
            if (this.d.containsKey(str)) {
                return;
            }
            if (rt3Var == null) {
                this.c.remove(str);
            } else {
                this.c.put(str, rt3Var);
            }
        }
    }

    public final boolean h(String str) {
        if (this.c.containsKey(str)) {
            return true;
        }
        v14 v14Var = this.a;
        if (v14Var != null) {
            return v14Var.h(str);
        }
        return false;
    }
}
