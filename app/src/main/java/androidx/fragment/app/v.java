package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class v extends Writer {
    private final String m;
    private StringBuilder n = new StringBuilder(ChatMessage.IS_IMAGE);

    v(String str) {
        this.m = str;
    }

    private void a() {
        if (this.n.length() > 0) {
            Log.d(this.m, this.n.toString());
            StringBuilder sb = this.n;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                a();
            } else {
                this.n.append(c);
            }
        }
    }
}
