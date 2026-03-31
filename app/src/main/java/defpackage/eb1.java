package defpackage;

import java.io.OutputStream;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class eb1 extends OutputStream {
    private long m = 0;

    eb1() {
    }

    long b() {
        return this.m;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.m++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.m += bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0) {
            this.m += i2;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
