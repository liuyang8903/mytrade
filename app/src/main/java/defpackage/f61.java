package defpackage;

import java.io.OutputStream;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class f61 extends OutputStream {
    private long m = 0;

    f61() {
    }

    long a() {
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
