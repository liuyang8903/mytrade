package defpackage;

import defpackage.sm1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ua extends sm1 {
    private final sm1.c a;
    private final sm1.b b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends sm1.a {
        private sm1.c a;
        private sm1.b b;

        b() {
        }

        @Override // sm1.a
        public sm1 a() {
            return new ua(this.a, this.b);
        }

        @Override // sm1.a
        public sm1.a b(sm1.b bVar) {
            this.b = bVar;
            return this;
        }

        @Override // sm1.a
        public sm1.a c(sm1.c cVar) {
            this.a = cVar;
            return this;
        }
    }

    @Override // defpackage.sm1
    public sm1.b b() {
        return this.b;
    }

    @Override // defpackage.sm1
    public sm1.c c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sm1) {
            sm1 sm1Var = (sm1) obj;
            sm1.c cVar = this.a;
            if (cVar != null ? cVar.equals(sm1Var.c()) : sm1Var.c() == null) {
                sm1.b bVar = this.b;
                if (bVar != null ? bVar.equals(sm1Var.b()) : sm1Var.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        sm1.c cVar = this.a;
        int hashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        sm1.b bVar = this.b;
        return hashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }

    private ua(sm1.c cVar, sm1.b bVar) {
        this.a = cVar;
        this.b = bVar;
    }
}
