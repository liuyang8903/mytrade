package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.nio.charset.StandardCharsets;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class i11 {
    private static String a;

    static {
        System.setProperty("http.keepAlive", "true");
    }

    public static String a() {
        return a;
    }

    public static String b(Context context) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException | RuntimeException e) {
            Journal.add("HttpLoader", "Can't get package: %1$s", e.getMessage());
            packageInfo = null;
        }
        if (packageInfo != null) {
            return packageInfo.versionName.substring(4);
        }
        return null;
    }

    public static void c(Context context) {
        String b = b(context);
        a = "MetaTrader 4 Android" + (ml1.j() ? " Tablet" : " Mobile") + "/4." + b + " (Android " + Build.VERSION.RELEASE + ")";
    }

    public static String d(String str) {
        return new String(str.getBytes(StandardCharsets.US_ASCII));
    }
}
