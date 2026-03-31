package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.FileInputStream;
import java.io.IOException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ld {
    public static Bitmap a(Uri uri, Context context, BitmapFactory.Options options) {
        FileInputStream b = b(uri, context);
        if (b == null) {
            return null;
        }
        try {
            return BitmapFactory.decodeStream(b, null, options);
        } finally {
            try {
                b.close();
            } catch (IOException unused) {
            }
        }
    }

    public static FileInputStream b(Uri uri, Context context) {
        if (context != null && uri != null) {
            try {
                return new FileInputStream(context.getContentResolver().openFileDescriptor(uri, "r").getFileDescriptor());
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
