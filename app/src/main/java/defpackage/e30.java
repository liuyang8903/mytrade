package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e30 {
    private final yc1 a;
    private final yc1 b;
    private final yc1 c;
    private final ad1 d;
    private final ad1 e;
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
    public e30(defpackage.yc1 r2, defpackage.yc1 r3, defpackage.yc1 r4, defpackage.ad1 r5, defpackage.ad1 r6) {
        /*
            r1 = this;
            java.lang.String r0 = "refresh"
            defpackage.k61.e(r2, r0)
            java.lang.String r0 = "prepend"
            defpackage.k61.e(r3, r0)
            java.lang.String r0 = "append"
            defpackage.k61.e(r4, r0)
            java.lang.String r0 = "source"
            defpackage.k61.e(r5, r0)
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
            r2 = r4
        L31:
            if (r2 == 0) goto L35
            r2 = r4
            goto L36
        L35:
            r2 = r3
        L36:
            r1.f = r2
            boolean r2 = r5.g()
            if (r2 != 0) goto L48
            if (r6 == 0) goto L45
            boolean r2 = r6.g()
            goto L46
        L45:
            r2 = r3
        L46:
            if (r2 == 0) goto L49
        L48:
            r3 = r4
        L49:
            r1.g = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e30.<init>(yc1, yc1, yc1, ad1, ad1):void");
    }

    public final yc1 a() {
        return this.c;
    }

    public final ad1 b() {
        return this.e;
    }

    public final yc1 c() {
        return this.b;
    }

    public final yc1 d() {
        return this.a;
    }

    public final ad1 e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e30.class != obj.getClass()) {
            return false;
        }
        e30 e30Var = (e30) obj;
        return k61.a(this.a, e30Var.a) && k61.a(this.b, e30Var.b) && k61.a(this.c, e30Var.c) && k61.a(this.d, e30Var.d) && k61.a(this.e, e30Var.e);
    }

    public int hashCode() {
        int hashCode = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        ad1 ad1Var = this.e;
        return hashCode + (ad1Var != null ? ad1Var.hashCode() : 0);
    }

    public String toString() {
        return "CombinedLoadStates(refresh=" + this.a + ", prepend=" + this.b + ", append=" + this.c + ", source=" + this.d + ", mediator=" + this.e + ')';
    }
}
