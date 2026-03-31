package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.format.Formatter;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class af0 {
    private final String c(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        String formatFileSize = Formatter.formatFileSize(context, statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
        k61.d(formatFileSize, "formatFileSize(...)");
        return formatFileSize;
    }

    public final String a(Context context) {
        k61.e(context, "context");
        try {
            return "Free space: " + c(context);
        } catch (Exception unused) {
            return "Unknown";
        }
    }

    public final String b() {
        return "Device: " + Build.BRAND + " " + Build.DEVICE + " (" + Build.DISPLAY + "), OS: " + Build.VERSION.RELEASE + " (" + Build.VERSION.CODENAME + "), SDK: " + Build.VERSION.SDK_INT;
    }
}
