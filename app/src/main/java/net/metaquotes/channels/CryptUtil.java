package net.metaquotes.channels;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class CryptUtil {
    public static byte[] a(String str, int i) {
        CryptUtil cryptUtil = new CryptUtil();
        byte[] bytes = str.getBytes();
        return cryptUtil.encryptAES(bytes, bytes.length, i);
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Integer.valueOf(b & 255)));
        }
        return sb.toString();
    }

    public native byte[] encryptAES(byte[] bArr, int i, int i2);
}
