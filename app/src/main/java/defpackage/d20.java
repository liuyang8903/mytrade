package defpackage;

import defpackage.z70;
import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class d20 implements z70, Serializable {
    private final z70 m;
    private final z70.b n;

    public d20(z70 z70Var, z70.b bVar) {
        v11.e(z70Var, "left");
        v11.e(bVar, "element");
        this.m = z70Var;
        this.n = bVar;
    }

    private final boolean e(z70.b bVar) {
        return v11.a(b(bVar.getKey()), bVar);
    }

    private final boolean f(d20 d20Var) {
        while (e(d20Var.n)) {
            z70 z70Var = d20Var.m;
            if (!(z70Var instanceof d20)) {
                v11.c(z70Var, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return e((z70.b) z70Var);
            }
            d20Var = (d20) z70Var;
        }
        return false;
    }

    private final int h() {
        int i = 2;
        d20 d20Var = this;
        while (true) {
            z70 z70Var = d20Var.m;
            d20Var = z70Var instanceof d20 ? (d20) z70Var : null;
            if (d20Var == null) {
                return i;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(String str, z70.b bVar) {
        v11.e(str, "acc");
        v11.e(bVar, "element");
        if (str.length() == 0) {
            return bVar.toString();
        }
        return str + ", " + bVar;
    }

    @Override // defpackage.z70
    public z70 N(z70 z70Var) {
        return z70.a.b(this, z70Var);
    }

    @Override // defpackage.z70
    public z70.b b(z70.c cVar) {
        v11.e(cVar, "key");
        d20 d20Var = this;
        while (true) {
            z70.b b = d20Var.n.b(cVar);
            if (b != null) {
                return b;
            }
            z70 z70Var = d20Var.m;
            if (!(z70Var instanceof d20)) {
                return z70Var.b(cVar);
            }
            d20Var = (d20) z70Var;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d20)) {
            return false;
        }
        d20 d20Var = (d20) obj;
        return d20Var.h() == h() && d20Var.f(this);
    }

    public int hashCode() {
        return this.m.hashCode() + this.n.hashCode();
    }

    @Override // defpackage.z70
    public Object s(Object obj, zr0 zr0Var) {
        v11.e(zr0Var, "operation");
        return zr0Var.r(this.m.s(obj, zr0Var), this.n);
    }

    public String toString() {
        return '[' + ((String) s("", new zr0() { // from class: c20
            @Override // defpackage.zr0
            public final Object r(Object obj, Object obj2) {
                String i;
                i = d20.i((String) obj, (z70.b) obj2);
                return i;
            }
        })) + ']';
    }

    @Override // defpackage.z70
    public z70 v(z70.c cVar) {
        v11.e(cVar, "key");
        if (this.n.b(cVar) != null) {
            return this.m;
        }
        z70 v = this.m.v(cVar);
        return v == this.m ? this : v == sh0.m ? this.n : new d20(v, this.n);
    }
}
