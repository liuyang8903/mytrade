package defpackage;

import defpackage.jb;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ga extends jb {
    private final Iterable a;
    private final byte[] b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends jb.a {
        private Iterable a;
        private byte[] b;

        b() {
        }

        @Override // jb.a
        public jb a() {
            String str = "";
            if (this.a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new ga(this.a, this.b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // jb.a
        public jb.a b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.a = iterable;
            return this;
        }

        @Override // jb.a
        public jb.a c(byte[] bArr) {
            this.b = bArr;
            return this;
        }
    }

    @Override // defpackage.jb
    public Iterable b() {
        return this.a;
    }

    @Override // defpackage.jb
    public byte[] c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jb) {
            jb jbVar = (jb) obj;
            if (this.a.equals(jbVar.b())) {
                if (Arrays.equals(this.b, jbVar instanceof ga ? ((ga) jbVar).b : jbVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.a + ", extras=" + Arrays.toString(this.b) + "}";
    }

    private ga(Iterable iterable, byte[] bArr) {
        this.a = iterable;
        this.b = bArr;
    }
}
