package defpackage;

import defpackage.p43;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ib extends p43 {
    private final String a;
    private final byte[] b;
    private final e62 c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends p43.a {
        private String a;
        private byte[] b;
        private e62 c;

        b() {
        }

        @Override // p43.a
        public p43 a() {
            String str = "";
            if (this.a == null) {
                str = " backendName";
            }
            if (this.c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new ib(this.a, this.b, this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p43.a
        public p43.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.a = str;
            return this;
        }

        @Override // p43.a
        public p43.a c(byte[] bArr) {
            this.b = bArr;
            return this;
        }

        @Override // p43.a
        public p43.a d(e62 e62Var) {
            if (e62Var == null) {
                throw new NullPointerException("Null priority");
            }
            this.c = e62Var;
            return this;
        }
    }

    @Override // defpackage.p43
    public String b() {
        return this.a;
    }

    @Override // defpackage.p43
    public byte[] c() {
        return this.b;
    }

    @Override // defpackage.p43
    public e62 d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p43) {
            p43 p43Var = (p43) obj;
            if (this.a.equals(p43Var.b())) {
                if (Arrays.equals(this.b, p43Var instanceof ib ? ((ib) p43Var).b : p43Var.c()) && this.c.equals(p43Var.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    private ib(String str, byte[] bArr, e62 e62Var) {
        this.a = str;
        this.b = bArr;
        this.c = e62Var;
    }
}
