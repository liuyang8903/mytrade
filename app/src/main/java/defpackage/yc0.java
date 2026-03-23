package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.format.Formatter;
import java.io.File;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class yc0 {
    private final String c(Context context) {
        File[] g = c70.g(context, null);
        v11.d(g, "getExternalFilesDirs(...)");
        if (g.length <= 1) {
            return null;
        }
        StatFs statFs = new StatFs(g[1].getPath());
        return Formatter.formatFileSize(context, statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
    }

    private final String d(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        String formatFileSize = Formatter.formatFileSize(context, statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
        v11.d(formatFileSize, "formatFileSize(...)");
        return formatFileSize;
    }

    public final String a(Context context) {
        String str;
        v11.e(context, "context");
        try {
            String d = d(context);
            String c = c(context);
            if (c == null) {
                str = "";
            } else {
                str = ", External: " + c;
            }
            return "Free space: Internal: " + d + str;
        } catch (Exception unused) {
            return "Unknown";
        }
    }

    public final String b() {
        return "Device: " + Build.BRAND + " " + Build.DEVICE + " (" + Build.DISPLAY + "), OS: " + Build.VERSION.RELEASE + " (" + Build.VERSION.CODENAME + "), SDK: " + Build.VERSION.SDK_INT;
    }
}
