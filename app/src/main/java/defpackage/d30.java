package defpackage;

import defpackage.f90;
import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class d30 implements f90, Serializable {
    private final f90 m;
    private final f90.b n;

    public d30(f90 f90Var, f90.b bVar) {
        k61.e(f90Var, "left");
        k61.e(bVar, "element");
        this.m = f90Var;
        this.n = bVar;
    }

    private final boolean d(f90.b bVar) {
        return k61.a(c(bVar.getKey()), bVar);
    }

    private final boolean f(d30 d30Var) {
        while (d(d30Var.n)) {
            f90 f90Var = d30Var.m;
            if (!(f90Var instanceof d30)) {
                k61.c(f90Var, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return d((f90.b) f90Var);
            }
            d30Var = (d30) f90Var;
        }
        return false;
    }

    private final int g() {
        int i = 2;
        d30 d30Var = this;
        while (true) {
            f90 f90Var = d30Var.m;
            d30Var = f90Var instanceof d30 ? (d30) f90Var : null;
            if (d30Var == null) {
                return i;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(String str, f90.b bVar) {
        k61.e(str, "acc");
        k61.e(bVar, "element");
        if (str.length() == 0) {
            return bVar.toString();
        }
        return str + ", " + bVar;
    }

    @Override // defpackage.f90
    public f90 A(f90.c cVar) {
        k61.e(cVar, "key");
        if (this.n.c(cVar) != null) {
            return this.m;
        }
        f90 A = this.m.A(cVar);
        return A == this.m ? this : A == fk0.m ? this.n : new d30(A, this.n);
    }

    @Override // defpackage.f90
    public /* bridge */ f90 U(f90 f90Var) {
        return f90.a.b(this, f90Var);
    }

    @Override // defpackage.f90
    public f90.b c(f90.c cVar) {
        k61.e(cVar, "key");
        d30 d30Var = this;
        while (true) {
            f90.b c = d30Var.n.c(cVar);
            if (c != null) {
                return c;
            }
            f90 f90Var = d30Var.m;
            if (!(f90Var instanceof d30)) {
                return f90Var.c(cVar);
            }
            d30Var = (d30) f90Var;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d30)) {
            return false;
        }
        d30 d30Var = (d30) obj;
        return d30Var.g() == g() && d30Var.f(this);
    }

    public int hashCode() {
        return this.m.hashCode() + this.n.hashCode();
    }

    public String toString() {
        return '[' + ((String) x("", new bw0() { // from class: c30
            @Override // defpackage.bw0
            public final Object invoke(Object obj, Object obj2) {
                String h;
                h = d30.h((String) obj, (f90.b) obj2);
                return h;
            }
        })) + ']';
    }

    @Override // defpackage.f90
    public Object x(Object obj, bw0 bw0Var) {
        k61.e(bw0Var, "operation");
        return bw0Var.invoke(this.m.x(obj, bw0Var), this.n);
    }
}
