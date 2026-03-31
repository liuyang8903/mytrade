package defpackage;

import defpackage.f90;
import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fk0 implements f90, Serializable {
    public static final fk0 m = new fk0();

    private fk0() {
    }

    @Override // defpackage.f90
    public f90 A(f90.c cVar) {
        k61.e(cVar, "key");
        return this;
    }

    @Override // defpackage.f90
    public f90 U(f90 f90Var) {
        k61.e(f90Var, "context");
        return f90Var;
    }

    @Override // defpackage.f90
    public f90.b c(f90.c cVar) {
        k61.e(cVar, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // defpackage.f90
    public Object x(Object obj, bw0 bw0Var) {
        k61.e(bw0Var, "operation");
        return obj;
    }
}
