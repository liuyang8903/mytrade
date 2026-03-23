package net.metaquotes.channels;

import android.content.Context;
import android.graphics.Bitmap;
import defpackage.bm0;
import defpackage.cf0;
import defpackage.cm0;
import defpackage.cy0;
import defpackage.dg1;
import defpackage.fg1;
import defpackage.gg1;
import defpackage.n31;
import defpackage.pz2;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.Vector;
import net.metaquotes.channels.DownloadDispatcher;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class DownloadDispatcher {
    private Thread a;
    private final Context d;
    private final pz2 e;
    private final gg1 f;
    private final cf0 g;
    private final n31 h;
    private final cm0 i;
    private final Runnable b = new Runnable() { // from class: xe0
        @Override // java.lang.Runnable
        public final void run() {
            DownloadDispatcher.this.h();
        }
    };
    private final Vector c = new Vector();
    private boolean j = false;

    public DownloadDispatcher(pz2 pz2Var, Context context, gg1 gg1Var, cf0 cf0Var, n31 n31Var, cm0 cm0Var) {
        this.d = context;
        this.e = pz2Var;
        this.f = gg1Var;
        this.g = cf0Var;
        this.h = n31Var;
        this.i = cm0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005e A[Catch: IOException -> 0x005a, TRY_LEAVE, TryCatch #0 {IOException -> 0x005a, blocks: (B:46:0x0056, B:39:0x005e), top: B:45:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean e(java.lang.String r5, net.metaquotes.channels.DownloadJob r6) {
        /*
            r4 = this;
            java.lang.String r0 = "Error closing file descriptor"
            java.lang.String r1 = "Chat"
            r2 = 0
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L36
            java.io.File r5 = r6.output     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2f
            java.io.FileOutputStream r2 = r4.k(r5)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2f
            int r5 = r6.size     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2f
            boolean r5 = defpackage.fm0.a(r3, r2, r5)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2f
            r3.close()     // Catch: java.io.IOException -> L1f
            if (r2 == 0) goto L21
            r2.close()     // Catch: java.io.IOException -> L1f
            return r5
        L1f:
            r6 = move-exception
            goto L22
        L21:
            return r5
        L22:
            r6.printStackTrace()
            n31 r6 = r4.h
            r6.a(r1, r0)
            return r5
        L2b:
            r5 = move-exception
            r6 = r2
            r2 = r3
            goto L54
        L2f:
            r5 = move-exception
            r6 = r2
            r2 = r3
            goto L38
        L33:
            r5 = move-exception
            r6 = r2
            goto L54
        L36:
            r5 = move-exception
            r6 = r2
        L38:
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L53
            if (r2 == 0) goto L43
            r2.close()     // Catch: java.io.IOException -> L41
            goto L43
        L41:
            r5 = move-exception
            goto L49
        L43:
            if (r6 == 0) goto L51
            r6.close()     // Catch: java.io.IOException -> L41
            goto L51
        L49:
            r5.printStackTrace()
            n31 r5 = r4.h
            r5.a(r1, r0)
        L51:
            r5 = 0
            return r5
        L53:
            r5 = move-exception
        L54:
            if (r2 == 0) goto L5c
            r2.close()     // Catch: java.io.IOException -> L5a
            goto L5c
        L5a:
            r6 = move-exception
            goto L62
        L5c:
            if (r6 == 0) goto L6a
            r6.close()     // Catch: java.io.IOException -> L5a
            goto L6a
        L62:
            r6.printStackTrace()
            n31 r6 = r4.h
            r6.a(r1, r0)
        L6a:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.channels.DownloadDispatcher.e(java.lang.String, net.metaquotes.channels.DownloadJob):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab A[Catch: IOException -> 0x0070, TRY_LEAVE, TryCatch #2 {IOException -> 0x0070, blocks: (B:23:0x0053, B:25:0x0059, B:28:0x005e, B:30:0x0064, B:32:0x0073, B:33:0x0079, B:39:0x0088, B:41:0x008c, B:44:0x0091, B:45:0x009d, B:47:0x00ab, B:49:0x0097, B:54:0x00af, B:55:0x00b0, B:56:0x00b5, B:35:0x007a, B:37:0x0082, B:38:0x0087), top: B:22:0x0053, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean f(net.metaquotes.channels.DownloadJob r12) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.channels.DownloadDispatcher.f(net.metaquotes.channels.DownloadJob):boolean");
    }

    private boolean g(DownloadJob downloadJob) {
        File file;
        long j = bm0.a.get();
        if (j == downloadJob.messageId || (file = downloadJob.output) == null) {
            return false;
        }
        if (!file.exists() && downloadJob.size > 0 && j < 0) {
            return false;
        }
        Bitmap c = cy0.c(file.getAbsolutePath(), fg1.a(this.d), null);
        if (c == null) {
            return false;
        }
        this.e.a(Long.valueOf(downloadJob.messageId), c);
        synchronized (this.f) {
            try {
                dg1 e = this.f.e(downloadJob.messageId);
                if (e != null) {
                    e.c = true;
                }
                m(20);
                Publisher.publish(1020, 17, 2, Long.valueOf(downloadJob.messageId));
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        DownloadJob l;
        while (this.j) {
            synchronized (this.c) {
                l = l();
            }
            if (l == null) {
                synchronized (this.c) {
                    try {
                        this.c.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            if (l != null && f(l)) {
                synchronized (this.c) {
                    try {
                        if (!l.canceled) {
                            this.c.removeElement(l);
                        }
                    } finally {
                    }
                }
            }
        }
    }

    private DownloadJob j(MessageAttachment messageAttachment) {
        if (messageAttachment == null || !messageAttachment.isImage()) {
            return null;
        }
        synchronized (this.c) {
            for (int i = 0; i < this.c.size(); i++) {
                try {
                    DownloadJob downloadJob = (DownloadJob) this.c.get(i);
                    if (downloadJob.messageId == messageAttachment.getId() && downloadJob.canceled) {
                        return null;
                    }
                } finally {
                }
            }
            synchronized (this.f) {
                try {
                    dg1 e = this.f.e(messageAttachment.getId());
                    if (e != null && e.c) {
                        return null;
                    }
                    DownloadJob downloadJob2 = new DownloadJob();
                    downloadJob2.checkSdCard = true;
                    downloadJob2.output = this.g.b(messageAttachment);
                    downloadJob2.messageId = messageAttachment.getId();
                    downloadJob2.size = messageAttachment.getFileSize();
                    downloadJob2.readed = -1;
                    downloadJob2.internalUse = true;
                    if (downloadJob2.output == null) {
                        return null;
                    }
                    return downloadJob2;
                } finally {
                }
            }
        }
    }

    private FileOutputStream k(File file) {
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    private DownloadJob l() {
        for (int i = 0; i < this.c.size(); i++) {
            DownloadJob downloadJob = (DownloadJob) this.c.get(i);
            if (downloadJob != null && !downloadJob.canceled && (downloadJob.exec != null || ConnectionState.getState() != 0)) {
                return downloadJob;
            }
        }
        synchronized (this.e) {
            try {
                ListIterator d = this.e.d();
                while (d.hasNext()) {
                    DownloadJob j = j((MessageAttachment) d.next());
                    if (j != null) {
                        this.c.add(0, j);
                        return j;
                    }
                    d.remove();
                }
            } catch (ConcurrentModificationException e) {
                e.printStackTrace();
            }
            return null;
        }
    }

    private native boolean nativeFileDownload(long j, String str, int i, DownloadJob downloadJob);

    private native int nativeFileState(long j);

    private void o() {
        Thread thread = this.a;
        if (thread == null || !thread.isAlive()) {
            Thread thread2 = new Thread(this.b);
            this.a = thread2;
            thread2.setName("Chat Downloader");
            this.a.start();
        }
    }

    public void b(DownloadJob downloadJob) {
        if (downloadJob == null) {
            return;
        }
        synchronized (this.c) {
            for (int i = 0; i < this.c.size(); i++) {
                try {
                    DownloadJob downloadJob2 = (DownloadJob) this.c.get(i);
                    if (downloadJob2.messageId == downloadJob.messageId) {
                        if (downloadJob.internalUse && downloadJob.exec == null) {
                            return;
                        }
                        if (downloadJob2.canceled || downloadJob.exec != null) {
                            downloadJob2.canceled = false;
                            Thread thread = this.a;
                            if (thread == null || !thread.isAlive()) {
                                o();
                            }
                            this.c.notify();
                            Publisher.publish(1020, 17, 0);
                            return;
                        }
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.c.add(0, downloadJob);
            Thread thread2 = this.a;
            if (thread2 == null || !thread2.isAlive()) {
                o();
            }
            this.c.notify();
            Publisher.publish(1020, 17, 0);
        }
    }

    public boolean c(long j) {
        synchronized (this.c) {
            for (int i = 0; i < this.c.size(); i++) {
                try {
                    DownloadJob downloadJob = (DownloadJob) this.c.get(i);
                    if (downloadJob.messageId == j) {
                        downloadJob.canceled = true;
                        Publisher.publish(1020, 17, 1, downloadJob.output);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return false;
        }
    }

    public void d() {
        Thread thread = this.a;
        if (thread == null || !thread.isAlive()) {
            o();
        }
        synchronized (this.c) {
            this.c.notify();
        }
    }

    public int i(long j) {
        int nativeFileState = nativeFileState(j);
        if (nativeFileState >= 0) {
            return nativeFileState;
        }
        synchronized (this.c) {
            for (int i = 0; i < this.c.size(); i++) {
                try {
                    DownloadJob downloadJob = (DownloadJob) this.c.get(i);
                    if (downloadJob.messageId == j && !downloadJob.canceled) {
                        return downloadJob.readed;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return -1;
        }
    }

    public void n() {
        this.j = true;
    }

    public void p() {
        this.j = false;
    }

    public void m(int i) {
    }
}
