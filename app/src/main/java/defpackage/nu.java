package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.io.File;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class nu {
    public static boolean a(Fragment fragment, int i) {
        return b(fragment, i, "*/*");
    }

    public static boolean b(Fragment fragment, int i, String str) {
        if (fragment == null || i <= 1 || fragment.H() == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(str);
        try {
            fragment.startActivityForResult(intent, i);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    public static boolean c(Fragment fragment, int i) {
        if (fragment != null && i > 1) {
            try {
                fragment.startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), i);
                return true;
            } catch (ActivityNotFoundException unused) {
            }
        }
        return false;
    }

    public static File d(Fragment fragment, int i) {
        FragmentActivity H;
        File h;
        if (fragment == null || i <= 1 || (H = fragment.H()) == null) {
            return null;
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(H.getPackageManager()) != null && (h = h(H, String.format("MT5-%d.jpg", Long.valueOf(System.currentTimeMillis())))) != null) {
            Uri fromFile = Uri.fromFile(h);
            if (fromFile != null) {
                fromFile = g93.b(H, H.getPackageName(), h);
            }
            if (fromFile == null) {
                return null;
            }
            intent.putExtra("output", fromFile);
            fragment.startActivityForResult(intent, i);
            return h;
        }
        return null;
    }

    public static Uri e(Context context) {
        File h = h(context, String.format("MT5-%d.jpg", Long.valueOf(System.currentTimeMillis())));
        if (h == null) {
            return null;
        }
        Uri fromFile = Uri.fromFile(h);
        return fromFile != null ? g93.b(context, context.getPackageName(), h) : fromFile;
    }

    public static Intent f(String str) {
        return g(str, true);
    }

    public static Intent g(String str, boolean z) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        if (z) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z);
        }
        intent.setType(str);
        return intent;
    }

    private static File h(Context context, String str) {
        File file = new File(context.getCacheDir(), "camera");
        if (file.exists() || file.mkdirs()) {
            return new File(file, str);
        }
        return null;
    }
}
