package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class d30 {
    public final Object a;
    public final oi b;
    public final lr0 c;
    public final Object d;
    public final Throwable e;

    public d30(Object obj, oi oiVar, lr0 lr0Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = oiVar;
        this.c = lr0Var;
        this.d = obj2;
        this.e = th;
    }

    public static /* synthetic */ d30 b(d30 d30Var, Object obj, oi oiVar, lr0 lr0Var, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = d30Var.a;
        }
        if ((i & 2) != 0) {
            oiVar = d30Var.b;
        }
        if ((i & 4) != 0) {
            lr0Var = d30Var.c;
        }
        if ((i & 8) != 0) {
            obj2 = d30Var.d;
        }
        if ((i & 16) != 0) {
            th = d30Var.e;
        }
        Throwable th2 = th;
        lr0 lr0Var2 = lr0Var;
        return d30Var.a(obj, oiVar, lr0Var2, obj2, th2);
    }

    public final d30 a(Object obj, oi oiVar, lr0 lr0Var, Object obj2, Throwable th) {
        return new d30(obj, oiVar, lr0Var, obj2, th);
    }

    public final boolean c() {
        return this.e != null;
    }

    public final void d(xi xiVar, Throwable th) {
        oi oiVar = this.b;
        if (oiVar != null) {
            xiVar.m(oiVar, th);
        }
        lr0 lr0Var = this.c;
        if (lr0Var != null) {
            xiVar.n(lr0Var, th);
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
        return v11.a(this.a, d30Var.a) && v11.a(this.b, d30Var.b) && v11.a(this.c, d30Var.c) && v11.a(this.d, d30Var.d) && v11.a(this.e, d30Var.e);
    }

    public int hashCode() {
        Object obj = this.a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        oi oiVar = this.b;
        int hashCode2 = (hashCode + (oiVar == null ? 0 : oiVar.hashCode())) * 31;
        lr0 lr0Var = this.c;
        int hashCode3 = (hashCode2 + (lr0Var == null ? 0 : lr0Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ d30(Object obj, oi oiVar, lr0 lr0Var, Object obj2, Throwable th, int i, sa0 sa0Var) {
        this(obj, (i & 2) != 0 ? null : oiVar, (i & 4) != 0 ? null : lr0Var, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }
}
