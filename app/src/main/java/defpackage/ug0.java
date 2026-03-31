package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class ug0 {
    private static void a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                us0.a(autoCloseable);
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static String b(Context context, Uri uri) {
        return e(context, uri, "_display_name", null);
    }

    private static String c(Context context, Uri uri) {
        return e(context, uri, "mime_type", null);
    }

    public static String d(Context context, Uri uri) {
        String c = c(context, uri);
        if ("vnd.android.document/directory".equals(c)) {
            return null;
        }
        return c;
    }

    private static String e(Context context, Uri uri, String str, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(uri, new String[]{str}, null, null, null);
                if (!cursor.moveToFirst() || cursor.isNull(0)) {
                    a(cursor);
                    return str2;
                }
                String string = cursor.getString(0);
                a(cursor);
                return string;
            } catch (Exception e) {
                Log.w("DocumentFile", "Failed query: " + e);
                a(cursor);
                return str2;
            }
        } catch (Throwable th) {
            a(cursor);
            throw th;
        }
    }
}
