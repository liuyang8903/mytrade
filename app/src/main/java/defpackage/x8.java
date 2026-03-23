package defpackage;

import defpackage.gy1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class x8 {
    private int a;
    private gy1.a b = gy1.a.DEFAULT;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a implements gy1 {
        private final int a;
        private final gy1.a b;

        a(int i, gy1.a aVar) {
            this.a = i;
            this.b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return gy1.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof gy1)) {
                return false;
            }
            gy1 gy1Var = (gy1) obj;
            return this.a == gy1Var.tag() && this.b.equals(gy1Var.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.a) + (this.b.hashCode() ^ 2041407134);
        }

        @Override // defpackage.gy1
        public gy1.a intEncoding() {
            return this.b;
        }

        @Override // defpackage.gy1
        public int tag() {
            return this.a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + this.b + ')';
        }
    }

    public static x8 b() {
        return new x8();
    }

    public gy1 a() {
        return new a(this.a, this.b);
    }

    public x8 c(int i) {
        this.a = i;
        return this;
    }
}
