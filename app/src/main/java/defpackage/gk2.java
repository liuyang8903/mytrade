package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class gk2 {
    public static final gk2 a = new gk2();

    private gk2() {
    }

    public static final List a(Cursor cursor) {
        v11.e(cursor, "cursor");
        List<Uri> notificationUris = cursor.getNotificationUris();
        v11.b(notificationUris);
        return notificationUris;
    }

    public static final void b(Cursor cursor, ContentResolver contentResolver, List list) {
        v11.e(cursor, "cursor");
        v11.e(contentResolver, "cr");
        v11.e(list, "uris");
        cursor.setNotificationUris(contentResolver, list);
    }
}
