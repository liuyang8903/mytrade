package net.metaquotes.channels;

import java.io.File;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class DownloadJob {
    Runnable exec;
    File output;
    boolean checkSdCard = false;
    long messageId = 0;
    volatile int readed = 0;
    int size = 0;
    boolean internalUse = true;
    volatile boolean canceled = false;

    final String getFileName() {
        return this.messageId + ".part";
    }
}
