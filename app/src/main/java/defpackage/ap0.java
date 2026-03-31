package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ap0 {
    private final String a;
    private FileChannel b;

    public ap0(String str) {
        k61.e(str, "filename");
        this.a = str + ".lck";
    }

    public final void a() {
        if (this.b != null) {
            return;
        }
        try {
            File file = new File(this.a);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.b = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = this.b;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.b = null;
            throw new IllegalStateException("Unable to lock file: '" + this.a + "'.", th);
        }
    }

    public final void b() {
        FileChannel fileChannel = this.b;
        if (fileChannel == null) {
            return;
        }
        try {
            fileChannel.close();
        } finally {
            this.b = null;
        }
    }
}
