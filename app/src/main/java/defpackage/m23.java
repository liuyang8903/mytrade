package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class m23 {
    private final Context a;

    public m23(Context context) {
        k61.e(context, "context");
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
        return f8.X(bArr, "", null, null, 0, null, new nv0() { // from class: l23
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                CharSequence f;
                f = m23.f(((Byte) obj).byteValue());
                return f;
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence f(byte b) {
        String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        k61.d(format, "format(...)");
        return format;
    }

    public final String b(String str) {
        String str2 = str + ";" + d() + ";" + c(this.a);
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = str2.getBytes(sl.b);
        k61.d(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        k61.b(digest);
        return e(digest);
    }
}
