package defpackage;

import defpackage.rm2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class fb extends rm2 {
    private final p43 a;
    private final String b;
    private final tl0 c;
    private final i43 d;
    private final tk0 e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends rm2.a {
        private p43 a;
        private String b;
        private tl0 c;
        private i43 d;
        private tk0 e;

        b() {
        }

        @Override // rm2.a
        public rm2 a() {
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
                return new fb(this.a, this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // rm2.a
        rm2.a b(tk0 tk0Var) {
            if (tk0Var == null) {
                throw new NullPointerException("Null encoding");
            }
            this.e = tk0Var;
            return this;
        }

        @Override // rm2.a
        rm2.a c(tl0 tl0Var) {
            if (tl0Var == null) {
                throw new NullPointerException("Null event");
            }
            this.c = tl0Var;
            return this;
        }

        @Override // rm2.a
        rm2.a d(i43 i43Var) {
            if (i43Var == null) {
                throw new NullPointerException("Null transformer");
            }
            this.d = i43Var;
            return this;
        }

        @Override // rm2.a
        public rm2.a e(p43 p43Var) {
            if (p43Var == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.a = p43Var;
            return this;
        }

        @Override // rm2.a
        public rm2.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.b = str;
            return this;
        }
    }

    @Override // defpackage.rm2
    public tk0 b() {
        return this.e;
    }

    @Override // defpackage.rm2
    tl0 c() {
        return this.c;
    }

    @Override // defpackage.rm2
    i43 e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rm2) {
            rm2 rm2Var = (rm2) obj;
            if (this.a.equals(rm2Var.f()) && this.b.equals(rm2Var.g()) && this.c.equals(rm2Var.c()) && this.d.equals(rm2Var.e()) && this.e.equals(rm2Var.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.rm2
    public p43 f() {
        return this.a;
    }

    @Override // defpackage.rm2
    public String g() {
        return this.b;
    }

    public int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.a + ", transportName=" + this.b + ", event=" + this.c + ", transformer=" + this.d + ", encoding=" + this.e + "}";
    }

    private fb(p43 p43Var, String str, tl0 tl0Var, i43 i43Var, tk0 tk0Var) {
        this.a = p43Var;
        this.b = str;
        this.c = tl0Var;
        this.d = i43Var;
        this.e = tk0Var;
    }
}
