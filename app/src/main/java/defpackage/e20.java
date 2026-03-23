package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e20 {
    private final v71 a;
    private final v71 b;
    private final v71 c;
    private final x71 d;
    private final x71 e;
    private final boolean f;
    private final boolean g;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        if ((r6 != null ? r6.g() : false) != false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e20(defpackage.v71 r2, defpackage.v71 r3, defpackage.v71 r4, defpackage.x71 r5, defpackage.x71 r6) {
        /*
            r1 = this;
            java.lang.String r0 = "refresh"
            defpackage.v11.e(r2, r0)
            java.lang.String r0 = "prepend"
            defpackage.v11.e(r3, r0)
            java.lang.String r0 = "append"
            defpackage.v11.e(r4, r0)
            java.lang.String r0 = "source"
            defpackage.v11.e(r5, r0)
            r1.<init>()
            r1.a = r2
            r1.b = r3
            r1.c = r4
            r1.d = r5
            r1.e = r6
            boolean r2 = r5.h()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L35
            if (r6 == 0) goto L30
            boolean r2 = r6.h()
            goto L31
        L30:
            r2 = 1
        L31:
            if (r2 == 0) goto L35
            r2 = 1
            goto L36
        L35:
            r2 = 0
        L36:
            r1.f = r2
            boolean r2 = r5.g()
            if (r2 != 0) goto L48
            if (r6 == 0) goto L45
            boolean r2 = r6.g()
            goto L46
        L45:
            r2 = 0
        L46:
            if (r2 == 0) goto L49
        L48:
            r3 = 1
        L49:
            r1.g = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e20.<init>(v71, v71, v71, x71, x71):void");
    }

    public final v71 a() {
        return this.c;
    }

    public final x71 b() {
        return this.e;
    }

    public final v71 c() {
        return this.b;
    }

    public final v71 d() {
        return this.a;
    }

    public final x71 e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e20.class != obj.getClass()) {
            return false;
        }
        e20 e20Var = (e20) obj;
        return v11.a(this.a, e20Var.a) && v11.a(this.b, e20Var.b) && v11.a(this.c, e20Var.c) && v11.a(this.d, e20Var.d) && v11.a(this.e, e20Var.e);
    }

    public int hashCode() {
        int hashCode = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        x71 x71Var = this.e;
        return hashCode + (x71Var != null ? x71Var.hashCode() : 0);
    }

    public String toString() {
        return "CombinedLoadStates(refresh=" + this.a + ", prepend=" + this.b + ", append=" + this.c + ", source=" + this.d + ", mediator=" + this.e + ')';
    }
}
