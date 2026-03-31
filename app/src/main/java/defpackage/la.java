package defpackage;

import defpackage.nb;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class la extends nb {
    private final Iterable a;
    private final byte[] b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nb.a {
        private Iterable a;
        private byte[] b;

        b() {
        }

        @Override // nb.a
        public nb a() {
            String str = "";
            if (this.a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new la(this.a, this.b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // nb.a
        public nb.a b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.a = iterable;
            return this;
        }

        @Override // nb.a
        public nb.a c(byte[] bArr) {
            this.b = bArr;
            return this;
        }
    }

    @Override // defpackage.nb
    public Iterable b() {
        return this.a;
    }

    @Override // defpackage.nb
    public byte[] c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nb) {
            nb nbVar = (nb) obj;
            if (this.a.equals(nbVar.b())) {
                if (Arrays.equals(this.b, nbVar instanceof la ? ((la) nbVar).b : nbVar.c())) {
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

    private la(Iterable iterable, byte[] bArr) {
        this.a = iterable;
        this.b = bArr;
    }
}
