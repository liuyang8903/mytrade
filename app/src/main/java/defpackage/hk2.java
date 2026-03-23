package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface hk2 extends Closeable {
    void B();

    Cursor C(kk2 kk2Var, CancellationSignal cancellationSignal);

    void D(String str, Object[] objArr);

    void E();

    int F(String str, int i, ContentValues contentValues, String str2, Object[] objArr);

    Cursor J(String str);

    void K();

    String T();

    boolean U();

    boolean Y();

    void f();

    Cursor i(kk2 kk2Var);

    boolean isOpen();

    List l();

    void o(String str);

    lk2 u(String str);
}
