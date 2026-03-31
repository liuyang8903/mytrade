package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.widget.Toast;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.ExceptionHandler;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class et2 extends lb3 {
    private final String i(Context context, String str) {
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append("\n\n");
        }
        sb.append("MetaTrader 4 Android build " + ExceptionHandler.f() + "\n\n");
        sb.append("ro.product.manufacturer: " + Build.MANUFACTURER + "\n");
        sb.append("ro.product.brand: " + Build.BRAND + "\n");
        sb.append("ro.product.model: " + Build.MODEL + "\n");
        sb.append("ro.product.name: " + Build.PRODUCT + "\n");
        sb.append("ro.product.device: " + Build.DEVICE + "\n");
        sb.append("ro.product.board: " + Build.BOARD + "\n");
        sb.append("ro.build.display.id: " + Build.DISPLAY + "\n");
        sb.append("ro.build.version.release: " + Build.VERSION.RELEASE + "\n");
        sb.append("ro.build.version.codename: " + Build.VERSION.CODENAME + "\n");
        int i = Build.VERSION.SDK_INT;
        sb.append("ro.build.version.sdk: " + i + "\n");
        sb.append("ro.hardware: " + Build.HARDWARE + "\n");
        sb.append("ro.bootloader: " + Build.BOOTLOADER + "\n");
        sb.append("ro.build.user: " + Build.USER + "\n");
        if (i >= 31) {
            str2 = Build.SOC_MANUFACTURER;
            sb.append("SOC_MANUFACTURER: " + str2 + "\n");
            str3 = Build.SOC_MODEL;
            sb.append("SOC_MODEL: " + str3 + "\n");
        }
        String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
        k61.d(strArr, "SUPPORTED_32_BIT_ABIS");
        sb.append("ro.product.cpu.abilist32: " + f8.Y(strArr, ", ", null, null, 0, null, new nv0() { // from class: ct2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                CharSequence j;
                j = et2.j((String) obj);
                return j;
            }
        }, 30, null) + "\n");
        String[] strArr2 = Build.SUPPORTED_64_BIT_ABIS;
        k61.d(strArr2, "SUPPORTED_64_BIT_ABIS");
        sb.append("ro.product.cpu.abilist64: " + f8.Y(strArr2, ", ", null, null, 0, null, new nv0() { // from class: dt2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                CharSequence k;
                k = et2.k((String) obj);
                return k;
            }
        }, 30, null) + "\n");
        sb.append("UID: " + Process.myUid() + "\n");
        String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        return sb2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence j(String str) {
        k61.b(str);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence k(String str) {
        k61.b(str);
        return str;
    }

    public final String l(Context context) {
        k61.e(context, "context");
        return zs2.c() ? zs2.b() : context.getString(R.string.device_not_supported);
    }

    public final void m(Context context) {
        k61.e(context, "context");
        String i = i(context, zs2.b());
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/html");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{"support@metaquotes.net"});
        intent.putExtra("android.intent.extra.SUBJECT", "MT4 Android: Error on startup.");
        intent.putExtra("android.intent.extra.TEXT", i);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        } else {
            Toast.makeText(context, "No email client installed", 0).show();
        }
    }
}
