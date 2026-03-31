package net.metaquotes.channels;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.b;
import defpackage.b83;
import defpackage.cz1;
import defpackage.dm1;
import defpackage.ei3;
import defpackage.fe0;
import defpackage.h81;
import defpackage.hb2;
import defpackage.hh0;
import defpackage.i82;
import defpackage.im2;
import defpackage.j82;
import defpackage.k61;
import defpackage.k82;
import defpackage.kd;
import defpackage.l61;
import defpackage.lf0;
import defpackage.o9;
import defpackage.pd2;
import defpackage.pl;
import defpackage.qc0;
import defpackage.s80;
import defpackage.sb;
import defpackage.st1;
import defpackage.u80;
import defpackage.vu2;
import defpackage.x82;
import defpackage.yj;
import java.util.concurrent.TimeUnit;
import net.metaquotes.channels.PushMessage;
import net.metaquotes.channels.c2;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class c2 {
    public static final a l = new a(null);
    private final Context a;
    private final NotificationsBase b;
    private final e2 c;
    private final fe0 d;
    private final pd2 e;
    private final im2 f;
    private final st1 g;
    private final h81 h;
    private final x82 i;
    private final kd j;
    private long k;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final byte[] c(j82 j82Var) {
            if (j82Var == null || TextUtils.isEmpty(j82Var.d())) {
                return null;
            }
            return new hh0().e(j82Var.d());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long d(String str, int i) {
            if (str == null) {
                return 0L;
            }
            try {
                return Long.parseLong(str, pl.a(i));
            } catch (NumberFormatException unused) {
                return 0L;
            }
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends u80 {
        Object m;
        Object n;
        Object o;
        /* synthetic */ Object p;
        int r;

        b(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return c2.this.d(null, null, this);
        }
    }

    public c2(Context context, NotificationsBase notificationsBase, e2 e2Var, fe0 fe0Var, pd2 pd2Var, im2 im2Var, st1 st1Var, h81 h81Var, x82 x82Var, kd kdVar) {
        k61.e(context, "context");
        k61.e(notificationsBase, "notificationsBase");
        k61.e(e2Var, "mql5Chat");
        k61.e(fe0Var, "deletePushTokenUseCase");
        k61.e(pd2Var, "registerPushTokenUseCase");
        k61.e(im2Var, "sendBindRequestUseCase");
        k61.e(st1Var, "networkState");
        k61.e(h81Var, "journal");
        k61.e(x82Var, "pushManager");
        k61.e(kdVar, "bindTask");
        this.a = context;
        this.b = notificationsBase;
        this.c = e2Var;
        this.d = fe0Var;
        this.e = pd2Var;
        this.f = im2Var;
        this.g = st1Var;
        this.h = h81Var;
        this.i = x82Var;
        this.j = kdVar;
    }

    private final void b(j82 j82Var, byte[] bArr) {
        androidx.work.b a2 = new b.a().h("PARAM_URL", j82Var.d()).e("PARAM_MINIATURE_ID", bArr).g("PARAM_MINIATURE_WIDTH", j82Var.e()).g("PARAM_MINIATURE_HEIGHT", j82Var.c()).a();
        cz1.a aVar = new cz1.a(DownloadEnrichWorker.class);
        TimeUnit timeUnit = TimeUnit.MINUTES;
        ei3.a.a(this.a).c((cz1) ((cz1.a) ((cz1.a) ((cz1.a) aVar.k(30L, timeUnit)).h(sb.n, 30L, timeUnit)).l(a2)).a());
    }

    private final void e(BaseBundle baseBundle, Context context) {
        byte[] bArr;
        byte[] bArr2;
        Context context2;
        PushMessage pushMessage;
        String string = baseBundle.getString("message_type");
        String string2 = baseBundle.getString("total_deleted");
        if (!k61.a("deleted_messages", string) || TextUtils.isEmpty(string2)) {
            String string3 = baseBundle.getString("id");
            String string4 = baseBundle.getString("date");
            String string5 = baseBundle.getString("by");
            String string6 = baseBundle.getString("chat_name");
            String string7 = baseBundle.getString("author_name");
            String string8 = baseBundle.getString("payload");
            String string9 = baseBundle.getString("message_text");
            String string10 = baseBundle.getString("enrich");
            j82 a2 = string10 != null ? new k82().a(string10) : null;
            a aVar = l;
            long d = aVar.d(baseBundle.getString("message_id"), 16);
            final long d2 = aVar.d(baseBundle.getString("chat_id"), 16);
            long d3 = aVar.d(baseBundle.getString("chat_type"), 10);
            long d4 = aVar.d(baseBundle.getString("file_type"), 10);
            if (TextUtils.isEmpty(string3) || !TextUtils.isDigitsOnly(string3) || TextUtils.isEmpty(string4) || !TextUtils.isDigitsOnly(string4)) {
                return;
            }
            try {
                k61.b(string3);
                long parseLong = Long.parseLong(string3);
                if (parseLong == 0) {
                    return;
                }
                k61.b(string4);
                long parseLong2 = 1000 * Long.parseLong(string4);
                this.h.a("Notifications", "push received: '" + string5 + "'");
                String a3 = yj.a(string5);
                String a4 = o9.a(string5, string6, string7);
                if (!i82.b(a3)) {
                    j82 j82Var = a2;
                    long j = parseLong;
                    boolean add = this.b.add(j, parseLong2, a3, a4, string8);
                    if (j82Var != null) {
                        byte[] c = aVar.c(j82Var);
                        try {
                            byte[] a5 = d2.a.a();
                            if (c == null) {
                                b(j82Var, a5);
                                bArr = a5;
                                bArr2 = c;
                            } else {
                                bArr = a5;
                                bArr2 = c;
                                add &= new MiniatureBase().a(dm1.Enrichment, a5, c, j82Var.e(), j82Var.c());
                            }
                            try {
                                boolean addEnrichment = this.b.addEnrichment(j, j82Var.f(), j82Var.d(), j82Var.g() != null ? j82Var.g() : j82Var.b(), j82Var.h(), j82Var.a(), bArr, j82Var.e(), j82Var.c());
                                j = j;
                                if ((addEnrichment & add) && bArr2 != null) {
                                    r16 = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
                                }
                            } catch (Exception e) {
                                e = e;
                                j = j;
                                e.printStackTrace();
                                this.i.t(context, d2, new PushMessage(j, a3, a4, string8, parseLong2, true, null), false, r16);
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                    this.i.t(context, d2, new PushMessage(j, a3, a4, string8, parseLong2, true, null), false, r16);
                    return;
                }
                if (d != this.k || d == 0) {
                    this.k = d;
                    if (k61.a("Chat:chat", string5)) {
                        if (TextUtils.isEmpty(string6)) {
                            string6 = string8;
                        }
                        context2 = context;
                        pushMessage = new PushMessage(d, "Chat", "Chat", context2.getString(hb2.D, string6), parseLong2, true, null);
                    } else {
                        context2 = context;
                        if (TextUtils.isEmpty(string9)) {
                            string9 = string8;
                        }
                        if (a2 != null && !TextUtils.isEmpty(a2.a())) {
                            String n = vu2.n("\n     \n     \n     " + a2.a() + "\n     ");
                            StringBuilder sb = new StringBuilder();
                            sb.append(string9);
                            sb.append(n);
                            string9 = sb.toString();
                        }
                        Resources resources = context2.getResources();
                        if (d4 == 1) {
                            string9 = lf0.b(resources);
                        } else if (d4 == 2) {
                            string9 = lf0.c(resources);
                        } else if (d4 == 3) {
                            string9 = lf0.d(resources);
                        }
                        if (!TextUtils.isEmpty(string6) && d3 != 3) {
                            string9 = string7 + ": " + string9;
                        }
                        pushMessage = new PushMessage(d, a3, a4, string9, parseLong2, true, null);
                    }
                    PushMessage pushMessage2 = pushMessage;
                    byte[] c2 = aVar.c(a2);
                    final Bitmap decodeByteArray = c2 != null ? BitmapFactory.decodeByteArray(c2, 0, c2.length) : null;
                    final Context context3 = context2;
                    this.c.h1(d2, pushMessage2, new e2.g() { // from class: ak1
                        @Override // net.metaquotes.channels.e2.g
                        public final void a(PushMessage pushMessage3, boolean z) {
                            c2.f(c2.this, context3, d2, decodeByteArray, pushMessage3, z);
                        }
                    });
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(c2 c2Var, Context context, long j, Bitmap bitmap, PushMessage pushMessage, boolean z) {
        c2Var.i.t(context, j, pushMessage, z, bitmap);
    }

    private final void i(Context context) {
        this.f.b(context, false);
    }

    public final Object c(Intent intent, Context context, s80 s80Var) {
        if (intent == null || context == null) {
            return b83.a;
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("intent_action", intent.getAction());
        Object d = d(persistableBundle, context, s80Var);
        return d == l61.e() ? d : b83.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(android.os.BaseBundle r6, android.content.Context r7, defpackage.s80 r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof net.metaquotes.channels.c2.b
            if (r0 == 0) goto L13
            r0 = r8
            net.metaquotes.channels.c2$b r0 = (net.metaquotes.channels.c2.b) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            net.metaquotes.channels.c2$b r0 = new net.metaquotes.channels.c2$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.p
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.r
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r6 = r0.o
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.n
            android.content.Context r6 = (android.content.Context) r6
            java.lang.Object r6 = r0.m
            android.os.BaseBundle r6 = (android.os.BaseBundle) r6
            defpackage.bf2.b(r8)
            goto Lc5
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            defpackage.bf2.b(r8)
            if (r6 != 0) goto L48
            java.lang.Boolean r6 = defpackage.qg.a(r3)
            return r6
        L48:
            java.lang.String r8 = "intent_action"
            java.lang.String r8 = r6.getString(r8)
            java.lang.String r2 = "net.metaquotes.channels.intent.ACTION_FIREBASE_ID"
            boolean r2 = defpackage.k61.a(r2, r8)
            if (r2 == 0) goto L72
            java.lang.String r8 = "unregistered"
            java.lang.String r8 = r6.getString(r8)
            if (r8 == 0) goto L68
            fe0 r6 = r5.d
            r6.a()
            java.lang.Boolean r6 = defpackage.qg.a(r3)
            return r6
        L68:
            pd2 r8 = r5.e
            r8.a(r6, r7)
            java.lang.Boolean r6 = defpackage.qg.a(r3)
            return r6
        L72:
            java.lang.String r2 = "net.metaquotes.channels.intent.ACTION_FIREBASE_EVENT"
            boolean r2 = defpackage.k61.a(r2, r8)
            if (r2 == 0) goto L82
            r5.e(r6, r7)
            java.lang.Boolean r6 = defpackage.qg.a(r3)
            return r6
        L82:
            java.lang.String r2 = "net.metaquotes.channels.intent.REGISTRATION"
            boolean r2 = defpackage.k61.a(r2, r8)
            if (r2 == 0) goto L92
            r5.i(r7)
            java.lang.Boolean r6 = defpackage.qg.a(r3)
            return r6
        L92:
            java.lang.String r2 = "net.metaquotes.channels.intent.BIND"
            boolean r2 = defpackage.k61.a(r2, r8)
            r4 = 0
            if (r2 == 0) goto Lca
            st1 r2 = r5.g
            boolean r2 = r2.a()
            if (r2 != 0) goto La8
            java.lang.Boolean r6 = defpackage.qg.a(r4)
            return r6
        La8:
            kd r2 = r5.j
            java.lang.Object r6 = defpackage.hs2.a(r6)
            r0.m = r6
            java.lang.Object r6 = defpackage.hs2.a(r7)
            r0.n = r6
            java.lang.Object r6 = defpackage.hs2.a(r8)
            r0.o = r6
            r0.r = r3
            java.lang.Object r6 = r2.a(r0)
            if (r6 != r1) goto Lc5
            return r1
        Lc5:
            java.lang.Boolean r6 = defpackage.qg.a(r3)
            return r6
        Lca:
            java.lang.Boolean r6 = defpackage.qg.a(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.channels.c2.d(android.os.BaseBundle, android.content.Context, s80):java.lang.Object");
    }

    public final Object g(Bundle bundle, s80 s80Var) {
        bundle.putString("intent_action", "net.metaquotes.channels.intent.ACTION_FIREBASE_EVENT");
        Object d = d(bundle, this.a, s80Var);
        return d == l61.e() ? d : b83.a;
    }

    public final Object h(String str, s80 s80Var) {
        Bundle bundle = new Bundle();
        bundle.putString("registration_id", str);
        bundle.putString("intent_action", "net.metaquotes.channels.intent.ACTION_FIREBASE_ID");
        Object d = d(bundle, this.a, s80Var);
        return d == l61.e() ? d : b83.a;
    }
}
