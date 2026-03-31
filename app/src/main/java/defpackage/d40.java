package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class d40 {
    public final Object a;
    public final ej b;
    public final dw0 c;
    public final Object d;
    public final Throwable e;

    public d40(Object obj, ej ejVar, dw0 dw0Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = ejVar;
        this.c = dw0Var;
        this.d = obj2;
        this.e = th;
    }

    public static /* synthetic */ d40 b(d40 d40Var, Object obj, ej ejVar, dw0 dw0Var, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = d40Var.a;
        }
        if ((i & 2) != 0) {
            ejVar = d40Var.b;
        }
        if ((i & 4) != 0) {
            dw0Var = d40Var.c;
        }
        if ((i & 8) != 0) {
            obj2 = d40Var.d;
        }
        if ((i & 16) != 0) {
            th = d40Var.e;
        }
        Throwable th2 = th;
        dw0 dw0Var2 = dw0Var;
        return d40Var.a(obj, ejVar, dw0Var2, obj2, th2);
    }

    public final d40 a(Object obj, ej ejVar, dw0 dw0Var, Object obj2, Throwable th) {
        return new d40(obj, ejVar, dw0Var, obj2, th);
    }

    public final boolean c() {
        return this.e != null;
    }

    public final void d(oj ojVar, Throwable th) {
        ej ejVar = this.b;
        if (ejVar != null) {
            ojVar.m(ejVar, th);
        }
        dw0 dw0Var = this.c;
        if (dw0Var != null) {
            ojVar.o(dw0Var, th, this.a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d40)) {
            return false;
        }
        d40 d40Var = (d40) obj;
        return k61.a(this.a, d40Var.a) && k61.a(this.b, d40Var.b) && k61.a(this.c, d40Var.c) && k61.a(this.d, d40Var.d) && k61.a(this.e, d40Var.e);
    }

    public int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        ej ejVar = this.b;
        int hashCode2 = (hashCode + (ejVar == null ? 0 : ejVar.hashCode())) * 31;
        dw0 dw0Var = this.c;
        int hashCode3 = (hashCode2 + (dw0Var == null ? 0 : dw0Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ d40(Object obj, ej ejVar, dw0 dw0Var, Object obj2, Throwable th, int i, qc0 qc0Var) {
        this(obj, (i & 2) != 0 ? null : ejVar, (i & 4) != 0 ? null : dw0Var, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }
}
