package defpackage;

import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class vk0 {
    public static synchronized String a(String str, String str2) {
        synchronized (vk0.class) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    String str3 = str.toUpperCase() + str2.toUpperCase() + "ForGetOhterMesangers4Ever";
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                        messageDigest.update(str3.getBytes());
                        byte[] digest = messageDigest.digest();
                        StringBuilder sb = new StringBuilder();
                        for (byte b : digest) {
                            sb.append(String.format("%02x", Integer.valueOf(b & 255)));
                        }
                        if (sb.length() != 32) {
                            sb.setLength(32);
                        }
                        return sb.toString().toUpperCase();
                    } catch (NoSuchAlgorithmException unused) {
                        return null;
                    }
                }
                return "";
            } finally {
            }
        }
    }
}
