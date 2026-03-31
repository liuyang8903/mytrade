package net.metaquotes.metatrader4.network;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import defpackage.k61;
import defpackage.k93;
import defpackage.kd;
import defpackage.lk1;
import defpackage.ll0;
import defpackage.ml0;
import defpackage.qc0;
import defpackage.s80;
import defpackage.u80;
import defpackage.vu2;
import defpackage.yv1;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Locale;
import net.metaquotes.channels.e2;
import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.terminal.TerminalNative;
import net.metaquotes.metatrader4.terminal.TerminalPublisher;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class d implements kd {
    public static final b e = new b(null);
    private final Context a;
    private final e2 b;
    private final k93 c;
    private final a d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static final a m = new a("GCM", 0);
        public static final a n = new a("HMS", 1);
        private static final /* synthetic */ a[] o;
        private static final /* synthetic */ ll0 p;

        static {
            a[] d = d();
            o = d;
            p = ml0.a(d);
        }

        private a(String str, int i) {
        }

        private static final /* synthetic */ a[] d() {
            return new a[]{m, n};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) o.clone();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: net.metaquotes.metatrader4.network.d$d, reason: collision with other inner class name */
    static final class C0128d extends u80 {
        Object m;
        Object n;
        /* synthetic */ Object o;
        int q;

        C0128d(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return d.this.a(this);
        }
    }

    public d(Context context, e2 e2Var, k93 k93Var) {
        k61.e(context, "context");
        k61.e(e2Var, "mql5Chat");
        k61.e(k93Var, "userAgent");
        this.a = context;
        this.b = e2Var;
        this.c = k93Var;
        this.d = b(context);
    }

    private final a b(Context context) {
        return lk1.b(context) ? a.n : a.m;
    }

    private final String c() {
        int i = c.a[this.d.ordinal()];
        if (i == 1) {
            return "https://notify.cdnfx.net/gcm/bind/mt4";
        }
        if (i == 2) {
            return "https://notify.cdnfx.net/hms/bind/mt4";
        }
        throw new yv1();
    }

    private final String d() {
        StringBuilder sb = new StringBuilder(c());
        String e2 = Settings.e();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        try {
            String g = Settings.g(lk1.b(this.a));
            String deviceID = TerminalNative.getDeviceID();
            if (r0 != null && deviceID != null && !TextUtils.isEmpty(g)) {
                sb.append("?");
                sb.append("hid=");
                sb.append(deviceID);
                sb.append("&token=");
                sb.append(URLEncoder.encode(g, "UTF-8"));
                if (!TextUtils.isEmpty(e2)) {
                    sb.append("&uid=");
                    sb.append(e2);
                }
                sb.append("&user=");
                sb.append(URLEncoder.encode(Build.MODEL, "UTF-8"));
                sb.append("&device=");
                sb.append(URLEncoder.encode(Build.BRAND, "UTF-8"));
                sb.append("&os_build=");
                sb.append(URLEncoder.encode(Build.VERSION.RELEASE, "UTF-8"));
                sb.append("&app_build=");
                sb.append(URLEncoder.encode(String.valueOf(ExceptionHandler.f()), "UTF-8"));
                sb.append("&lang=");
                sb.append(Locale.getDefault().getLanguage());
                return sb.toString();
            }
        } catch (UnsupportedEncodingException unused) {
        }
        return null;
    }

    private final void e(Throwable th) {
        FintezaConnect.pushEventOur("MQID Failed");
        Journal.add("GCM", "Can't send bind request.");
        ExceptionHandler.d(th);
    }

    private final synchronized void f(String str) {
        if (str == null) {
            return;
        }
        if (!vu2.H(str, "uid=", false, 2, null)) {
            ExceptionHandler.d(new Exception("Bind response is success but body is not starts with \"uid=\" [" + str + "]: " + d()));
            return;
        }
        String e2 = Settings.e();
        String substring = str.substring(4);
        k61.d(substring, "substring(...)");
        Settings.t(substring);
        Settings.o("GCM.Status", 0);
        Settings.p("GCM.BindBackoff", 2000L);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.E(substring);
        }
        this.b.e1(substring);
        if (!TextUtils.isEmpty(substring) && !k61.a(substring, e2)) {
            FintezaConnect.pushEventOur("MQID Allocated");
        }
        TerminalPublisher.pumpMessage(1009, 0, 0, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(2:3|(13:5|6|7|(1:(1:(10:11|12|13|14|(1:16)|17|(1:19)|20|21|22)(2:24|25))(2:26|27))(3:40|41|(3:43|44|45)(2:46|(2:48|39)))|28|(2:32|(3:34|35|36)(1:37))|14|(0)|17|(0)|20|21|22))|7|(0)(0)|28|(3:30|32|(0)(0))|14|(0)|17|(0)|20|21|22) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b8, code lost:
    
        if (r10 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0113, code lost:
    
        net.metaquotes.metatrader4.tools.Journal.add("GCM", "Bind failure. Network error.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0039, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010d, code lost:
    
        e(r10);
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c1 A[Catch: all -> 0x0039, IOException -> 0x0113, TryCatch #1 {IOException -> 0x0113, blocks: (B:12:0x0034, B:13:0x00bb, B:14:0x00bd, B:16:0x00c1, B:17:0x00cb, B:19:0x00cf, B:27:0x0048, B:28:0x007a, B:30:0x0080, B:32:0x008b, B:34:0x0095, B:37:0x009b, B:41:0x004f, B:43:0x0055, B:46:0x005b), top: B:7:0x0026, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cf A[Catch: all -> 0x0039, IOException -> 0x0113, TRY_LEAVE, TryCatch #1 {IOException -> 0x0113, blocks: (B:12:0x0034, B:13:0x00bb, B:14:0x00bd, B:16:0x00c1, B:17:0x00cb, B:19:0x00cf, B:27:0x0048, B:28:0x007a, B:30:0x0080, B:32:0x008b, B:34:0x0095, B:37:0x009b, B:41:0x004f, B:43:0x0055, B:46:0x005b), top: B:7:0x0026, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095 A[Catch: all -> 0x0039, IOException -> 0x0113, TRY_LEAVE, TryCatch #1 {IOException -> 0x0113, blocks: (B:12:0x0034, B:13:0x00bb, B:14:0x00bd, B:16:0x00c1, B:17:0x00cb, B:19:0x00cf, B:27:0x0048, B:28:0x007a, B:30:0x0080, B:32:0x008b, B:34:0x0095, B:37:0x009b, B:41:0x004f, B:43:0x0055, B:46:0x005b), top: B:7:0x0026, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009b A[Catch: all -> 0x0039, IOException -> 0x0113, TRY_ENTER, TryCatch #1 {IOException -> 0x0113, blocks: (B:12:0x0034, B:13:0x00bb, B:14:0x00bd, B:16:0x00c1, B:17:0x00cb, B:19:0x00cf, B:27:0x0048, B:28:0x007a, B:30:0x0080, B:32:0x008b, B:34:0x0095, B:37:0x009b, B:41:0x004f, B:43:0x0055, B:46:0x005b), top: B:7:0x0026, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    @Override // defpackage.kd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(defpackage.s80 r10) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.network.d.a(s80):java.lang.Object");
    }
}
