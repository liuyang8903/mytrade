package defpackage;

import android.database.sqlite.SQLiteStatement;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class er0 extends dr0 implements lk2 {
    private final SQLiteStatement n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er0(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        v11.e(sQLiteStatement, "delegate");
        this.n = sQLiteStatement;
    }

    @Override // defpackage.lk2
    public long f0() {
        return this.n.executeInsert();
    }

    @Override // defpackage.lk2
    public int t() {
        return this.n.executeUpdateDelete();
    }
}
