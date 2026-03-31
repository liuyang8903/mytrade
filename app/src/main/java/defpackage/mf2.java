package defpackage;

import android.content.Context;
import defpackage.sf2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class mf2 {
    public static final mf2 a = new mf2();

    private mf2() {
    }

    public static final sf2.a a(Context context, Class cls, String str) {
        k61.e(context, "context");
        k61.e(cls, "klass");
        if (str == null || vu2.W(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (k61.a(str, ":memory:")) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new sf2.a(context, cls, str);
    }

    public static final sf2.a b(Context context, Class cls) {
        k61.e(context, "context");
        k61.e(cls, "klass");
        return new sf2.a(context, cls, null);
    }
}
