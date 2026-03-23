package defpackage;

import android.database.sqlite.SQLiteProgram;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class dr0 implements jk2 {
    private final SQLiteProgram m;

    public dr0(SQLiteProgram sQLiteProgram) {
        v11.e(sQLiteProgram, "delegate");
        this.m = sQLiteProgram;
    }

    @Override // defpackage.jk2
    public void A(int i, long j) {
        this.m.bindLong(i, j);
    }

    @Override // defpackage.jk2
    public void G(int i, byte[] bArr) {
        v11.e(bArr, "value");
        this.m.bindBlob(i, bArr);
    }

    @Override // defpackage.jk2
    public void O(int i) {
        this.m.bindNull(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.m.close();
    }

    @Override // defpackage.jk2
    public void p(int i, String str) {
        v11.e(str, "value");
        this.m.bindString(i, str);
    }

    @Override // defpackage.jk2
    public void w(int i, double d) {
        this.m.bindDouble(i, d);
    }
}
