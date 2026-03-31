package defpackage;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URLConnection;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class bm1 {
    public static String a(File file) {
        String b = b(file);
        if (b != null) {
            return b;
        }
        String name = file.getName();
        String guessContentTypeFromName = URLConnection.guessContentTypeFromName(name);
        return guessContentTypeFromName != null ? guessContentTypeFromName : name.endsWith(".log") ? "text/plain" : guessContentTypeFromName;
    }

    private static String b(File file) {
        FileInputStream d = d(file);
        if (d == null) {
            return null;
        }
        try {
            try {
                String guessContentTypeFromStream = URLConnection.guessContentTypeFromStream(d);
                try {
                    d.close();
                } catch (IOException unused) {
                }
                return guessContentTypeFromStream;
            } catch (IOException unused2) {
                d.close();
                return "";
            } catch (Throwable th) {
                try {
                    d.close();
                } catch (IOException unused3) {
                }
                throw th;
            }
        } catch (IOException unused4) {
            return "";
        }
    }

    public static String c(Uri uri, Context context) {
        if (uri.getScheme().equals("content")) {
            return context.getContentResolver().getType(uri);
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uri.toString()).toLowerCase());
    }

    private static FileInputStream d(File file) {
        try {
            return new FileInputStream(file);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }
}
