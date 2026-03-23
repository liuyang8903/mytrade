package defpackage;

import android.app.ActivityManager;
import android.database.Cursor;
import android.net.Uri;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class dk2 {
    public static final dk2 a = new dk2();

    private dk2() {
    }

    public static final Uri a(Cursor cursor) {
        v11.e(cursor, "cursor");
        Uri notificationUri = cursor.getNotificationUri();
        v11.d(notificationUri, "cursor.notificationUri");
        return notificationUri;
    }

    public static final boolean b(ActivityManager activityManager) {
        v11.e(activityManager, "activityManager");
        return activityManager.isLowRamDevice();
    }
}
