package net.metaquotes.channels;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import defpackage.am0;
import defpackage.bm0;
import defpackage.bx0;
import defpackage.cf0;
import defpackage.cg1;
import defpackage.cm0;
import defpackage.cy0;
import defpackage.dg1;
import defpackage.eg1;
import defpackage.f20;
import defpackage.f52;
import defpackage.fg1;
import defpackage.fm0;
import defpackage.gg1;
import defpackage.n31;
import defpackage.o40;
import defpackage.om;
import defpackage.pz2;
import defpackage.ty1;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicLong;
import net.metaquotes.channels.SocketChatEngine;
import org.json.JSONObject;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SocketChatEngine implements om {
    private Thread a;
    private Runnable b;
    private final Vector c = new Vector();
    private final HashSet d = new HashSet();
    private final ty1 e;
    private final n31 f;
    private final Context g;
    private final cf0 h;
    private final gg1 i;
    private final pz2 j;
    private final z1 k;
    private final DownloadDispatcher l;
    private final cm0 m;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class Server implements Serializable {
        long ping = Long.MAX_VALUE;
        int id = 0;

        Server() {
        }

        public String toString() {
            if (this.id <= 0) {
                return "msg1.mql5.com:443";
            }
            return "msg" + this.id + ".mql5.com:443";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ty1 {
        a() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            SocketChatEngine.this.i.d(i);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements Runnable {
        final /* synthetic */ long m;
        final /* synthetic */ byte[] n;

        b(long j, byte[] bArr) {
            this.m = j;
            this.n = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!NativeAvatar.setAvatar(this.m, this.n)) {
                SocketChatEngine.this.f.a("Chat", "unable to upload avatar");
                synchronized (SocketChatEngine.this.d) {
                    SocketChatEngine.this.d.remove(Long.valueOf(this.m));
                }
                Publisher.publish(1020, 0, 1, Long.valueOf(this.m));
                Publisher.publish(1020, 2, 0, Long.valueOf(this.m));
                return;
            }
            Bitmap decodeStream = this.n != null ? BitmapFactory.decodeStream(new ByteArrayInputStream(this.n)) : null;
            try {
                if (this.n != null) {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    messageDigest.update(this.n);
                    SocketChatEngine.this.k.b(null, messageDigest.digest(), decodeStream);
                }
            } catch (NoSuchAlgorithmException unused) {
            }
            synchronized (SocketChatEngine.this.d) {
                SocketChatEngine.this.d.remove(Long.valueOf(this.m));
            }
            Publisher.publish(1020, 0, 1, Long.valueOf(this.m));
            Publisher.publish(1020, 2, 0, Long.valueOf(this.m));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class c extends f20 {
        private final long f;
        private final long g;
        private final int h;
        private final f52 i;

        public c(long j, long j2, int i, f52 f52Var) {
            this.f = j;
            this.g = j2;
            this.h = i;
            this.i = f52Var;
        }

        public f52 a() {
            return this.i;
        }

        public long b() {
            return this.f;
        }

        public long c() {
            return this.g;
        }

        public int d() {
            return this.h;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class d extends f20 {
        private final long f;
        private final long g;
        private final f52 h;

        public d(long j, long j2, f52 f52Var) {
            this.f = j;
            this.g = j2;
            this.h = f52Var;
        }

        public f52 a() {
            return this.h;
        }

        public long b() {
            return this.f;
        }

        public long c() {
            return this.g;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class e extends f20 {
        private final int f;
        private final f52 g;

        public e(int i, f52 f52Var) {
            this.f = i;
            this.g = f52Var;
        }

        public f52 a() {
            return this.g;
        }

        public int b() {
            return this.f;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class f extends f20 {
        private final String f;
        private final f52 g;

        public f(String str, f52 f52Var) {
            this.f = str;
            this.g = f52Var;
        }

        public f52 a() {
            return this.g;
        }

        public String b() {
            return this.f;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class g extends f20 {
        private final long f;
        private final boolean g;
        private final f52 h;

        public g(long j, boolean z, f52 f52Var) {
            this.f = j;
            this.g = z;
            this.h = f52Var;
        }

        public f52 a() {
            return this.h;
        }

        public long b() {
            return this.f;
        }

        public boolean c() {
            return this.g;
        }
    }

    public SocketChatEngine(Context context, n31 n31Var, cf0 cf0Var, gg1 gg1Var, z1 z1Var, DownloadDispatcher downloadDispatcher, cm0 cm0Var, pz2 pz2Var) {
        a aVar = new a();
        this.e = aVar;
        this.g = context;
        this.f = n31Var;
        this.h = cf0Var;
        this.i = gg1Var;
        this.k = z1Var;
        this.l = downloadDispatcher;
        this.m = cm0Var;
        this.j = pz2Var;
        this.b = new Runnable() { // from class: fg2
            @Override // java.lang.Runnable
            public final void run() {
                SocketChatEngine.this.D();
            }
        };
        if (context == null) {
            n31Var.a("Chat", "initialization failed");
        } else {
            Publisher.subscribe(1033, aVar);
        }
    }

    private void A(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        UploadJob uploadJob = new UploadJob();
        uploadJob.exec = runnable;
        s(uploadJob);
    }

    private void B() {
        Thread thread = this.a;
        if (thread == null || !thread.isAlive()) {
            Thread thread2 = new Thread(this.b);
            this.a = thread2;
            thread2.setName("Chat Uploader");
            this.a.start();
        }
    }

    private boolean C(UploadJob uploadJob) {
        Runnable runnable = uploadJob.exec;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (uploadJob.input == null) {
            return false;
        }
        long j = uploadJob.messageId;
        String b2 = this.m.b();
        String str = b2 + uploadJob.getFileName();
        try {
            try {
                if (j == 0) {
                    this.f.a("Chat", "File upload error");
                    try {
                        new File(str).delete();
                        uploadJob.input.close();
                        return false;
                    } catch (IOException unused) {
                        this.f.a("Chat", "Error closing file descriptor");
                        return false;
                    }
                }
                if (uploadJob.writeToDisk) {
                    v(uploadJob.input, uploadJob.size, b2 + uploadJob.getFileName());
                }
                if (uploadJob.compress && u(str, uploadJob.size, uploadJob.mime)) {
                    long e2 = fm0.e(str);
                    if (e2 > 0) {
                        uploadJob.size = (int) e2;
                    }
                }
                y(uploadJob.messageId, b2 + uploadJob.getFileName());
                AtomicLong atomicLong = bm0.a;
                atomicLong.set(uploadJob.messageId);
                long nativeFileUpload = nativeFileUpload(uploadJob, str, am0.a(this.g));
                atomicLong.compareAndSet(uploadJob.messageId, nativeFileUpload);
                if (nativeFileUpload < 0) {
                    this.f.a("Chat", "File upload error");
                    Publisher.publish(1020, 17, (int) nativeFileUpload);
                    uploadJob.input.close();
                    atomicLong.compareAndSet(nativeFileUpload, 0L);
                    try {
                        new File(str).delete();
                        uploadJob.input.close();
                        return true;
                    } catch (IOException unused2) {
                        this.f.a("Chat", "Error closing file descriptor");
                        return true;
                    }
                }
                ChatMessage messagesGetById = messagesGetById(nativeFileUpload);
                if (messagesGetById != null) {
                    for (MessageAttachment messageAttachment : messagesGetById.getAttachments()) {
                        if (messageAttachment.isImage()) {
                            File b3 = this.h.b(messageAttachment);
                            File file = new File(str);
                            if (b3 == null || !b3.exists()) {
                                if (b3 != null) {
                                    file.renameTo(b3);
                                }
                            }
                        }
                    }
                }
                bm0.a.compareAndSet(nativeFileUpload, 0L);
                try {
                    new File(str).delete();
                    uploadJob.input.close();
                } catch (IOException unused3) {
                    this.f.a("Chat", "Error closing file descriptor");
                }
                return true;
            } catch (IOException unused4) {
                new File(str).delete();
                uploadJob.input.close();
                return false;
            } catch (Throwable th) {
                try {
                    new File(str).delete();
                    uploadJob.input.close();
                } catch (IOException unused5) {
                    this.f.a("Chat", "Error closing file descriptor");
                }
                throw th;
            }
        } catch (IOException unused6) {
            this.f.a("Chat", "Error closing file descriptor");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        UploadJob uploadJob;
        while (true) {
            long nativeBeginFile = nativeBeginFile();
            synchronized (this.c) {
                int i = 0;
                while (true) {
                    try {
                        if (i >= this.c.size()) {
                            uploadJob = null;
                            break;
                        }
                        uploadJob = (UploadJob) this.c.get(i);
                        if (uploadJob != null && uploadJob.messageId == nativeBeginFile) {
                            break;
                        } else {
                            i++;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (uploadJob == null) {
                    nativeCloseUploads();
                    this.a = null;
                    return;
                }
            }
            if (C(uploadJob)) {
                synchronized (this.c) {
                    this.c.removeElement(uploadJob);
                    nativeEndFile(uploadJob.messageId);
                    Publisher.publish(1020, 4, 0);
                }
            }
        }
    }

    private native boolean inviteUserToGroup(long j, long j2);

    private native ChatMessage messagesGetById(long j);

    private native long nativeBeginFile();

    private static native boolean nativeBlurImage(int[] iArr, int i, int i2);

    private native boolean nativeChatClose(long j, boolean z);

    private native void nativeCloseDownloads();

    private native void nativeCloseUploads();

    private native void nativeEndFile(long j);

    private native long nativeFileUpload(UploadJob uploadJob, String str, int i);

    private static native long nativeFirstUnreadMessageId(long j);

    private static native int nativeFirstUnreadMessagePosition(long j);

    private static native boolean nativeIsDialogReaded(long j);

    private static native int nativeLastReaded(long j);

    private native long nativePostFile(long j, long j2, String str, int i, boolean z);

    private native boolean nativePreviewChannel(long j, String str, String str2, String str3, int i);

    public static native String nativeToken();

    private void s(UploadJob uploadJob) {
        if (uploadJob == null) {
            return;
        }
        synchronized (this.c) {
            try {
                this.c.add(uploadJob);
                Thread thread = this.a;
                if (thread != null) {
                    if (!thread.isAlive()) {
                    }
                    this.c.notify();
                }
                B();
                this.c.notify();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Bitmap t(Bitmap bitmap) {
        Bitmap.Config config;
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width >= 256 || height >= 256 || (config = bitmap.getConfig()) == null) {
            return bitmap;
        }
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return !nativeBlurImage(iArr, width, height) ? bitmap : Bitmap.createBitmap(iArr, 0, width, width, height, config);
    }

    private boolean u(String str, int i, String str2) {
        boolean a2 = o40.a(str, i, str2);
        if (!a2) {
            this.f.a("Chat", "File compress error");
        }
        return a2;
    }

    private void w(long j, int i, File file, boolean z) {
        DownloadJob downloadJob = new DownloadJob();
        downloadJob.output = file;
        downloadJob.messageId = j;
        downloadJob.size = i;
        downloadJob.internalUse = z;
        downloadJob.readed = (int) new File(this.m.b() + downloadJob.getFileName()).length();
        this.l.b(downloadJob);
    }

    public static String x(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("token", str2);
            }
            jSONObject.put("mt", 5);
            jSONObject.put("metaquotes_id", str);
            jSONObject.put("timestamp", System.currentTimeMillis() / 1000);
            jSONObject.put("mt_flags", 0);
            jSONObject.put("mt_permissions", 0);
            jSONObject.put("client", 0);
            return new String(Base64.encode(CryptUtil.a(jSONObject.toString(), 2), 0));
        } catch (Exception unused) {
            return null;
        }
    }

    private void y(long j, String str) {
        int[] iArr = new int[2];
        Bitmap c2 = cy0.c(str, fg1.a(this.g), iArr);
        if (c2 != null) {
            this.j.a(Long.valueOf(j), c2);
        }
        dg1 g2 = this.i.g(j, t(cy0.c(str, ChatMessage.IS_IMAGE, iArr)), iArr, false);
        if (g2 != null) {
            g2.c = c2 != null;
            Publisher.publish(1020, 17, 2, Long.valueOf(j));
        }
    }

    private FileInputStream z(Uri uri, Context context) {
        if (context != null && uri != null) {
            try {
                return new FileInputStream(context.getContentResolver().openFileDescriptor(uri, "r").getFileDescriptor());
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // defpackage.om
    public boolean a(ChatDialog chatDialog) {
        if (chatDialog == null) {
            return false;
        }
        return nativePreviewChannel(chatDialog.id, chatDialog.name, chatDialog.description, chatDialog.links, chatDialog.totalUsers);
    }

    @Override // defpackage.om
    public int b(long j) {
        return nativeLastReaded(j);
    }

    @Override // defpackage.om
    public native boolean baseInitialize(String str, String str2, String str3, String str4);

    @Override // defpackage.om
    public long c(long j) {
        return nativeFirstUnreadMessageId(j);
    }

    @Override // defpackage.om
    public native int connect(String str);

    @Override // defpackage.om
    public native int connectionState();

    @Override // defpackage.om
    public native long currentUserId();

    @Override // defpackage.om
    public native ChatUser currentUserRecord();

    @Override // defpackage.om
    public List d() {
        ArrayList arrayList = new ArrayList();
        nativeGetBannedUsers(arrayList);
        return arrayList;
    }

    @Override // defpackage.om
    public native ChatDialog dialog(int i);

    @Override // defpackage.om
    public native ChatDialog dialogById(long j);

    @Override // defpackage.om
    public native String dialogSubTitle(long j);

    @Override // defpackage.om
    public native ChatUser dialogUser(long j, int i, int[] iArr);

    @Override // defpackage.om
    public native int dialogUsersCount(long j);

    @Override // defpackage.om
    public native int dialogsCount();

    @Override // defpackage.om
    public native void disconnect();

    @Override // defpackage.om
    public byte[] e(eg1 eg1Var, byte[] bArr, int[] iArr) {
        return nativeMiniature(eg1Var.ordinal(), bArr, iArr);
    }

    @Override // defpackage.om
    public dg1 f(MessageAttachment messageAttachment) {
        dg1 e2;
        Bitmap bitmap = null;
        if (messageAttachment == null) {
            return null;
        }
        synchronized (this.i) {
            try {
                e2 = this.i.e(messageAttachment.getId());
                boolean z = true;
                if (e2 == null) {
                    int[] iArr = new int[2];
                    byte[] e3 = e(eg1.Attachment, messageAttachment.getFileHash(), iArr);
                    dg1 dg1Var = new dg1();
                    dg1Var.a = messageAttachment.getId();
                    if (e3 != null) {
                        bitmap = BitmapFactory.decodeByteArray(e3, 0, e3.length);
                    }
                    dg1Var.b = bitmap;
                    dg1Var.b = t(bitmap);
                    dg1Var.d = iArr[0];
                    dg1Var.e = iArr[1];
                    this.i.a(messageAttachment.getId(), dg1Var);
                    e2 = dg1Var;
                }
                if (this.j.c(Long.valueOf(messageAttachment.getId())) == null) {
                    z = false;
                }
                e2.c = z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return e2;
    }

    @Override // defpackage.om
    public final native void filter(String str);

    @Override // defpackage.om
    public final native long filteredCount();

    @Override // defpackage.om
    public final native ChatMessage filteredGet(long j);

    @Override // defpackage.om
    public native long findPositionInFilterById(long j);

    @Override // defpackage.om
    public boolean g(long j) {
        if (j > 0) {
            this.l.c(j);
        } else {
            synchronized (this.c) {
                for (int i = 0; i < this.c.size(); i++) {
                    try {
                        UploadJob uploadJob = (UploadJob) this.c.get(i);
                        if (uploadJob.messageId == j) {
                            uploadJob.canceled = true;
                            this.c.remove(uploadJob);
                            Publisher.publish(1020, 17, 1, null);
                            return true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.om
    public void h(long j, byte[] bArr) {
        synchronized (this.d) {
            this.d.add(Long.valueOf(j));
            Publisher.publish(1020, 0, 1, null);
        }
        A(new b(j, bArr));
    }

    @Override // defpackage.om
    public native boolean hasToken();

    @Override // defpackage.om
    public int i(long j) {
        return nativeFirstUnreadMessagePosition(j);
    }

    @Override // defpackage.om
    public native boolean inviteAccessUserToGroup(long j, long j2, long j3);

    public native boolean isCompletedComposite();

    public native boolean isCompositeInProcess();

    @Override // defpackage.om
    public int j(String str) {
        int state = ConnectionState.getState();
        if (state != 0) {
            if (state == 1) {
                return 3;
            }
            if (state != 2 && state != 3) {
                return 2;
            }
        }
        return hasToken() ? 1 : 2;
    }

    @Override // defpackage.om
    public ChatMessage k(long j) {
        return messagesGetById(j);
    }

    @Override // defpackage.om
    public void l(long j, int i, File file) {
        w(j, i, file, false);
    }

    @Override // defpackage.om
    public long m(long j, long j2, Uri uri, int i) {
        Context context = this.g;
        if (context == null) {
            return -1L;
        }
        FileInputStream z = z(uri, context);
        String c2 = fm0.c(uri, this.g);
        int d2 = (int) fm0.d(uri, this.g);
        String c3 = cg1.c(uri, this.g);
        if (z == null || d2 <= 0 || currentUserId() == 0) {
            return -1L;
        }
        boolean z2 = c3 != null && c3.startsWith("image/");
        UploadJob uploadJob = new UploadJob();
        uploadJob.input = z;
        uploadJob.messageId = nativePostFile(j, j2, c2, d2, z2);
        uploadJob.size = d2;
        uploadJob.flags = i;
        uploadJob.mime = c3;
        String b2 = this.m.b();
        if (v(uploadJob.input, uploadJob.size, b2 + uploadJob.getFileName())) {
            uploadJob.writeToDisk = false;
            y(uploadJob.messageId, b2 + uploadJob.getFileName());
        }
        s(uploadJob);
        return uploadJob.messageId;
    }

    public final native long messagesCount();

    @Override // defpackage.om
    public final native long messagesCount(long j);

    @Override // defpackage.om
    public final native ChatMessage messagesGet(long j, int i);

    @Override // defpackage.om
    public native boolean nativeAccessSet(long j, long j2, int i);

    @Override // defpackage.om
    public native int nativeAuthorize(String str);

    @Override // defpackage.om
    public native boolean nativeChatUpdate(long j, String str, boolean z, boolean z2, boolean z3, String str2, String str3, String str4, int i);

    @Override // defpackage.om
    public native boolean nativeDelMessage(long j, long j2);

    @Override // defpackage.om
    public native int nativeDeleteChat(long j);

    @Override // defpackage.om
    public native boolean nativeDeleteChatUser(long j, long j2);

    @Override // defpackage.om
    public native boolean nativeDialogMarkAsReaded(long j, boolean z);

    @Override // defpackage.om
    public native boolean nativeDialogMute(long j, boolean z);

    @Override // defpackage.om
    public native void nativeDialogSyncUsers(long j, boolean z);

    @Override // defpackage.om
    public native byte[] nativeEnrichGet(long j, byte[] bArr);

    @Override // defpackage.om
    public native boolean nativeFriendsGet(int i, List<ChatUser> list);

    public native boolean nativeGetBannedUsers(List<ChatUser> list);

    @Override // defpackage.om
    public native List<Object> nativeGetDialogs(boolean z);

    @Override // defpackage.om
    public native List<bx0> nativeGetMessages(long j, int i);

    @Override // defpackage.om
    public native ChatDialog[] nativeGetRecommendedChannels(int i);

    @Override // defpackage.om
    public native boolean nativeInvalidateChat();

    @Override // defpackage.om
    public native List<bx0> nativeLoadHistoryMessages(long j, long j2, int i);

    @Override // defpackage.om
    public native boolean nativeLoadMessages(long j, boolean z);

    @Override // defpackage.om
    public native List<bx0> nativeLoadNewMessages(long j, long j2);

    @Override // defpackage.om
    public native boolean nativeLogout();

    @Override // defpackage.om
    public native List<ChatMessage> nativeMessagesSearch(String str, boolean z);

    public native byte[] nativeMiniature(int i, byte[] bArr, int[] iArr);

    public native DialogItem[] nativeMkViewIndex(boolean z);

    @Override // defpackage.om
    public native boolean nativePostMessage(long j, long j2, String str, long[] jArr, long j3);

    @Override // defpackage.om
    public native void nativeReconnect();

    @Override // defpackage.om
    public native boolean nativeSearch(String str, List<ChatUser> list);

    @Override // defpackage.om
    public native boolean nativeSearchChannels(String str, List<ChatDialog> list);

    @Override // defpackage.om
    public native boolean nativeSearchChatsLocal(String str, List<ChatDialog> list);

    @Override // defpackage.om
    public native boolean nativeSendMessages();

    @Override // defpackage.om
    public native boolean nativeSetClientInfo(long j, long j2, int i, int i2, long j3, int i3, int i4);

    @Override // defpackage.om
    public native void nativeSetLanguage(String str);

    @Override // defpackage.om
    public native boolean nativeSetUserBanned(long j, boolean z);

    @Override // defpackage.om
    public native boolean nativeSync();

    @Override // defpackage.om
    public native boolean nativeTick();

    @Override // defpackage.om
    public native long newGroupChat(String str, String str2, boolean z, boolean z2, boolean z3, long[] jArr, long[] jArr2, String str3, String str4, int i);

    @Override // defpackage.om
    public native long newPrivateChat(long j);

    @Override // defpackage.om
    public native void pingOnStart();

    @Override // defpackage.om
    public native long pingToServer(String str);

    @Override // defpackage.om
    public native boolean resetCompletedComposite();

    @Override // defpackage.om
    public native void saveCaches();

    @Override // defpackage.om
    public native void setCurrentDialog(long j);

    @Override // defpackage.om
    public final native long unreadTotal(long j);

    @Override // defpackage.om
    public native ChatUser userById(long j);

    @Override // defpackage.om
    public native String userName(long j);

    public boolean v(FileInputStream fileInputStream, int i, String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            try {
                if (fm0.a(fileInputStream, fileOutputStream, i)) {
                    fileOutputStream.close();
                    return true;
                }
                this.f.a("Chat", "File upload error");
                fileOutputStream.close();
                return false;
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }
}
