package net.metaquotes.channels;

import java.io.File;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
