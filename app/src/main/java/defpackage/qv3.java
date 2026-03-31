package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class qv3 {
    private static final qv3 a = new lv3("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    private static final qv3 b = new lv3("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
    private static final qv3 c = new mv3("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
    private static final qv3 d = new mv3("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
    private static final qv3 e = new jv3("base16()", "0123456789ABCDEF");

    qv3() {
    }

    public static qv3 c() {
        return e;
    }

    abstract void a(Appendable appendable, byte[] bArr, int i, int i2);

    abstract int b(int i);

    public final String d(byte[] bArr, int i, int i2) {
        it3.e(0, i2, bArr.length);
        StringBuilder sb = new StringBuilder(b(i2));
        try {
            a(sb, bArr, 0, i2);
            return sb.toString();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }
}
