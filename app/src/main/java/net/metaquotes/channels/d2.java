package net.metaquotes.channels;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import defpackage.cf0;
import defpackage.cm0;
import defpackage.d71;
import defpackage.dd;
import defpackage.dg1;
import defpackage.eg1;
import defpackage.en;
import defpackage.f20;
import defpackage.f52;
import defpackage.g32;
import defpackage.j62;
import defpackage.lt;
import defpackage.m31;
import defpackage.n31;
import defpackage.nm;
import defpackage.om;
import defpackage.pb2;
import defpackage.pz2;
import defpackage.r4;
import defpackage.ty1;
import defpackage.ub2;
import defpackage.ve0;
import defpackage.wt;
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
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class d2 {
    private static final Object m = new Object();
    private final om a;
    private final Context b;
    private final r4 c;
    private final DownloadDispatcher d;
    private final cf0 e;
    private final z1 f;
    private final pz2 g;
    private final b1 h;
    private final n31 i;
    private final d1 j;
    private final ty1 k;
    private final Handler l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Runnable {
        final /* synthetic */ ChatDialog m;

        a(ChatDialog chatDialog) {
            this.m = chatDialog;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean nativeAccessSet = d2.this.a.nativeAccessSet(this.m.id, d2.this.D(), 0);
            if (!nativeAccessSet) {
                d2.this.i.a("Chat", "unable to subscribe to channel");
            }
            Publisher.publish(1020, 23, nativeAccessSet ? 1 : 0, Long.valueOf(this.m.id));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements Runnable {
        final /* synthetic */ ChatDialog m;
        final /* synthetic */ long n;

        b(ChatDialog chatDialog, long j) {
            this.m = chatDialog;
            this.n = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d2.this.a.nativeDelMessage(this.m.id, this.n)) {
                return;
            }
            Publisher.publish(1020, 24, -9);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements f52 {
        final /* synthetic */ byte[] a;
        final /* synthetic */ long b;
        final /* synthetic */ f52 c;

        c(byte[] bArr, long j, f52 f52Var) {
            this.a = bArr;
            this.b = j;
            this.c = f52Var;
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            f52 f52Var = this.c;
            if (f52Var != null) {
                f52Var.b(exc);
            }
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr) {
            Bitmap decodeByteArray;
            if (bArr != null) {
                try {
                    decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                    d2.this.g.a(Arrays.toString(this.a), decodeByteArray);
                    Publisher.publish(1020, 39, 0, Long.valueOf(this.b));
                } catch (Exception e) {
                    f52 f52Var = this.c;
                    if (f52Var != null) {
                        f52Var.b(e);
                        return;
                    }
                    return;
                }
            } else {
                decodeByteArray = null;
            }
            f52 f52Var2 = this.c;
            if (f52Var2 != null) {
                f52Var2.a(decodeByteArray);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
            d2.this.a.nativeChatUpdate(this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e implements f52 {
        final /* synthetic */ f52 a;

        e(f52 f52Var) {
            this.a = f52Var;
        }

        public static /* synthetic */ void c(f52 f52Var) {
            if (f52Var != null) {
                f52Var.a(Boolean.FALSE);
            }
        }

        public static /* synthetic */ void d(f52 f52Var, Boolean bool) {
            if (f52Var != null) {
                f52Var.a(bool);
            }
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            Handler handler = d2.this.l;
            final f52 f52Var = this.a;
            handler.post(new Runnable() { // from class: net.metaquotes.channels.e2
                @Override // java.lang.Runnable
                public final void run() {
                    d2.e.c(f52.this);
                }
            });
        }

        @Override // defpackage.f52
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void a(final Boolean bool) {
            Handler handler = d2.this.l;
            final f52 f52Var = this.a;
            handler.post(new Runnable() { // from class: net.metaquotes.channels.f2
                @Override // java.lang.Runnable
                public final void run() {
                    d2.e.d(f52.this, bool);
                }
            });
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class f {
        public int a = 0;
        public long b = 0;
        public String c;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface g {
        void a(PushMessage pushMessage, boolean z);
    }

    public d2(Context context, om omVar, r4 r4Var, DownloadDispatcher downloadDispatcher, cf0 cf0Var, z1 z1Var, pz2 pz2Var, b1 b1Var, cm0 cm0Var, n31 n31Var, d1 d1Var) {
        ty1 ty1Var = new ty1() { // from class: rh1
            @Override // defpackage.ty1
            public final void a(int i, int i2, Object obj) {
                d2.this.A0(i, i2, obj);
            }
        };
        this.k = ty1Var;
        this.l = new Handler();
        this.b = context;
        this.c = r4Var;
        this.d = downloadDispatcher;
        this.e = cf0Var;
        this.a = omVar;
        this.f = z1Var;
        this.g = pz2Var;
        this.h = b1Var;
        this.i = n31Var;
        this.j = d1Var;
        nm.d(this);
        g1();
        p0(cm0Var);
        Publisher.subscribe(1034, ty1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(int i, int i2, Object obj) {
        f20 f20Var = new f20();
        f20Var.a = 27;
        r(f20Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(long j, g gVar, PushMessage pushMessage) {
        if (K0() != 2) {
            ChatDialog dialogById = this.a.dialogById(j);
            gVar.a(pushMessage, (dialogById == null || !dialogById.hasPermissionWriter() || dialogById.isMql5SystemUser()) ? false : true);
        }
    }

    private void F0(final long j, final byte[] bArr, final f52 f52Var) {
        Z0(new Runnable() { // from class: lh1
            @Override // java.lang.Runnable
            public final void run() {
                d2.this.z0(j, bArr, f52Var);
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
        f20 f20Var = new f20();
        f20Var.c = str;
        f20Var.b = chatDialog.id;
        f20Var.a = 6;
        this.a.nativePostMessage(j, f20Var.b, f20Var.c, jArr, l != null ? l.longValue() : 0L);
        r(f20Var);
        return true;
    }

    private void Z0(Runnable runnable) {
        r(new j62(runnable));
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
        y1 d2 = this.f.d(str, bArr, z);
        if (d2 != null && (bitmap = d2.a) != null) {
            return bitmap;
        }
        r(new ve0(str, j, bArr));
        return null;
    }

    private void p0(cm0 cm0Var) {
        String a2 = cm0Var.a();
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
                dd.a(uri, context, options);
                if (options.outWidth > 0 && options.outHeight > 0) {
                    options.inSampleSize = t(options, 8192, 8192);
                    options.inJustDecodeBounds = false;
                    return dd.a(uri, context, options);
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
    public /* synthetic */ void t0(final f52 f52Var, final List list) {
        if (f52Var != null) {
            this.l.post(new Runnable() { // from class: ih1
                @Override // java.lang.Runnable
                public final void run() {
                    f52.this.a(list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(en enVar, List list, List list2, Bitmap bitmap) {
        long newGroupChat = this.a.newGroupChat(enVar.e(), enVar.a(), true, enVar.f(), false, j1(list), j1(list2), s0(enVar.d()), enVar.b(), wt.a(enVar.c()));
        if (newGroupChat <= 0) {
            Publisher.publish(1020, 18, (int) newGroupChat, null);
        } else {
            c1(newGroupChat, bitmap);
            Publisher.publish(1020, 18, 0, J(newGroupChat));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(lt ltVar, List list, List list2, Bitmap bitmap) {
        long newGroupChat = this.a.newGroupChat(ltVar.d(), ltVar.a(), false, ltVar.f(), ltVar.e(), j1(list), j1(list2), s0(ltVar.c()), null, wt.a(ltVar.b()));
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
    public /* synthetic */ void x0(eg1 eg1Var, byte[] bArr, f52 f52Var) {
        byte[] e2 = this.a.e(eg1Var, bArr, new int[2]);
        if (e2 == null || f52Var == null) {
            if (f52Var != null) {
                f52Var.b(null);
            }
        } else {
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(e2, 0, e2.length);
            this.g.a(Arrays.toString(bArr), decodeByteArray);
            f52Var.a(decodeByteArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0(final f52 f52Var, final ChatDialog[] chatDialogArr) {
        if (f52Var != null) {
            this.l.post(new Runnable() { // from class: jh1
                @Override // java.lang.Runnable
                public final void run() {
                    f52.this.a(chatDialogArr);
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
    public /* synthetic */ void z0(long j, byte[] bArr, f52 f52Var) {
        try {
            byte[] nativeEnrichGet = this.a.nativeEnrichGet(j, bArr);
            if (f52Var != null) {
                f52Var.a(nativeEnrichGet);
            }
        } catch (Exception e2) {
            if (f52Var != null) {
                f52Var.b(e2);
            }
        }
    }

    public boolean A(final en enVar, final Bitmap bitmap, final List list, final List list2) {
        if (enVar == null || TextUtils.isEmpty(enVar.e())) {
            return false;
        }
        Z0(new Runnable() { // from class: qh1
            @Override // java.lang.Runnable
            public final void run() {
                d2.this.u0(enVar, list, list2, bitmap);
            }
        });
        return true;
    }

    public boolean B(final lt ltVar, final Bitmap bitmap, final List list, final List list2) {
        if (ltVar == null || TextUtils.isEmpty(ltVar.d())) {
            return false;
        }
        Z0(new Runnable() { // from class: mh1
            @Override // java.lang.Runnable
            public final void run() {
                d2.this.v0(ltVar, list, list2, bitmap);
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
                    r(new ve0(chatDialog.avatar, chatDialog.id, chatDialog.avatarHash));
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
        r(new ve0(chatUser.avatar, chatUser.id, null));
    }

    public boolean F(ChatDialog chatDialog) {
        if (chatDialog == null) {
            return false;
        }
        f20 f20Var = new f20();
        f20Var.b = chatDialog.id;
        f20Var.a = 14;
        r(f20Var);
        return true;
    }

    public boolean G(ChatDialog chatDialog, ChatUser chatUser) {
        if (chatDialog == null || chatUser == null) {
            return false;
        }
        f20 f20Var = new f20();
        f20Var.b = chatDialog.id;
        f20Var.d = chatUser.id;
        f20Var.a = 14;
        r(f20Var);
        return true;
    }

    public void G0(long j, long j2, int i, f52 f52Var) {
        r(new SocketChatEngine.c(j, j2, i, f52Var));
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
        f20 f20Var = new f20();
        f20Var.b = chatDialog.id;
        f20Var.a = 5;
        r(f20Var);
        return true;
    }

    public ChatDialog I(int i) {
        return this.a.dialog(i);
    }

    public boolean I0(ChatDialog chatDialog) {
        if (chatDialog == null) {
            return false;
        }
        f20 f20Var = new f20();
        f20Var.b = chatDialog.id;
        f20Var.a = 4;
        r(f20Var);
        return true;
    }

    public ChatDialog J(long j) {
        return this.a.dialogById(j);
    }

    public void J0(long j, long j2, f52 f52Var) {
        r(new SocketChatEngine.d(j, j2, f52Var));
    }

    public boolean K(final ChatDialog chatDialog) {
        if (chatDialog == null) {
            return true;
        }
        if (chatDialog.unreadCount > 0) {
            this.c.b(new g32().a(chatDialog.type));
        }
        boolean nativeDialogMarkAsReaded = this.a.nativeDialogMarkAsReaded(chatDialog.id, true);
        if (nativeDialogMarkAsReaded) {
            Z0(new Runnable() { // from class: ph1
                @Override // java.lang.Runnable
                public final void run() {
                    d2.this.w0(chatDialog);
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
        f20 f20Var = new f20();
        f20Var.b = chatDialog.id;
        f20Var.e = z ? 1 : 0;
        f20Var.a = 26;
        r(f20Var);
        return true;
    }

    public final boolean L0() {
        f20 f20Var = new f20();
        f20Var.a = 9;
        r(f20Var);
        return true;
    }

    public String M(long j) {
        return this.a.dialogSubTitle(j);
    }

    public final long M0(long j) {
        return this.a.messagesCount(j);
    }

    public void N(long j) {
        f20 f20Var = new f20();
        f20Var.a = 20;
        f20Var.b = j;
        r(f20Var);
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
            final om omVar = this.a;
            Objects.requireNonNull(omVar);
            Z0(new Runnable() { // from class: oh1
                @Override // java.lang.Runnable
                public final void run() {
                    om.this.pingOnStart();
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
        f20 f20Var = new f20();
        f20Var.d = chatUser.id;
        f20Var.a = 13;
        r(f20Var);
    }

    public void S(long j, int i, File file) {
        this.a.l(j, i, file);
    }

    public void T(String str) {
        this.a.filter(str);
    }

    public boolean T0(ChatDialog chatDialog, Uri uri) {
        if (chatDialog != null && uri != null && this.b != null) {
            this.c.b(new ub2().a(chatDialog.type, true));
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
        this.c.b(new ub2().a(chatDialog.type, !arrayList.isEmpty()));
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
        QuoteMessageTag quoteMessageTag = (QuoteMessageTag) d71.a(chatMessage.getTags(), QuoteMessageTag.class);
        ChatMessage k0 = quoteMessageTag != null ? k0(quoteMessageTag.getMessageId()) : null;
        V0(chatDialog, chatMessage.payload, arrayList, k0 != null ? Long.valueOf(k0.id) : null);
    }

    public void X0() {
        final om omVar = this.a;
        Objects.requireNonNull(omVar);
        Z0(new Runnable() { // from class: nh1
            @Override // java.lang.Runnable
            public final void run() {
                om.this.nativeReconnect();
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
                    y1 d2 = this.f.d(chatDialog.avatar, chatDialog.avatarHash, true);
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
        y1 d2;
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
        r(new pb2(SocketChatEngine.nativeToken()));
    }

    public List f0(boolean z) {
        List nativeGetDialogs = this.a.nativeGetDialogs(z);
        return nativeGetDialogs != null ? nativeGetDialogs : new ArrayList();
    }

    public void f1(long j, boolean z, f52 f52Var) {
        r(new SocketChatEngine.g(j, z, new e(f52Var)));
    }

    public void g0(long j, byte[] bArr, f52 f52Var) {
        F0(j, bArr, new c(bArr, j, f52Var));
    }

    public void g1() {
        try {
            this.a.nativeSetLanguage(Locale.getDefault().getLanguage());
        } catch (UnsatisfiedLinkError e2) {
            this.i.a("Chat", "Can't set chat language: " + e2.getMessage());
        }
    }

    public void h0(final eg1 eg1Var, final byte[] bArr, final f52 f52Var) {
        new Thread(new Runnable() { // from class: kh1
            @Override // java.lang.Runnable
            public final void run() {
                d2.this.x0(eg1Var, bArr, f52Var);
            }
        }).start();
    }

    public void h1(final long j, final PushMessage pushMessage, final g gVar) {
        if (this.a.currentUserId() == 0) {
            Z0(new Runnable() { // from class: gh1
                @Override // java.lang.Runnable
                public final void run() {
                    d2.this.B0(j, gVar, pushMessage);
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
            this.c.b(new m31().a(chatDialog.type));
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

    public void m0(Locale locale, final f52 f52Var) {
        r(new SocketChatEngine.e(wt.a(locale), new f52() { // from class: fh1
            @Override // defpackage.f52
            public final void a(Object obj) {
                d2.this.y0(f52Var, (ChatDialog[]) obj);
            }

            @Override // defpackage.f52
            public /* synthetic */ void b(Exception exc) {
                d52.a(this, exc);
            }
        }));
    }

    public String m1(long j) {
        return this.a.userName(j);
    }

    public dg1 n0(MessageAttachment messageAttachment) {
        if (messageAttachment == null || !messageAttachment.isImage()) {
            return null;
        }
        return this.a.f(messageAttachment);
    }

    public boolean p(ChatDialog chatDialog, ChatUser chatUser, int i) {
        if (chatUser == null || chatDialog == null) {
            return false;
        }
        f20 f20Var = new f20();
        f20Var.b = chatDialog.id;
        f20Var.d = chatUser.id;
        f20Var.e = i;
        f20Var.a = 21;
        r(f20Var);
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
        f20 f20Var = new f20();
        f20Var.b = j;
        f20Var.d = chatUser.id;
        f20Var.a = 16;
        r(f20Var);
        return true;
    }

    public void r(f20 f20Var) {
        this.h.b(f20Var);
    }

    public boolean r0(long j, ChatUser chatUser, int i) {
        if (chatUser == null || j <= 0) {
            return false;
        }
        f20 f20Var = new f20();
        f20Var.b = j;
        f20Var.e = i;
        f20Var.d = chatUser.id;
        f20Var.a = 16;
        r(f20Var);
        return true;
    }

    public boolean u(long j) {
        return this.a.g(j);
    }

    public void v(String str, final f52 f52Var) {
        r(new SocketChatEngine.f(str, new f52() { // from class: hh1
            @Override // defpackage.f52
            public final void a(Object obj) {
                d2.this.t0(f52Var, (List) obj);
            }

            @Override // defpackage.f52
            public /* synthetic */ void b(Exception exc) {
                d52.a(this, exc);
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
