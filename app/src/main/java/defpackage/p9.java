package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import net.metaquotes.channels.CryptUtil;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class p9 {
    public static final p9 a = new p9();
    private static final byte[] b = {72, 111, 119, 50, 70, 111, 114, 101, 120, 39, 115, 53, 50, 51, 115, 116, 97, 116, 101, 100, 95, 116, 111, 115, 53, 51, 53, 52, 51, 116, 111, 112, 45, 118, 101, 114, 121, 46, 97, 116};

    private p9() {
    }

    public final String a(String... strArr) {
        v11.e(strArr, "values");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            for (String str : strArr) {
                byte[] bytes = str.getBytes(al.b);
                v11.d(bytes, "getBytes(...)");
                messageDigest.update(bytes);
            }
            messageDigest.update(b);
            return CryptUtil.b(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
