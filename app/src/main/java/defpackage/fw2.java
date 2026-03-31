package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.Closeable;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface fw2 extends Closeable {
    void D();

    void J();

    void K(String str, Object[] objArr);

    void L();

    int M(String str, int i, ContentValues contentValues, String str2, Object[] objArr);

    void P();

    String Z();

    boolean a0();

    boolean e0();

    void i();

    boolean isOpen();

    Cursor m(kw2 kw2Var);

    List o();

    void r(String str);

    mw2 z(String str);
}
