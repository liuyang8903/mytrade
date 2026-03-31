package defpackage;

import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class v12 extends s12 {
    public static final List a(Path path, String str) {
        DirectoryStream newDirectoryStream;
        k61.e(path, "<this>");
        k61.e(str, "glob");
        newDirectoryStream = Files.newDirectoryStream(path, str);
        try {
            DirectoryStream a = u12.a(newDirectoryStream);
            k61.b(a);
            List v0 = j20.v0(a);
            q10.a(newDirectoryStream, null);
            return v0;
        } finally {
        }
    }

    public static /* synthetic */ List b(Path path, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "*";
        }
        return a(path, str);
    }
}
