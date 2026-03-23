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
import defpackage.bf0;
import defpackage.br1;
import defpackage.cd;
import defpackage.eg1;
import defpackage.gj;
import defpackage.gn1;
import defpackage.i33;
import defpackage.jb2;
import defpackage.jc0;
import defpackage.jd0;
import defpackage.n31;
import defpackage.n70;
import defpackage.nz1;
import defpackage.ob;
import defpackage.p70;
import defpackage.qu2;
import defpackage.r9;
import defpackage.sa0;
import defpackage.v11;
import defpackage.w11;
import defpackage.x12;
import defpackage.x32;
import defpackage.xk;
import defpackage.xy1;
import defpackage.yi2;
import defpackage.yy1;
import defpackage.zy1;
import java.util.concurrent.TimeUnit;
import net.metaquotes.channels.PushMessage;
import net.metaquotes.channels.b2;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class b2 {
    public static final a l = new a(null);
    private final Context a;
    private final NotificationsBase b;
    private final d2 c;
    private final jc0 d;
    private final x32 e;
    private final jb2 f;
    private final gn1 g;
    private final n31 h;
    private final nz1 i;
    private final cd j;
    private long k;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final byte[] c(yy1 yy1Var) {
            if (yy1Var == null || TextUtils.isEmpty(yy1Var.d())) {
                return null;
            }
            return new bf0().e(yy1Var.d());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long d(String str, int i) {
            if (str == null) {
                return 0L;
            }
            try {
                return Long.parseLong(str, xk.a(i));
            } catch (NumberFormatException unused) {
                return 0L;
            }
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends p70 {
        Object p;
        Object q;
        Object r;
        /* synthetic */ Object s;
        int u;

        b(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            return b2.this.d(null, null, this);
        }
    }

    public b2(Context context, NotificationsBase notificationsBase, d2 d2Var, jc0 jc0Var, x32 x32Var, jb2 jb2Var, gn1 gn1Var, n31 n31Var, nz1 nz1Var, cd cdVar) {
        v11.e(context, "context");
        v11.e(notificationsBase, "notificationsBase");
        v11.e(d2Var, "mql5Chat");
        v11.e(jc0Var, "deletePushTokenUseCase");
        v11.e(x32Var, "registerPushTokenUseCase");
        v11.e(jb2Var, "sendBindRequestUseCase");
        v11.e(gn1Var, "networkState");
        v11.e(n31Var, "journal");
        v11.e(nz1Var, "pushManager");
        v11.e(cdVar, "bindTask");
        this.a = context;
        this.b = notificationsBase;
        this.c = d2Var;
        this.d = jc0Var;
        this.e = x32Var;
        this.f = jb2Var;
        this.g = gn1Var;
        this.h = n31Var;
        this.i = nz1Var;
        this.j = cdVar;
    }

    private final void b(yy1 yy1Var, byte[] bArr) {
        androidx.work.b a2 = new b.a().h("PARAM_URL", yy1Var.d()).e("PARAM_MINIATURE_ID", bArr).g("PARAM_MINIATURE_WIDTH", yy1Var.e()).g("PARAM_MINIATURE_HEIGHT", yy1Var.c()).a();
        br1.a aVar = new br1.a(DownloadEnrichWorker.class);
        TimeUnit timeUnit = TimeUnit.MINUTES;
        i33.a.a(this.a).c((br1) ((br1.a) ((br1.a) ((br1.a) aVar.k(30L, timeUnit)).h(ob.LINEAR, 30L, timeUnit)).l(a2)).a());
    }

    private final void e(BaseBundle baseBundle, Context context) {
        byte[] bArr;
        byte[] bArr2;
        Context context2;
        PushMessage pushMessage;
        String string = baseBundle.getString("message_type");
        String string2 = baseBundle.getString("total_deleted");
        if (!v11.a("deleted_messages", string) || TextUtils.isEmpty(string2)) {
            String string3 = baseBundle.getString("id");
            String string4 = baseBundle.getString("date");
            String string5 = baseBundle.getString("by");
            String string6 = baseBundle.getString("chat_name");
            String string7 = baseBundle.getString("author_name");
            String string8 = baseBundle.getString("payload");
            String string9 = baseBundle.getString("message_text");
            String string10 = baseBundle.getString("enrich");
            yy1 a2 = string10 != null ? new zy1().a(string10) : null;
            a aVar = l;
            long d = aVar.d(baseBundle.getString("message_id"), 16);
            final long d2 = aVar.d(baseBundle.getString("chat_id"), 16);
            long d3 = aVar.d(baseBundle.getString("chat_type"), 10);
            long d4 = aVar.d(baseBundle.getString("file_type"), 10);
            if (TextUtils.isEmpty(string3) || !TextUtils.isDigitsOnly(string3) || TextUtils.isEmpty(string4) || !TextUtils.isDigitsOnly(string4)) {
                return;
            }
            try {
                v11.b(string3);
                long parseLong = Long.parseLong(string3);
                if (parseLong == 0) {
                    return;
                }
                v11.b(string4);
                long parseLong2 = 1000 * Long.parseLong(string4);
                this.h.a("Notifications", "push received: '" + string5 + "'");
                String a3 = gj.a(string5);
                String a4 = r9.a(string5, string6, string7);
                if (!xy1.b(a3)) {
                    yy1 yy1Var = a2;
                    long j = parseLong;
                    boolean add = this.b.add(j, parseLong2, a3, a4, string8);
                    if (yy1Var != null) {
                        byte[] c = aVar.c(yy1Var);
                        try {
                            byte[] a5 = c2.a.a();
                            if (c == null) {
                                b(yy1Var, a5);
                                bArr = a5;
                                bArr2 = c;
                            } else {
                                bArr = a5;
                                bArr2 = c;
                                add &= new MiniatureBase().a(eg1.Enrichment, a5, c, yy1Var.e(), yy1Var.c());
                            }
                            try {
                                boolean addEnrichment = this.b.addEnrichment(j, yy1Var.f(), yy1Var.d(), yy1Var.g() != null ? yy1Var.g() : yy1Var.b(), yy1Var.h(), yy1Var.a(), bArr, yy1Var.e(), yy1Var.c());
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
                    if (v11.a("Chat:chat", string5)) {
                        if (TextUtils.isEmpty(string6)) {
                            string6 = string8;
                        }
                        context2 = context;
                        pushMessage = new PushMessage(d, "Chat", "Chat", context2.getString(x12.D, string6), parseLong2, true, null);
                    } else {
                        context2 = context;
                        if (TextUtils.isEmpty(string9)) {
                            string9 = string8;
                        }
                        if (a2 != null && !TextUtils.isEmpty(a2.a())) {
                            String j2 = yi2.j("\n     \n     \n     " + a2.a() + "\n     ");
                            StringBuilder sb = new StringBuilder();
                            sb.append(string9);
                            sb.append(j2);
                            string9 = sb.toString();
                        }
                        Resources resources = context2.getResources();
                        if (d4 == 1) {
                            string9 = jd0.b(resources);
                        } else if (d4 == 2) {
                            string9 = jd0.c(resources);
                        } else if (d4 == 3) {
                            string9 = jd0.d(resources);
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
                    this.c.h1(d2, pushMessage2, new d2.g() { // from class: je1
                        @Override // net.metaquotes.channels.d2.g
                        public final void a(PushMessage pushMessage3, boolean z) {
                            b2.f(b2.this, context3, d2, decodeByteArray, pushMessage3, z);
                        }
                    });
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(b2 b2Var, Context context, long j, Bitmap bitmap, PushMessage pushMessage, boolean z) {
        b2Var.i.t(context, j, pushMessage, z, bitmap);
    }

    private final void i(Context context) {
        this.f.b(context, false);
    }

    public final Object c(Intent intent, Context context, n70 n70Var) {
        if (intent == null || context == null) {
            return qu2.a;
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("intent_action", intent.getAction());
        Object d = d(persistableBundle, context, n70Var);
        return d == w11.c() ? d : qu2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(android.os.BaseBundle r6, android.content.Context r7, defpackage.n70 r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof net.metaquotes.channels.b2.b
            if (r0 == 0) goto L13
            r0 = r8
            net.metaquotes.channels.b2$b r0 = (net.metaquotes.channels.b2.b) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            net.metaquotes.channels.b2$b r0 = new net.metaquotes.channels.b2$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.s
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.u
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r6 = r0.r
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.q
            android.content.Context r6 = (android.content.Context) r6
            java.lang.Object r6 = r0.p
            android.os.BaseBundle r6 = (android.os.BaseBundle) r6
            defpackage.g52.b(r8)
            goto Lc5
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            defpackage.g52.b(r8)
            if (r6 != 0) goto L48
            java.lang.Boolean r6 = defpackage.ig.a(r3)
            return r6
        L48:
            java.lang.String r8 = "intent_action"
            java.lang.String r8 = r6.getString(r8)
            java.lang.String r2 = "net.metaquotes.channels.intent.ACTION_FIREBASE_ID"
            boolean r2 = defpackage.v11.a(r2, r8)
            if (r2 == 0) goto L72
            java.lang.String r8 = "unregistered"
            java.lang.String r8 = r6.getString(r8)
            if (r8 == 0) goto L68
            jc0 r6 = r5.d
            r6.a()
            java.lang.Boolean r6 = defpackage.ig.a(r3)
            return r6
        L68:
            x32 r8 = r5.e
            r8.a(r6, r7)
            java.lang.Boolean r6 = defpackage.ig.a(r3)
            return r6
        L72:
            java.lang.String r2 = "net.metaquotes.channels.intent.ACTION_FIREBASE_EVENT"
            boolean r2 = defpackage.v11.a(r2, r8)
            if (r2 == 0) goto L82
            r5.e(r6, r7)
            java.lang.Boolean r6 = defpackage.ig.a(r3)
            return r6
        L82:
            java.lang.String r2 = "net.metaquotes.channels.intent.REGISTRATION"
            boolean r2 = defpackage.v11.a(r2, r8)
            if (r2 == 0) goto L92
            r5.i(r7)
            java.lang.Boolean r6 = defpackage.ig.a(r3)
            return r6
        L92:
            java.lang.String r2 = "net.metaquotes.channels.intent.BIND"
            boolean r2 = defpackage.v11.a(r2, r8)
            r4 = 0
            if (r2 == 0) goto Lca
            gn1 r2 = r5.g
            boolean r2 = r2.a()
            if (r2 != 0) goto La8
            java.lang.Boolean r6 = defpackage.ig.a(r4)
            return r6
        La8:
            cd r2 = r5.j
            java.lang.Object r6 = defpackage.zg2.a(r6)
            r0.p = r6
            java.lang.Object r6 = defpackage.zg2.a(r7)
            r0.q = r6
            java.lang.Object r6 = defpackage.zg2.a(r8)
            r0.r = r6
            r0.u = r3
            java.lang.Object r6 = r2.a(r0)
            if (r6 != r1) goto Lc5
            return r1
        Lc5:
            java.lang.Boolean r6 = defpackage.ig.a(r3)
            return r6
        Lca:
            java.lang.Boolean r6 = defpackage.ig.a(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.channels.b2.d(android.os.BaseBundle, android.content.Context, n70):java.lang.Object");
    }

    public final Object g(Bundle bundle, n70 n70Var) {
        bundle.putString("intent_action", "net.metaquotes.channels.intent.ACTION_FIREBASE_EVENT");
        Object d = d(bundle, this.a, n70Var);
        return d == w11.c() ? d : qu2.a;
    }

    public final Object h(String str, n70 n70Var) {
        Bundle bundle = new Bundle();
        bundle.putString("registration_id", str);
        bundle.putString("intent_action", "net.metaquotes.channels.intent.ACTION_FIREBASE_ID");
        Object d = d(bundle, this.a, n70Var);
        return d == w11.c() ? d : qu2.a;
    }
}
