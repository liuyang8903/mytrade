package net.metaquotes.channels;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import defpackage.af2;
import defpackage.bh0;
import defpackage.cm1;
import defpackage.cp0;
import defpackage.dm1;
import defpackage.du;
import defpackage.e82;
import defpackage.f30;
import defpackage.fn;
import defpackage.g81;
import defpackage.gn;
import defpackage.h81;
import defpackage.hc1;
import defpackage.ih0;
import defpackage.kd3;
import defpackage.l4;
import defpackage.ld;
import defpackage.om2;
import defpackage.ou;
import defpackage.qg2;
import defpackage.sc2;
import defpackage.tm2;
import defpackage.wn;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.SocketChatEngine;
import net.metaquotes.channels.e2;
import okio.Segment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class e2 {
    private static final Object m = new Object();
    private final gn a;
    private final Context b;
    private final l4 c;
    private final DownloadDispatcher d;
    private final ih0 e;
    private final a2 f;
    private final kd3 g;
    private final b1 h;
    private final h81 i;
    private final d1 j;
    private final e82 k;
    private final Handler l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Runnable {
        final /* synthetic */ ChatDialog m;

        a(ChatDialog chatDialog) {
            this.m = chatDialog;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean nativeAccessSet = e2.this.a.nativeAccessSet(this.m.id, e2.this.D(), 0);
            if (!nativeAccessSet) {
                e2.this.i.a("Chat", "unable to subscribe to channel");
            }
            Publisher.publish(1020, 23, nativeAccessSet ? 1 : 0, Long.valueOf(this.m.id));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements Runnable {
        final /* synthetic */ ChatDialog m;
        final /* synthetic */ long n;

        b(ChatDialog chatDialog, long j) {
            this.m = chatDialog;
            this.n = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e2.this.a.nativeDelMessage(this.m.id, this.n)) {
                return;
            }
            Publisher.publish(1020, 24, -9);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements af2 {
        final /* synthetic */ byte[] a;
        final /* synthetic */ long b;
        final /* synthetic */ af2 c;

        c(byte[] bArr, long j, af2 af2Var) {
            this.a = bArr;
            this.b = j;
            this.c = af2Var;
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            af2 af2Var = this.c;
            if (af2Var != null) {
                af2Var.b(exc);
            }
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr) {
            Bitmap decodeByteArray;
            if (bArr != null) {
                try {
                    decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                    e2.this.g.a(Arrays.toString(this.a), decodeByteArray);
                    Publisher.publish(1020, 39, 0, Long.valueOf(this.b));
                } catch (Exception e) {
                    af2 af2Var = this.c;
                    if (af2Var != null) {
                        af2Var.b(e);
                        return;
                    }
                    return;
                }
            } else {
                decodeByteArray = null;
            }
            af2 af2Var2 = this.c;
            if (af2Var2 != null) {
                af2Var2.a(decodeByteArray);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements Runnable {
        final /* synthetic */ long m;
        final /* synthetic */ String n;
        final /* synthetic */ boolean o;
        final /* synthetic */ boolean p;
        final /* synthetic */ boolean q;
        final /* synthetic */ String r;
        final /* synthetic */ String s;
        final /* synthetic */ String t;
        final /* synthetic */ int u;

        d(long j, String str, boolean z, boolean z2, boolean z3, String str2, String str3, String str4, int i) {
            this.m = j;
            this.n = str;
            this.o = z;
            this.p = z2;
            this.q = z3;
            this.r = str2;
            this.s = str3;
            this.t = str4;
            this.u = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            e2.this.a.nativeChatUpdate(this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class e implements af2 {
        final /* synthetic */ af2 a;

        e(af2 af2Var) {
            this.a = af2Var;
        }

        public static /* synthetic */ void c(af2 af2Var) {
            if (af2Var != null) {
                af2Var.a(Boolean.FALSE);
            }
        }

        public static /* synthetic */ void d(af2 af2Var, Boolean bool) {
            if (af2Var != null) {
                af2Var.a(bool);
            }
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            Handler handler = e2.this.l;
            final af2 af2Var = this.a;
            handler.post(new Runnable() { // from class: net.metaquotes.channels.f2
                @Override // java.lang.Runnable
                public final void run() {
                    e2.e.c(af2.this);
                }
            });
        }

        @Override // defpackage.af2
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void a(final Boolean bool) {
            Handler handler = e2.this.l;
            final af2 af2Var = this.a;
            handler.post(new Runnable() { // from class: net.metaquotes.channels.g2
                @Override // java.lang.Runnable
                public final void run() {
                    e2.e.d(af2.this, bool);
                }
            });
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class f {
        public int a = 0;
        public long b = 0;
        public String c;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface g {
        void a(PushMessage pushMessage, boolean z);
    }

    public e2(Context context, gn gnVar, l4 l4Var, DownloadDispatcher downloadDispatcher, ih0 ih0Var, a2 a2Var, kd3 kd3Var, b1 b1Var, cp0 cp0Var, h81 h81Var, d1 d1Var) {
        e82 e82Var = new e82() { // from class: sn1
            @Override // defpackage.e82
            public final void a(int i, int i2, Object obj) {
                e2.this.A0(i, i2, obj);
            }
        };
        this.k = e82Var;
        this.l = new Handler();
        this.b = context;
        this.c = l4Var;
        this.d = downloadDispatcher;
        this.e = ih0Var;
        this.a = gnVar;
        this.f = a2Var;
        this.g = kd3Var;
        this.h = b1Var;
        this.i = h81Var;
        this.j = d1Var;
        fn.d(this);
        g1();
        p0(cp0Var);
        Publisher.subscribe(1034, e82Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(int i, int i2, Object obj) {
        f30 f30Var = new f30();
        f30Var.a = 27;
        r(f30Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(long j, g gVar, PushMessage pushMessage) {
        if (K0() != 2) {
            ChatDialog dialogById = this.a.dialogById(j);
            gVar.a(pushMessage, (dialogById == null || !dialogById.hasPermissionWriter() || dialogById.isMql5SystemUser()) ? false : true);
        }
    }

    private void F0(final long j, final byte[] bArr, final af2 af2Var) {
        Z0(new Runnable() { // from class: mn1
            @Override // java.lang.Runnable
            public final void run() {
                e2.this.z0(j, bArr, af2Var);
            }
        });
    }

    public static String S0(String str) {
        byte[] bArr = new byte[51];
        int i = 0;
        int i2 = 0;
        while (i < 102) {
            try {
                int digit = Character.digit("4164766572746973696e6735637265656e7361766572357570706f7274734578706572696d656e74616c4d656469615031616e".charAt(i), 16) << 4;
                int i3 = i + 1;
                if (i3 >= 102) {
                    throw new IndexOutOfBoundsException();
                }
                i += 2;
                bArr[i2] = (byte) ((Character.digit("4164766572746973696e6735637265656e7361766572357570706f7274734578706572696d656e74616c4d656469615031616e".charAt(i3), 16) | digit) & 255);
                i2++;
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            messageDigest.update(bArr);
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                sb.append(String.format("%02x", Integer.valueOf(b2 & 255)));
            }
            MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
            messageDigest2.update(sb.toString().getBytes());
            byte[] digest2 = messageDigest2.digest();
            sb.setLength(0);
            for (byte b3 : digest2) {
                sb.append(String.format("%02x", Integer.valueOf(b3 & 255)));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused2) {
            return null;
        }
    }

    private boolean U0(long j, ChatDialog chatDialog, String str, long[] jArr, Long l) {
        if (chatDialog == null || TextUtils.isEmpty(str)) {
            return false;
        }
        if (D() == 0) {
            return false;
        }
        f30 f30Var = new f30();
        f30Var.c = str;
        f30Var.b = chatDialog.id;
        f30Var.a = 6;
        this.a.nativePostMessage(j, f30Var.b, f30Var.c, jArr, l != null ? l.longValue() : 0L);
        r(f30Var);
        return true;
    }

    private void Z0(Runnable runnable) {
        r(new qg2(runnable));
    }

    private String e0(boolean z) {
        return z ? "Databases have been initialized successfully." : "Databases initialization failed.";
    }

    private long[] j1(List list) {
        if (list == null) {
            return null;
        }
        long[] jArr = new long[list.size()];
        for (int i = 0; i < list.size(); i++) {
            jArr[i] = ((Long) list.get(i)).longValue();
        }
        return jArr;
    }

    private Bitmap o0(long j, String str, byte[] bArr, boolean z) {
        Bitmap bitmap;
        if (TextUtils.isEmpty(str) && bArr == null) {
            return null;
        }
        z1 d2 = this.f.d(str, bArr, z);
        if (d2 != null && (bitmap = d2.a) != null) {
            return bitmap;
        }
        r(new bh0(str, j, bArr));
        return null;
    }

    private void p0(cp0 cp0Var) {
        String a2 = cp0Var.a();
        if (a2 == null) {
            this.i.a("Chat", "Can't initialize databases. Config path is null.");
            return;
        }
        try {
            this.i.a("Chat", e0(this.a.baseInitialize(a2 + "chat.dat", a2 + "dialogs.dat", a2 + "friends.dat", a2 + "miniatures.dat")));
        } catch (UnsatisfiedLinkError e2) {
            this.i.a("Chat", "Can't initialize databases: " + e2.getMessage());
        }
    }

    public static Bitmap s(Context context, Uri uri) {
        if (context != null && uri != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                ld.a(uri, context, options);
                if (options.outWidth > 0 && options.outHeight > 0) {
                    options.inSampleSize = t(options, Segment.SIZE, Segment.SIZE);
                    options.inJustDecodeBounds = false;
                    return ld.a(uri, context, options);
                }
                return null;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    private String s0(List list) {
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                sb.append(((URI) list.get(i)).toString());
                if (i != list.size() - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    private static int t(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        while (true) {
            if (i3 < i2 * 2 && i4 < i * 2) {
                break;
            }
            i3 /= 2;
            i4 /= 2;
            if (i3 == 0 || i4 == 0) {
                break;
            }
            i5++;
        }
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(final af2 af2Var, final List list) {
        if (af2Var != null) {
            this.l.post(new Runnable() { // from class: jn1
                @Override // java.lang.Runnable
                public final void run() {
                    af2.this.a(list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(wn wnVar, List list, List list2, Bitmap bitmap) {
        long newGroupChat = this.a.newGroupChat(wnVar.e(), wnVar.a(), true, wnVar.f(), false, j1(list), j1(list2), s0(wnVar.d()), wnVar.b(), ou.a(wnVar.c()));
        if (newGroupChat <= 0) {
            Publisher.publish(1020, 18, (int) newGroupChat, null);
        } else {
            c1(newGroupChat, bitmap);
            Publisher.publish(1020, 18, 0, J(newGroupChat));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(du duVar, List list, List list2, Bitmap bitmap) {
        long newGroupChat = this.a.newGroupChat(duVar.d(), duVar.a(), false, duVar.f(), duVar.e(), j1(list), j1(list2), s0(duVar.c()), null, ou.a(duVar.b()));
        if (newGroupChat <= 0) {
            Publisher.publish(1020, 18, (int) newGroupChat, null);
        } else {
            c1(newGroupChat, bitmap);
            Publisher.publish(1020, 18, 0, J(newGroupChat));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(ChatDialog chatDialog) {
        this.a.nativeDialogMarkAsReaded(chatDialog.id, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x0(dm1 dm1Var, byte[] bArr, af2 af2Var) {
        byte[] e2 = this.a.e(dm1Var, bArr, new int[2]);
        if (e2 == null || af2Var == null) {
            if (af2Var != null) {
                af2Var.b(null);
            }
        } else {
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(e2, 0, e2.length);
            this.g.a(Arrays.toString(bArr), decodeByteArray);
            af2Var.a(decodeByteArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0(final af2 af2Var, final ChatDialog[] chatDialogArr) {
        if (af2Var != null) {
            this.l.post(new Runnable() { // from class: kn1
                @Override // java.lang.Runnable
                public final void run() {
                    af2.this.a(chatDialogArr);
                }
            });
        }
    }

    private byte[] z(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] byteArray = bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream) ? byteArrayOutputStream.toByteArray() : null;
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z0(long j, byte[] bArr, af2 af2Var) {
        try {
            byte[] nativeEnrichGet = this.a.nativeEnrichGet(j, bArr);
            if (af2Var != null) {
                af2Var.a(nativeEnrichGet);
            }
        } catch (Exception e2) {
            if (af2Var != null) {
                af2Var.b(e2);
            }
        }
    }

    public boolean A(final wn wnVar, final Bitmap bitmap, final List list, final List list2) {
        if (wnVar == null || TextUtils.isEmpty(wnVar.e())) {
            return false;
        }
        Z0(new Runnable() { // from class: rn1
            @Override // java.lang.Runnable
            public final void run() {
                e2.this.u0(wnVar, list, list2, bitmap);
            }
        });
        return true;
    }

    public boolean B(final du duVar, final Bitmap bitmap, final List list, final List list2) {
        if (duVar == null || TextUtils.isEmpty(duVar.d())) {
            return false;
        }
        Z0(new Runnable() { // from class: nn1
            @Override // java.lang.Runnable
            public final void run() {
                e2.this.v0(duVar, list, list2, bitmap);
            }
        });
        return true;
    }

    public final String C() {
        ChatUser currentUserRecord = this.a.currentUserRecord();
        if (currentUserRecord == null) {
            return null;
        }
        return currentUserRecord.login;
    }

    public final int C0(long j) {
        return this.a.b(j);
    }

    public final long D() {
        return this.a.currentUserId();
    }

    public synchronized void D0(ChatDialog chatDialog) {
        if (chatDialog != null) {
            try {
                if (!TextUtils.isEmpty(chatDialog.avatar) || chatDialog.avatarHash != null) {
                    r(new bh0(chatDialog.avatar, chatDialog.id, chatDialog.avatarHash));
                }
            } finally {
            }
        }
    }

    public final ChatUser E() {
        ChatUser currentUserRecord = this.a.currentUserRecord();
        if (currentUserRecord == null) {
            return null;
        }
        return new ChatUser(currentUserRecord.id, currentUserRecord.login, currentUserRecord.name, currentUserRecord.avatar, currentUserRecord.flags);
    }

    public void E0(ChatUser chatUser) {
        if (chatUser == null || TextUtils.isEmpty(chatUser.avatar)) {
            return;
        }
        r(new bh0(chatUser.avatar, chatUser.id, null));
    }

    public boolean F(ChatDialog chatDialog) {
        if (chatDialog == null) {
            return false;
        }
        f30 f30Var = new f30();
        f30Var.b = chatDialog.id;
        f30Var.a = 14;
        r(f30Var);
        return true;
    }

    public boolean G(ChatDialog chatDialog, ChatUser chatUser) {
        if (chatDialog == null || chatUser == null) {
            return false;
        }
        f30 f30Var = new f30();
        f30Var.b = chatDialog.id;
        f30Var.d = chatUser.id;
        f30Var.a = 14;
        r(f30Var);
        return true;
    }

    public void G0(long j, long j2, int i, af2 af2Var) {
        r(new SocketChatEngine.c(j, j2, i, af2Var));
    }

    public boolean H(ChatDialog chatDialog, long j) {
        if (chatDialog == null || D() == 0) {
            return false;
        }
        Z0(new b(chatDialog, j));
        return true;
    }

    public boolean H0(ChatDialog chatDialog) {
        if (chatDialog == null) {
            return false;
        }
        f30 f30Var = new f30();
        f30Var.b = chatDialog.id;
        f30Var.a = 5;
        r(f30Var);
        return true;
    }

    public ChatDialog I(int i) {
        return this.a.dialog(i);
    }

    public boolean I0(ChatDialog chatDialog) {
        if (chatDialog == null) {
            return false;
        }
        f30 f30Var = new f30();
        f30Var.b = chatDialog.id;
        f30Var.a = 4;
        r(f30Var);
        return true;
    }

    public ChatDialog J(long j) {
        return this.a.dialogById(j);
    }

    public void J0(long j, long j2, af2 af2Var) {
        r(new SocketChatEngine.d(j, j2, af2Var));
    }

    public boolean K(final ChatDialog chatDialog) {
        if (chatDialog == null) {
            return true;
        }
        if (chatDialog.unreadCount > 0) {
            this.c.b(new sc2().a(chatDialog.type));
        }
        boolean nativeDialogMarkAsReaded = this.a.nativeDialogMarkAsReaded(chatDialog.id, true);
        if (nativeDialogMarkAsReaded) {
            Z0(new Runnable() { // from class: qn1
                @Override // java.lang.Runnable
                public final void run() {
                    e2.this.w0(chatDialog);
                }
            });
        }
        return nativeDialogMarkAsReaded;
    }

    public final int K0() {
        return this.a.j(C());
    }

    public boolean L(ChatDialog chatDialog, boolean z) {
        if (chatDialog == null) {
            return true;
        }
        f30 f30Var = new f30();
        f30Var.b = chatDialog.id;
        f30Var.e = z ? 1 : 0;
        f30Var.a = 26;
        r(f30Var);
        return true;
    }

    public final boolean L0() {
        f30 f30Var = new f30();
        f30Var.a = 9;
        r(f30Var);
        return true;
    }

    public String M(long j) {
        return this.a.dialogSubTitle(j);
    }

    public final long M0(long j) {
        return this.a.messagesCount(j);
    }

    public void N(long j) {
        f30 f30Var = new f30();
        f30Var.a = 20;
        f30Var.b = j;
        r(f30Var);
    }

    public final ChatMessage N0(long j, int i) {
        return this.a.messagesGet(j, i);
    }

    public ChatUser O(long j, int i, int[] iArr) {
        return this.a.dialogUser(j, i, iArr);
    }

    public List O0(String str, boolean z) {
        List nativeMessagesSearch = this.a.nativeMessagesSearch(str, z);
        return nativeMessagesSearch != null ? nativeMessagesSearch : new ArrayList();
    }

    public int P(long j) {
        return this.a.dialogUsersCount(j);
    }

    public void P0() {
        this.d.n();
        this.h.f();
        this.j.k(true);
        if (this.a.hasToken()) {
            final gn gnVar = this.a;
            Objects.requireNonNull(gnVar);
            Z0(new Runnable() { // from class: pn1
                @Override // java.lang.Runnable
                public final void run() {
                    gn.this.pingOnStart();
                }
            });
        }
    }

    public int Q() {
        return this.a.dialogsCount();
    }

    public void Q0() {
        this.d.p();
        this.h.h();
        this.j.k(false);
        this.d.m(0);
    }

    public boolean R(String str, List list) {
        return this.a.nativeSearchChatsLocal(str, list);
    }

    public void R0(ChatUser chatUser) {
        if (chatUser == null) {
            return;
        }
        f30 f30Var = new f30();
        f30Var.d = chatUser.id;
        f30Var.a = 13;
        r(f30Var);
    }

    public void S(long j, int i, File file) {
        this.a.l(j, i, file);
    }

    public void T(String str) {
        this.a.filter(str);
    }

    public boolean T0(ChatDialog chatDialog, Uri uri) {
        if (chatDialog != null && uri != null && this.b != null) {
            this.c.b(new tm2().a(chatDialog.type, true));
            if (this.a.m(0L, chatDialog.id, uri, 0) > 0) {
                return true;
            }
        }
        return false;
    }

    public final long U() {
        return this.a.filteredCount();
    }

    public final ChatMessage V(long j) {
        return this.a.filteredGet(j);
    }

    public boolean V0(ChatDialog chatDialog, String str, List list, Long l) {
        if (chatDialog == null) {
            return false;
        }
        List arrayList = list == null ? new ArrayList() : list;
        this.c.b(new tm2().a(chatDialog.type, !arrayList.isEmpty()));
        long currentTimeMillis = System.currentTimeMillis();
        long[] jArr = new long[arrayList.size()];
        int i = 0;
        while (i < arrayList.size()) {
            jArr[i] = this.a.m(currentTimeMillis, chatDialog.id, (Uri) arrayList.get(i), (!TextUtils.isEmpty(str) || i < arrayList.size() - 1) ? 1 : 0);
            i++;
        }
        return U0(currentTimeMillis, chatDialog, str, jArr, l);
    }

    public long W(long j) {
        return this.a.findPositionInFilterById(j);
    }

    public boolean W0(ChatDialog chatDialog) {
        ChatUser E = E();
        if (chatDialog == null || chatDialog.permissions != 0 || E == null) {
            return false;
        }
        return this.a.a(chatDialog);
    }

    public void X(ChatDialog chatDialog, ChatMessage chatMessage) {
        if (chatDialog == null || chatMessage == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < chatMessage.getAttachments().size(); i++) {
            File b2 = this.e.b(chatMessage.getAttachments().get(i));
            if (b2 != null) {
                arrayList.add(Uri.fromFile(b2));
            }
        }
        QuoteMessageTag quoteMessageTag = (QuoteMessageTag) hc1.a(chatMessage.getTags(), QuoteMessageTag.class);
        ChatMessage k0 = quoteMessageTag != null ? k0(quoteMessageTag.getMessageId()) : null;
        V0(chatDialog, chatMessage.payload, arrayList, k0 != null ? Long.valueOf(k0.id) : null);
    }

    public void X0() {
        final gn gnVar = this.a;
        Objects.requireNonNull(gnVar);
        Z0(new Runnable() { // from class: on1
            @Override // java.lang.Runnable
            public final void run() {
                gn.this.nativeReconnect();
            }
        });
    }

    public Bitmap Y(ChatDialog chatDialog, boolean z) {
        if (chatDialog == null) {
            return null;
        }
        if (TextUtils.isEmpty(chatDialog.avatar) && chatDialog.avatarHash == null) {
            return null;
        }
        return o0(chatDialog.id, chatDialog.avatar, chatDialog.avatarHash, z);
    }

    public void Y0() {
        this.a.resetCompletedComposite();
    }

    public Bitmap Z(ChatUser chatUser, boolean z) {
        if (chatUser == null || TextUtils.isEmpty(chatUser.avatar)) {
            return null;
        }
        return o0(0L, chatUser.avatar, null, z);
    }

    public synchronized Bitmap a0(ChatDialog chatDialog) {
        if (chatDialog != null) {
            try {
                if (!TextUtils.isEmpty(chatDialog.avatar) || chatDialog.avatarHash != null) {
                    z1 d2 = this.f.d(chatDialog.avatar, chatDialog.avatarHash, true);
                    if (d2 != null) {
                        Bitmap bitmap = d2.a;
                        if (bitmap != null) {
                            return bitmap;
                        }
                    }
                    return null;
                }
            } finally {
            }
        }
        return null;
    }

    public void a1() {
        this.a.saveCaches();
    }

    public Bitmap b0(ChatUser chatUser) {
        z1 d2;
        Bitmap bitmap;
        if (chatUser == null || TextUtils.isEmpty(chatUser.avatar) || (d2 = this.f.d(chatUser.avatar, null, true)) == null || (bitmap = d2.a) == null) {
            return null;
        }
        return bitmap;
    }

    public boolean b1(ChatDialog chatDialog) {
        if (chatDialog == null) {
            return false;
        }
        Z0(new a(chatDialog));
        return true;
    }

    public List c0() {
        return this.a.d();
    }

    public void c1(long j, Bitmap bitmap) {
        this.a.h(j, z(bitmap));
    }

    public String d0() {
        return SocketChatEngine.nativeToken();
    }

    public void d1(long j) {
        this.a.setCurrentDialog(j);
    }

    public void e1(String str) {
        r(new om2(SocketChatEngine.nativeToken()));
    }

    public List f0(boolean z) {
        List nativeGetDialogs = this.a.nativeGetDialogs(z);
        return nativeGetDialogs != null ? nativeGetDialogs : new ArrayList();
    }

    public void f1(long j, boolean z, af2 af2Var) {
        r(new SocketChatEngine.g(j, z, new e(af2Var)));
    }

    public void g0(long j, byte[] bArr, af2 af2Var) {
        F0(j, bArr, new c(bArr, j, af2Var));
    }

    public void g1() {
        try {
            this.a.nativeSetLanguage(Locale.getDefault().getLanguage());
        } catch (UnsatisfiedLinkError e2) {
            this.i.a("Chat", "Can't set chat language: " + e2.getMessage());
        }
    }

    public void h0(final dm1 dm1Var, final byte[] bArr, final af2 af2Var) {
        new Thread(new Runnable() { // from class: ln1
            @Override // java.lang.Runnable
            public final void run() {
                e2.this.x0(dm1Var, bArr, af2Var);
            }
        }).start();
    }

    public void h1(final long j, final PushMessage pushMessage, final g gVar) {
        if (this.a.currentUserId() == 0) {
            Z0(new Runnable() { // from class: hn1
                @Override // java.lang.Runnable
                public final void run() {
                    e2.this.B0(j, gVar, pushMessage);
                }
            });
        } else {
            ChatDialog dialogById = this.a.dialogById(j);
            gVar.a(pushMessage, (dialogById == null || !dialogById.hasPermissionWriter() || dialogById.isMql5SystemUser()) ? false : true);
        }
    }

    public final long i0(long j) {
        return this.a.c(j);
    }

    public boolean i1(ChatDialog chatDialog) {
        ChatUser E = E();
        if (chatDialog == null || chatDialog.permissions != 0 || E == null) {
            return false;
        }
        boolean b1 = b1(chatDialog);
        if (b1) {
            this.c.b(new g81().a(chatDialog.type));
        }
        return b1;
    }

    public final int j0(long j) {
        return this.a.i(j);
    }

    public ChatMessage k0(long j) {
        return this.a.k(j);
    }

    public long k1(short s) {
        return this.a.unreadTotal(s);
    }

    public List l0(long j, int i) {
        List nativeGetMessages = this.a.nativeGetMessages(j, i);
        return nativeGetMessages != null ? nativeGetMessages : new ArrayList();
    }

    public ChatUser l1(long j) {
        return this.a.userById(j);
    }

    public void m0(Locale locale, final af2 af2Var) {
        r(new SocketChatEngine.e(ou.a(locale), new af2() { // from class: gn1
            @Override // defpackage.af2
            public final void a(Object obj) {
                e2.this.y0(af2Var, (ChatDialog[]) obj);
            }

            @Override // defpackage.af2
            public /* synthetic */ void b(Exception exc) {
                ye2.a(this, exc);
            }
        }));
    }

    public String m1(long j) {
        return this.a.userName(j);
    }

    public cm1 n0(MessageAttachment messageAttachment) {
        if (messageAttachment == null || !messageAttachment.isImage()) {
            return null;
        }
        return this.a.f(messageAttachment);
    }

    public boolean p(ChatDialog chatDialog, ChatUser chatUser, int i) {
        if (chatUser == null || chatDialog == null) {
            return false;
        }
        f30 f30Var = new f30();
        f30Var.b = chatDialog.id;
        f30Var.d = chatUser.id;
        f30Var.e = i;
        f30Var.a = 21;
        r(f30Var);
        return true;
    }

    public void q(ChatDialog chatDialog, Bitmap bitmap) {
        if (chatDialog == null || bitmap == null) {
            return;
        }
        if (TextUtils.isEmpty(chatDialog.avatar) && chatDialog.avatarHash == null) {
            return;
        }
        this.f.b(chatDialog.avatar, chatDialog.avatarHash, bitmap);
    }

    public boolean q0(long j, ChatUser chatUser) {
        if (chatUser == null || j <= 0) {
            return false;
        }
        f30 f30Var = new f30();
        f30Var.b = j;
        f30Var.d = chatUser.id;
        f30Var.a = 16;
        r(f30Var);
        return true;
    }

    public void r(f30 f30Var) {
        this.h.b(f30Var);
    }

    public boolean r0(long j, ChatUser chatUser, int i) {
        if (chatUser == null || j <= 0) {
            return false;
        }
        f30 f30Var = new f30();
        f30Var.b = j;
        f30Var.e = i;
        f30Var.d = chatUser.id;
        f30Var.a = 16;
        r(f30Var);
        return true;
    }

    public boolean u(long j) {
        return this.a.g(j);
    }

    public void v(String str, final af2 af2Var) {
        r(new SocketChatEngine.f(str, new af2() { // from class: in1
            @Override // defpackage.af2
            public final void a(Object obj) {
                e2.this.t0(af2Var, (List) obj);
            }

            @Override // defpackage.af2
            public /* synthetic */ void b(Exception exc) {
                ye2.a(this, exc);
            }
        }));
    }

    public boolean w(long j) {
        ChatDialog J = J(j);
        if (J != null) {
            return y(j, J.name, J.isPublic(), J.isLimited(), true, J.description, J.links, J.inviteLink, J.language);
        }
        return false;
    }

    public boolean x(long j) {
        ChatDialog J = J(j);
        if (J != null) {
            return y(j, J.name, J.isPublic(), J.isLimited(), false, J.description, J.links, J.inviteLink, J.language);
        }
        return false;
    }

    public boolean y(long j, String str, boolean z, boolean z2, boolean z3, String str2, String str3, String str4, int i) {
        if (TextUtils.isEmpty(str) || j <= 0) {
            return false;
        }
        Z0(new d(j, str, z, z2, z3, str2, str3, str4, i));
        return true;
    }
}
