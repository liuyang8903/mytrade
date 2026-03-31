package defpackage;

import java.io.FileOutputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class n73 extends OutputStream {
    private final FileOutputStream m;

    public n73(FileOutputStream fileOutputStream) {
        k61.e(fileOutputStream, "fileOutputStream");
        this.m = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        this.m.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.m.write(i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        k61.e(bArr, "b");
        this.m.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        k61.e(bArr, "bytes");
        this.m.write(bArr, i, i2);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
