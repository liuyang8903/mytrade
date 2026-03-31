package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class v extends Writer {
    private final String m;
    private StringBuilder n = new StringBuilder(ChatMessage.IS_IMAGE);

    v(String str) {
        this.m = str;
    }

    private void b() {
        if (this.n.length() > 0) {
            Log.d(this.m, this.n.toString());
            StringBuilder sb = this.n;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        b();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                b();
            } else {
                this.n.append(c);
            }
        }
    }
}
