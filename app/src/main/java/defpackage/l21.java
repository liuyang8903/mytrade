package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class l21 implements Closeable {
    private final URL m;
    private volatile Future n;
    private gz2 o;

    private l21(URL url) {
        this.m = url;
    }

    public static /* synthetic */ void b(l21 l21Var, iz2 iz2Var) {
        l21Var.getClass();
        try {
            iz2Var.c(l21Var.c());
        } catch (Exception e) {
            iz2Var.b(e);
        }
    }

    private byte[] e() {
        URLConnection openConnection = this.m.openConnection();
        if (openConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = openConnection.getInputStream();
        try {
            byte[] d = mi.d(mi.b(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                Log.v("FirebaseMessaging", "Downloaded " + d.length + " bytes from " + this.m);
            }
            if (d.length <= 1048576) {
                return d;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static l21 g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new l21(new URL(str));
        } catch (MalformedURLException unused) {
            Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    public Bitmap c() {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Log.i("FirebaseMessaging", "Starting download of: " + this.m);
        }
        byte[] e = e();
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(e, 0, e.length);
        if (decodeByteArray == null) {
            throw new IOException("Failed to decode image: " + this.m);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Successfully downloaded image: " + this.m);
        }
        return decodeByteArray;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.n.cancel(true);
    }

    public gz2 j() {
        return (gz2) x42.l(this.o);
    }

    public void l(ExecutorService executorService) {
        final iz2 iz2Var = new iz2();
        this.n = executorService.submit(new Runnable() { // from class: k21
            @Override // java.lang.Runnable
            public final void run() {
                l21.b(l21.this, iz2Var);
            }
        });
        this.o = iz2Var.a();
    }
}
