package defpackage;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class yp3 extends sp3 {
    protected final byte[] q;

    yp3(byte[] bArr) {
        bArr.getClass();
        this.q = bArr;
    }

    @Override // defpackage.bq3
    public byte d(int i) {
        return this.q[i];
    }

    @Override // defpackage.bq3
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bq3) || h() != ((bq3) obj).h()) {
            return false;
        }
        if (h() == 0) {
            return true;
        }
        if (!(obj instanceof yp3)) {
            return obj.equals(this);
        }
        yp3 yp3Var = (yp3) obj;
        int r = r();
        int r2 = yp3Var.r();
        if (r != 0 && r2 != 0 && r != r2) {
            return false;
        }
        int h = h();
        if (h > yp3Var.h()) {
            throw new IllegalArgumentException("Length too large: " + h + h());
        }
        if (h > yp3Var.h()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + h + ", " + yp3Var.h());
        }
        byte[] bArr = this.q;
        byte[] bArr2 = yp3Var.q;
        yp3Var.v();
        int i = 0;
        int i2 = 0;
        while (i < h) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // defpackage.bq3
    byte f(int i) {
        return this.q[i];
    }

    @Override // defpackage.bq3
    public int h() {
        return this.q.length;
    }

    @Override // defpackage.bq3
    protected final int i(int i, int i2, int i3) {
        return ir3.d(i, this.q, 0, i3);
    }

    @Override // defpackage.bq3
    public final bq3 k(int i, int i2) {
        int p = bq3.p(0, i2, h());
        return p == 0 ? bq3.n : new qp3(this.q, 0, p);
    }

    @Override // defpackage.bq3
    protected final String l(Charset charset) {
        return new String(this.q, 0, h(), charset);
    }

    @Override // defpackage.bq3
    final void m(mp3 mp3Var) {
        ((gq3) mp3Var).D(this.q, 0, h());
    }

    @Override // defpackage.bq3
    public final boolean o() {
        return yt3.f(this.q, 0, h());
    }

    protected int v() {
        return 0;
    }
}
