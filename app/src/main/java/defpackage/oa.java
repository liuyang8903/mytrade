package defpackage;

import defpackage.d10;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class oa extends d10 {
    private final d10.b a;
    private final q4 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends d10.a {
        private d10.b a;
        private q4 b;

        b() {
        }

        @Override // d10.a
        public d10 a() {
            return new oa(this.a, this.b);
        }

        @Override // d10.a
        public d10.a b(q4 q4Var) {
            this.b = q4Var;
            return this;
        }

        @Override // d10.a
        public d10.a c(d10.b bVar) {
            this.a = bVar;
            return this;
        }
    }

    @Override // defpackage.d10
    public q4 b() {
        return this.b;
    }

    @Override // defpackage.d10
    public d10.b c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d10) {
            d10 d10Var = (d10) obj;
            d10.b bVar = this.a;
            if (bVar != null ? bVar.equals(d10Var.c()) : d10Var.c() == null) {
                q4 q4Var = this.b;
                if (q4Var != null ? q4Var.equals(d10Var.b()) : d10Var.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        d10.b bVar = this.a;
        int hashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        q4 q4Var = this.b;
        return hashCode ^ (q4Var != null ? q4Var.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + "}";
    }

    private oa(d10.b bVar, q4 q4Var) {
        this.a = bVar;
        this.b = q4Var;
    }
}
