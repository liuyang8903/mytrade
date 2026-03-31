package net.metaquotes.channels;

import java.io.FileInputStream;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class UploadJob {
    Runnable exec;
    FileInputStream input;
    String mime;
    long messageId = 0;
    int size = 0;
    int flags = 0;
    volatile boolean canceled = false;
    boolean writeToDisk = true;
    boolean compress = true;

    final String getFileName() {
        return (this.messageId - Long.MIN_VALUE) + ".outcome";
    }
}
