package defpackage;

import defpackage.ct1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class za extends ct1 {
    private final ct1.c a;
    private final ct1.b b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends ct1.a {
        private ct1.c a;
        private ct1.b b;

        b() {
        }

        @Override // ct1.a
        public ct1 a() {
            return new za(this.a, this.b);
        }

        @Override // ct1.a
        public ct1.a b(ct1.b bVar) {
            this.b = bVar;
            return this;
        }

        @Override // ct1.a
        public ct1.a c(ct1.c cVar) {
            this.a = cVar;
            return this;
        }
    }

    @Override // defpackage.ct1
    public ct1.b b() {
        return this.b;
    }

    @Override // defpackage.ct1
    public ct1.c c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ct1) {
            ct1 ct1Var = (ct1) obj;
            ct1.c cVar = this.a;
            if (cVar != null ? cVar.equals(ct1Var.c()) : ct1Var.c() == null) {
                ct1.b bVar = this.b;
                if (bVar != null ? bVar.equals(ct1Var.b()) : ct1Var.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        ct1.c cVar = this.a;
        int hashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        ct1.b bVar = this.b;
        return hashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }

    private za(ct1.c cVar, ct1.b bVar) {
        this.a = cVar;
        this.b = bVar;
    }
}
