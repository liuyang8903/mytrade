package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class pl1 {
    public final int a;
    public final int b;

    public pl1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public void a(vg2 vg2Var) {
        k61.e(vg2Var, "connection");
        if (!(vg2Var instanceof cw2)) {
            throw new fw1("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        b(((cw2) vg2Var).b());
    }

    public void b(fw2 fw2Var) {
        k61.e(fw2Var, "db");
        throw new fw1("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }
}
