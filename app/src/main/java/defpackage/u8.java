package defpackage;

import defpackage.p72;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class u8 {
    private int a;
    private p72.a b = p72.a.DEFAULT;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a implements p72 {
        private final int a;
        private final p72.a b;

        a(int i, p72.a aVar) {
            this.a = i;
            this.b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return p72.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p72)) {
                return false;
            }
            p72 p72Var = (p72) obj;
            return this.a == p72Var.tag() && this.b.equals(p72Var.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.a) + (this.b.hashCode() ^ 2041407134);
        }

        @Override // defpackage.p72
        public p72.a intEncoding() {
            return this.b;
        }

        @Override // defpackage.p72
        public int tag() {
            return this.a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + this.b + ')';
        }
    }

    public static u8 b() {
        return new u8();
    }

    public p72 a() {
        return new a(this.a, this.b);
    }

    public u8 c(int i) {
        this.a = i;
        return this;
    }
}
