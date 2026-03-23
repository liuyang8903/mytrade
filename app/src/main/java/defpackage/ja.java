package defpackage;

import defpackage.k00;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ja extends k00 {
    private final k00.b a;
    private final v4 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends k00.a {
        private k00.b a;
        private v4 b;

        b() {
        }

        @Override // k00.a
        public k00 a() {
            return new ja(this.a, this.b);
        }

        @Override // k00.a
        public k00.a b(v4 v4Var) {
            this.b = v4Var;
            return this;
        }

        @Override // k00.a
        public k00.a c(k00.b bVar) {
            this.a = bVar;
            return this;
        }
    }

    @Override // defpackage.k00
    public v4 b() {
        return this.b;
    }

    @Override // defpackage.k00
    public k00.b c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k00) {
            k00 k00Var = (k00) obj;
            k00.b bVar = this.a;
            if (bVar != null ? bVar.equals(k00Var.c()) : k00Var.c() == null) {
                v4 v4Var = this.b;
                if (v4Var != null ? v4Var.equals(k00Var.b()) : k00Var.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        k00.b bVar = this.a;
        int hashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        v4 v4Var = this.b;
        return hashCode ^ (v4Var != null ? v4Var.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + "}";
    }

    private ja(k00.b bVar, v4 v4Var) {
        this.a = bVar;
        this.b = v4Var;
    }
}
