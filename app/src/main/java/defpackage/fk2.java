package defpackage;

import android.database.Cursor;
import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class fk2 {
    public static final fk2 a = new fk2();

    private fk2() {
    }

    public static final void a(Cursor cursor, Bundle bundle) {
        v11.e(cursor, "cursor");
        v11.e(bundle, "extras");
        cursor.setExtras(bundle);
    }
}
