package defpackage;

import android.content.Context;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.zip.CRC32;
import net.metaquotes.metatrader4.terminal.TerminalNative;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class mu2 {
    private String a(String str, long j) {
        long nextLong;
        long j2 = j - 1420070400;
        if (str != null) {
            CRC32 crc32 = new CRC32();
            crc32.update(33);
            crc32.update(str.getBytes());
            nextLong = crc32.getValue();
        } else {
            nextLong = new Random(System.currentTimeMillis()).nextLong();
        }
        return Long.toString(j2 | ((nextLong & 33554431) << 32) | 4755801206503243776L);
    }

    public static synchronized String c(Context context) {
        synchronized (mu2.class) {
            String str = null;
            if (context == null) {
                return null;
            }
            try {
                String androidID = TerminalNative.getAndroidID();
                if (androidID == null) {
                    return null;
                }
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(androidID.getBytes());
                    byte[] digest = messageDigest.digest();
                    StringBuilder sb = new StringBuilder();
                    for (byte b : digest) {
                        sb.append(Integer.toHexString(b & 255));
                    }
                    str = sb.toString();
                } catch (NoSuchAlgorithmException unused) {
                }
                return str;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String b(Context context) {
        return a(c(context), System.currentTimeMillis() / 1000);
    }
}
