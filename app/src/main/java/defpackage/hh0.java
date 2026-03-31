package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.util.concurrent.Executors;
import okio.Segment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class hh0 {
    private final Handler a = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(String str, final af2 af2Var) {
        try {
            final byte[] e = e(str);
            this.a.post(new Runnable() { // from class: fh0
                @Override // java.lang.Runnable
                public final void run() {
                    af2.this.a(e);
                }
            });
        } catch (Exception e2) {
            this.a.post(new Runnable() { // from class: gh0
                @Override // java.lang.Runnable
                public final void run() {
                    af2.this.b(e2);
                }
            });
        }
    }

    public void d(final String str, final af2 af2Var) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: eh0
            @Override // java.lang.Runnable
            public final void run() {
                hh0.this.f(str, af2Var);
            }
        });
    }

    public byte[] e(String str) {
        byte[] bArr = null;
        try {
            URL url = new URL(str);
            url.openConnection().connect();
            BufferedInputStream bufferedInputStream = new BufferedInputStream(url.openStream(), Segment.SIZE);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr2 = new byte[Segment.SHARE_MINIMUM];
                    while (true) {
                        int read = bufferedInputStream.read(bArr2);
                        if (read == -1) {
                            byteArrayOutputStream.flush();
                            bArr = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            bufferedInputStream.close();
                            return bArr;
                        }
                        byteArrayOutputStream.write(bArr2, 0, read);
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception unused) {
            return bArr;
        }
    }
}
