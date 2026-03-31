package defpackage;

import java.io.File;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class i61 {
    public static final g61 a(File file) {
        k61.e(file, "file");
        String absolutePath = file.getCanonicalFile().getAbsolutePath();
        k61.d(absolutePath, "file.canonicalFile.absolutePath");
        return h61.a(absolutePath);
    }
}
