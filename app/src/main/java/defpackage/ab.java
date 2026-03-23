package defpackage;

import defpackage.sb2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ab extends sb2 {
    private final zr2 a;
    private final String b;
    private final gj0 c;
    private final rr2 d;
    private final gi0 e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends sb2.a {
        private zr2 a;
        private String b;
        private gj0 c;
        private rr2 d;
        private gi0 e;

        b() {
        }

        @Override // sb2.a
        public sb2 a() {
            String str = "";
            if (this.a == null) {
                str = " transportContext";
            }
            if (this.b == null) {
                str = str + " transportName";
            }
            if (this.c == null) {
                str = str + " event";
            }
            if (this.d == null) {
                str = str + " transformer";
            }
            if (this.e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new ab(this.a, this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // sb2.a
        sb2.a b(gi0 gi0Var) {
            if (gi0Var == null) {
                throw new NullPointerException("Null encoding");
            }
            this.e = gi0Var;
            return this;
        }

        @Override // sb2.a
        sb2.a c(gj0 gj0Var) {
            if (gj0Var == null) {
                throw new NullPointerException("Null event");
            }
            this.c = gj0Var;
            return this;
        }

        @Override // sb2.a
        sb2.a d(rr2 rr2Var) {
            if (rr2Var == null) {
                throw new NullPointerException("Null transformer");
            }
            this.d = rr2Var;
            return this;
        }

        @Override // sb2.a
        public sb2.a e(zr2 zr2Var) {
            if (zr2Var == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.a = zr2Var;
            return this;
        }

        @Override // sb2.a
        public sb2.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.b = str;
            return this;
        }
    }

    @Override // defpackage.sb2
    public gi0 b() {
        return this.e;
    }

    @Override // defpackage.sb2
    gj0 c() {
        return this.c;
    }

    @Override // defpackage.sb2
    rr2 e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sb2) {
            sb2 sb2Var = (sb2) obj;
            if (this.a.equals(sb2Var.f()) && this.b.equals(sb2Var.g()) && this.c.equals(sb2Var.c()) && this.d.equals(sb2Var.e()) && this.e.equals(sb2Var.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.sb2
    public zr2 f() {
        return this.a;
    }

    @Override // defpackage.sb2
    public String g() {
        return this.b;
    }

    public int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.a + ", transportName=" + this.b + ", event=" + this.c + ", transformer=" + this.d + ", encoding=" + this.e + "}";
    }

    private ab(zr2 zr2Var, String str, gj0 gj0Var, rr2 rr2Var, gi0 gi0Var) {
        this.a = zr2Var;
        this.b = str;
        this.c = gj0Var;
        this.d = rr2Var;
        this.e = gi0Var;
    }
}
