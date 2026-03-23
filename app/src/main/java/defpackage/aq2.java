package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class aq2 {
    private final Context a;

    public aq2(Context context) {
        v11.e(context, "context");
        this.a = context;
    }

    private final String c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName + ";" + packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final String d() {
        return Build.VERSION.SDK_INT + ";" + Build.VERSION.RELEASE;
    }

    private final String e(byte[] bArr) {
        return i8.N(bArr, "", null, null, 0, null, new lr0() { // from class: zp2
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                CharSequence f;
                f = aq2.f(((Byte) obj).byteValue());
                return f;
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence f(byte b) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        v11.d(format, "format(...)");
        return format;
    }

    public final String b(String str) {
        String str2 = str + ";" + d() + ";" + c(this.a);
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = str2.getBytes(al.b);
        v11.d(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        v11.b(digest);
        return e(digest);
    }
}
