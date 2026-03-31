package defpackage;

import android.database.sqlite.SQLiteStatement;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gv0 extends fv0 implements mw2 {
    private final SQLiteStatement n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv0(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        k61.e(sQLiteStatement, "delegate");
        this.n = sQLiteStatement;
    }

    @Override // defpackage.mw2
    public void h() {
        this.n.execute();
    }

    @Override // defpackage.mw2
    public int y() {
        return this.n.executeUpdateDelete();
    }
}
