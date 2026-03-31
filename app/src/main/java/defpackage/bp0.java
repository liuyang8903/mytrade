package defpackage;

import android.os.Build;
import java.io.File;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class bp0 {
    public static final boolean a(File file, File file2) {
        k61.e(file, "<this>");
        k61.e(file2, "toFile");
        return Build.VERSION.SDK_INT >= 26 ? w5.a.a(file, file2) : file.renameTo(file2);
    }
}
