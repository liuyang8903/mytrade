package net.metaquotes.metatrader4.tools;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import defpackage.eu2;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ExceptionHandler implements Thread.UncaughtExceptionHandler {
    public static boolean a = true;
    private static int b;
    private static String c;
    private static int d;
    private static String e;
    private static String f;

    private static void a(String str, String str2, Map map) {
        dump(str, str2, (String[]) map.keySet().toArray(new String[0]), (String[]) map.values().toArray(new String[0]));
    }

    private static void b(Thread thread, String str, Throwable th) {
        HashMap hashMap = new HashMap();
        hashMap.put("Java Heap", d + "MB");
        hashMap.put("Activity", e);
        hashMap.put("Render mode", f);
        hashMap.put("Thread", thread.getName());
        hashMap.put("Locale", Locale.getDefault().toString());
        a(str, new a().b(thread, th), hashMap);
    }

    public static void c(Thread thread, Throwable th) {
        b(thread, e(th), th);
        if (a) {
            return;
        }
        th.printStackTrace();
    }

    public static void d(Throwable th) {
        c(Thread.currentThread(), th);
    }

    private static native boolean dump(String str, String str2, String[] strArr, String[] strArr2);

    private static String e(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(th.toString());
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace.length > 0) {
            String className = stackTrace[0].getClassName();
            sb.append(" at ");
            sb.append(className);
            if (className.startsWith("net.metaquotes")) {
                sb.append(":");
                sb.append(stackTrace[0].getLineNumber());
            } else {
                sb.append(".");
                sb.append(stackTrace[0].getMethodName());
                sb.append("()");
            }
        }
        return sb.toString();
    }

    public static int f() {
        return b;
    }

    public static void g(Context context) {
        PackageInfo packageInfo;
        StringBuilder f2 = eu2.f();
        if (f2 != null) {
            initialize(context, f2.toString());
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo != null) {
            b = packageInfo.versionCode;
            c = packageInfo.versionName;
            a = (packageInfo.applicationInfo.flags & 2) == 0;
        } else {
            a = false;
            b = 0;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            d = activityManager.getMemoryClass();
        }
    }

    public static void h(String str) {
        e = str;
    }

    public static void i(String str) {
        f = str;
    }

    private static native boolean initialize(Context context, String str);

    public static native void setScreenInfo(String str);

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            Journal.add("Crashed", th.getMessage());
        } catch (Error unused) {
        }
        try {
            Journal.flush();
        } catch (Error unused2) {
        }
        c(thread, th);
        Process.killProcess(Process.myPid());
    }
}
