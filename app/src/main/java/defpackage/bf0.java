package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class bf0 {
    private final Handler a = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(String str, final f52 f52Var) {
        try {
            final byte[] e = e(str);
            this.a.post(new Runnable() { // from class: ze0
                @Override // java.lang.Runnable
                public final void run() {
                    f52.this.a(e);
                }
            });
        } catch (Exception e2) {
            this.a.post(new Runnable() { // from class: af0
                @Override // java.lang.Runnable
                public final void run() {
                    f52.this.b(e2);
                }
            });
        }
    }

    public void d(final String str, final f52 f52Var) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: ye0
            @Override // java.lang.Runnable
            public final void run() {
                bf0.this.f(str, f52Var);
            }
        });
    }

    public byte[] e(String str) {
        byte[] bArr = null;
        try {
            URL url = new URL(str);
            url.openConnection().connect();
            BufferedInputStream bufferedInputStream = new BufferedInputStream(url.openStream(), 8192);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr2 = new byte[1024];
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
