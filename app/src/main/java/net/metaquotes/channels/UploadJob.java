package net.metaquotes.channels;

import java.io.FileInputStream;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
