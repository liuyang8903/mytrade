package defpackage;

import defpackage.b13;
import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h13 implements b13 {
    private final Object m;
    private final ThreadLocal n;
    private final f90.c o;

    public h13(Object obj, ThreadLocal threadLocal) {
        this.m = obj;
        this.n = threadLocal;
        this.o = new j13(threadLocal);
    }

    @Override // defpackage.f90
    public f90 A(f90.c cVar) {
        return k61.a(getKey(), cVar) ? fk0.m : this;
    }

    @Override // defpackage.f90
    public f90 U(f90 f90Var) {
        return b13.a.b(this, f90Var);
    }

    @Override // defpackage.b13
    public void b0(f90 f90Var, Object obj) {
        this.n.set(obj);
    }

    @Override // f90.b, defpackage.f90
    public f90.b c(f90.c cVar) {
        if (!k61.a(getKey(), cVar)) {
            return null;
        }
        k61.c(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    @Override // f90.b
    public f90.c getKey() {
        return this.o;
    }

    @Override // defpackage.b13
    public Object i0(f90 f90Var) {
        Object obj = this.n.get();
        this.n.set(this.m);
        return obj;
    }

    public String toString() {
        return "ThreadLocal(value=" + this.m + ", threadLocal = " + this.n + ')';
    }

    @Override // defpackage.f90
    public Object x(Object obj, bw0 bw0Var) {
        return b13.a.a(this, obj, bw0Var);
    }
}
