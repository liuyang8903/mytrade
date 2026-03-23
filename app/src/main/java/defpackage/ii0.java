package defpackage;

import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ii0 {
    public static synchronized String a(String str, String str2) {
        synchronized (ii0.class) {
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
