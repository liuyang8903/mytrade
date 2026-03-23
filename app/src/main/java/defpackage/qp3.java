package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class qp3 extends yp3 {
    private final int r;

    qp3(byte[] bArr, int i, int i2) {
        super(bArr);
        bq3.p(0, i2, bArr.length);
        this.r = i2;
    }

    @Override // defpackage.yp3, defpackage.bq3
    public final byte d(int i) {
        int i2 = this.r;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.q[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
    }

    @Override // defpackage.yp3, defpackage.bq3
    final byte f(int i) {
        return this.q[i];
    }

    @Override // defpackage.yp3, defpackage.bq3
    public final int h() {
        return this.r;
    }

    @Override // defpackage.yp3
    protected final int v() {
        return 0;
    }
}
