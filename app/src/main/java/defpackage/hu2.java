package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class hu2 extends s92 {
    private final ThreadLocal q;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public hu2(defpackage.z70 r3, defpackage.n70 r4) {
        /*
            r2 = this;
            ju2 r0 = defpackage.ju2.m
            z70$b r1 = r3.b(r0)
            if (r1 != 0) goto Ld
            z70 r0 = r3.N(r0)
            goto Le
        Ld:
            r0 = r3
        Le:
            r2.<init>(r0, r4)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.q = r0
            z70 r4 = r4.e()
            q70$b r0 = defpackage.q70.b
            z70$b r4 = r4.b(r0)
            boolean r4 = r4 instanceof defpackage.c80
            if (r4 != 0) goto L31
            r4 = 0
            java.lang.Object r4 = defpackage.ap2.c(r3, r4)
            defpackage.ap2.a(r3, r4)
            r2.Y0(r3, r4)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu2.<init>(z70, n70):void");
    }

    @Override // defpackage.s92, defpackage.g
    protected void T0(Object obj) {
        if (this.threadLocalIsSet) {
            it1 it1Var = (it1) this.q.get();
            if (it1Var != null) {
                ap2.a((z70) it1Var.a(), it1Var.b());
            }
            this.q.remove();
        }
        Object a = j30.a(obj, this.p);
        n70 n70Var = this.p;
        z70 e = n70Var.e();
        Object c = ap2.c(e, null);
        hu2 g = c != ap2.a ? a80.g(n70Var, e, c) : null;
        try {
            this.p.i(a);
            qu2 qu2Var = qu2.a;
            if (g == null || g.X0()) {
                ap2.a(e, c);
            }
        } catch (Throwable th) {
            if (g == null || g.X0()) {
                ap2.a(e, c);
            }
            throw th;
        }
    }

    public final boolean X0() {
        boolean z = this.threadLocalIsSet && this.q.get() == null;
        this.q.remove();
        return !z;
    }

    public final void Y0(z70 z70Var, Object obj) {
        this.threadLocalIsSet = true;
        this.q.set(ms2.a(z70Var, obj));
    }
}
