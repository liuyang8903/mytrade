package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import net.metaquotes.channels.CryptUtil;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class m9 {
    public static final m9 a = new m9();
    private static final byte[] b = {72, 111, 119, 50, 70, 111, 114, 101, 120, 39, 115, 53, 50, 51, 115, 116, 97, 116, 101, 100, 95, 116, 111, 115, 53, 51, 53, 52, 51, 116, 111, 112, 45, 118, 101, 114, 121, 46, 97, 116};

    private m9() {
    }

    public final String a(String... strArr) {
        k61.e(strArr, "values");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            for (String str : strArr) {
                byte[] bytes = str.getBytes(sl.b);
                k61.d(bytes, "getBytes(...)");
                messageDigest.update(bytes);
            }
            messageDigest.update(b);
            return CryptUtil.b(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
