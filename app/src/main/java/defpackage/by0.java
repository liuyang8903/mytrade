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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class by0 implements Closeable {
    private final URL m;
    private volatile Future n;
    private bn2 o;

    private by0(URL url) {
        this.m = url;
    }

    public static /* synthetic */ void a(by0 by0Var, dn2 dn2Var) {
        by0Var.getClass();
        try {
            dn2Var.c(by0Var.b());
        } catch (Exception e) {
            dn2Var.b(e);
        }
    }

    private byte[] c() {
        URLConnection openConnection = this.m.openConnection();
        if (openConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = openConnection.getInputStream();
        try {
            byte[] d = xh.d(xh.b(inputStream, 1048577L));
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

    public static by0 d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new by0(new URL(str));
        } catch (MalformedURLException unused) {
            Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    public Bitmap b() {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Log.i("FirebaseMessaging", "Starting download of: " + this.m);
        }
        byte[] c = c();
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(c, 0, c.length);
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

    public bn2 e() {
        return (bn2) kw1.l(this.o);
    }

    public void g(ExecutorService executorService) {
        final dn2 dn2Var = new dn2();
        this.n = executorService.submit(new Runnable() { // from class: ay0
            @Override // java.lang.Runnable
            public final void run() {
                by0.a(by0.this, dn2Var);
            }
        });
        this.o = dn2Var.a();
    }
}
