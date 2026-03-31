package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class t54 extends b64 {
    private final int r;

    t54(byte[] bArr, int i, int i2) {
        super(bArr);
        e64.o(0, i2, bArr.length);
        this.r = i2;
    }

    @Override // defpackage.b64, defpackage.e64
    public final byte a(int i) {
        int i2 = this.r;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.q[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
    }

    @Override // defpackage.b64, defpackage.e64
    final byte d(int i) {
        return this.q[i];
    }

    @Override // defpackage.b64, defpackage.e64
    public final int f() {
        return this.r;
    }

    @Override // defpackage.b64
    protected final int w() {
        return 0;
    }
}
