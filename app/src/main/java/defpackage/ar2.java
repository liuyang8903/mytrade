package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ar2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements c {
        a() {
        }

        @Override // ar2.c
        public void a() {
            qj0.l();
        }

        @Override // ar2.c
        public void b() {
            qj0.k();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private interface c {
        void a();

        void b();
    }

    private static Uri a(Context context, String str, String str2, String str3) {
        boolean b2 = b(context);
        boolean b3 = oe1.b(context);
        Uri parse = Uri.parse("https://download.mql5.com/cdn/mobile/%s/android");
        if (b3 && !b2) {
            parse = Uri.parse("https://download.mql5.com/cdn/mobile/%s/android/app-gallery");
        }
        return Uri.parse(dh1.c(String.format(parse.toString(), str)).b(str3).d(str2).a());
    }

    private static boolean b(Context context) {
        return com.google.android.gms.common.a.m().g(context) == 0;
    }

    private static boolean c(Context context, String str) {
        try {
            String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
            if (!TextUtils.isEmpty(installerPackageName)) {
                if (installerPackageName.equalsIgnoreCase(str)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private static boolean d(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean e(Context context, String str) {
        if (d(context, "com.sec.android.app.samsungapps") && c(context, "com.sec.android.app.samsungapps")) {
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.samsungapps.com/appquery/appDetail.as?appId=" + str)));
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    private static void f(Context context, String str, Uri uri, c cVar) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage != null) {
            cVar.a();
            context.startActivity(launchIntentForPackage);
        } else {
            if (e(context, str)) {
                cVar.b();
                return;
            }
            try {
                cVar.b();
                context.startActivity(new Intent("android.intent.action.VIEW", uri));
            } catch (ActivityNotFoundException unused) {
                Journal.add("Android", "Unable to open market application");
            }
        }
    }

    public static void g(Context context) {
        f(context, "net.metaquotes.metatrader5", a(context, "mt5", "metaquotes.mt4.android", "install.metaquotes"), new b());
    }

    public static void h(Context context) {
        f(context, "net.metaquotes.economiccalendar", a(context, "tradays", "mt4android", "install.tradays"), new a());
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements c {
        b() {
        }

        @Override // ar2.c
        public void a() {
            qj0.s();
        }

        @Override // ar2.c
        public void b() {
        }
    }
}
