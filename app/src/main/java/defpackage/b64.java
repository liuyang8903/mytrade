package defpackage;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class b64 extends v54 {
    protected final byte[] q;

    b64(byte[] bArr) {
        bArr.getClass();
        this.q = bArr;
    }

    @Override // defpackage.e64
    public byte a(int i) {
        return this.q[i];
    }

    @Override // defpackage.e64
    byte d(int i) {
        return this.q[i];
    }

    @Override // defpackage.e64
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e64) || f() != ((e64) obj).f()) {
            return false;
        }
        if (f() == 0) {
            return true;
        }
        if (!(obj instanceof b64)) {
            return obj.equals(this);
        }
        b64 b64Var = (b64) obj;
        int p = p();
        int p2 = b64Var.p();
        if (p != 0 && p2 != 0 && p != p2) {
            return false;
        }
        int f = f();
        if (f > b64Var.f()) {
            throw new IllegalArgumentException("Length too large: " + f + f());
        }
        if (f > b64Var.f()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + f + ", " + b64Var.f());
        }
        byte[] bArr = this.q;
        byte[] bArr2 = b64Var.q;
        b64Var.w();
        int i = 0;
        int i2 = 0;
        while (i < f) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // defpackage.e64
    public int f() {
        return this.q.length;
    }

    @Override // defpackage.e64
    protected final int h(int i, int i2, int i3) {
        return l74.d(i, this.q, 0, i3);
    }

    @Override // defpackage.e64
    public final e64 i(int i, int i2) {
        int o = e64.o(0, i2, f());
        return o == 0 ? e64.n : new t54(this.q, 0, o);
    }

    @Override // defpackage.e64
    protected final String k(Charset charset) {
        return new String(this.q, 0, f(), charset);
    }

    @Override // defpackage.e64
    final void m(p54 p54Var) {
        ((j64) p54Var).D(this.q, 0, f());
    }

    @Override // defpackage.e64
    public final boolean n() {
        return ba4.f(this.q, 0, f());
    }

    protected int w() {
        return 0;
    }
}
