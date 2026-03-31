package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class r73 extends ok2 {
    private final ThreadLocal q;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public r73(defpackage.f90 r3, defpackage.s80 r4) {
        /*
            r2 = this;
            t73 r0 = defpackage.t73.m
            f90$b r1 = r3.c(r0)
            if (r1 != 0) goto Ld
            f90 r0 = r3.U(r0)
            goto Le
        Ld:
            r0 = r3
        Le:
            r2.<init>(r0, r4)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.q = r0
            f90 r4 = r4.getContext()
            v80$b r0 = defpackage.v80.b
            f90$b r4 = r4.c(r0)
            boolean r4 = r4 instanceof defpackage.m90
            if (r4 != 0) goto L31
            r4 = 0
            java.lang.Object r4 = defpackage.g13.i(r3, r4)
            defpackage.g13.f(r3, r4)
            r2.a1(r3, r4)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r73.<init>(f90, s80):void");
    }

    @Override // defpackage.ok2, defpackage.g
    protected void V0(Object obj) {
        if (this.threadLocalIsSet) {
            i12 i12Var = (i12) this.q.get();
            if (i12Var != null) {
                g13.f((f90) i12Var.a(), i12Var.b());
            }
            this.q.remove();
        }
        Object a = h40.a(obj, this.p);
        s80 s80Var = this.p;
        f90 context = s80Var.getContext();
        Object i = g13.i(context, null);
        r73 m = i != g13.a ? j90.m(s80Var, context, i) : null;
        try {
            this.p.resumeWith(a);
            b83 b83Var = b83.a;
            if (m == null || m.Z0()) {
                g13.f(context, i);
            }
        } catch (Throwable th) {
            if (m == null || m.Z0()) {
                g13.f(context, i);
            }
            throw th;
        }
    }

    public final boolean Z0() {
        boolean z = this.threadLocalIsSet && this.q.get() == null;
        this.q.remove();
        return !z;
    }

    public final void a1(f90 f90Var, Object obj) {
        this.threadLocalIsSet = true;
        this.q.set(f53.a(f90Var, obj));
    }
}
