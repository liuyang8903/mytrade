package defpackage;

import android.database.sqlite.SQLiteProgram;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class fv0 implements jw2 {
    private final SQLiteProgram m;

    public fv0(SQLiteProgram sQLiteProgram) {
        k61.e(sQLiteProgram, "delegate");
        this.m = sQLiteProgram;
    }

    @Override // defpackage.jw2
    public void C(int i, double d) {
        this.m.bindDouble(i, d);
    }

    @Override // defpackage.jw2
    public void a(int i, long j) {
        this.m.bindLong(i, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.m.close();
    }

    @Override // defpackage.jw2
    public void d(int i, byte[] bArr) {
        k61.e(bArr, "value");
        this.m.bindBlob(i, bArr);
    }

    @Override // defpackage.jw2
    public void f(int i) {
        this.m.bindNull(i);
    }

    @Override // defpackage.jw2
    public void s(int i, String str) {
        k61.e(str, "value");
        this.m.bindString(i, str);
    }
}
