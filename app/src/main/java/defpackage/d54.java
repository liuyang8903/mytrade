package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class d54 implements Serializable, c54 {
    final c54 m;
    volatile transient boolean n;
    transient Object o;

    d54(c54 c54Var) {
        c54Var.getClass();
        this.m = c54Var;
    }

    @Override // defpackage.c54
    public final Object a() {
        if (!this.n) {
            synchronized (this) {
                try {
                    if (!this.n) {
                        Object a = this.m.a();
                        this.o = a;
                        this.n = true;
                        return a;
                    }
                } finally {
                }
            }
        }
        return this.o;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Suppliers.memoize(");
        if (this.n) {
            obj = "<supplier that returned " + this.o + ">";
        } else {
            obj = this.m;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
