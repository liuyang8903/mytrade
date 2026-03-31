package net.metaquotes.tools;

import defpackage.zq2;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class BrokerSignature implements zq2 {
    private String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Integer.valueOf(b & 255)));
        }
        return sb.toString();
    }

    private native byte[] generate(byte[] bArr);

    @Override // defpackage.zq2
    public String a(String str) {
        byte[] generate = generate(str.getBytes(StandardCharsets.UTF_8));
        if (generate != null) {
            return b(generate);
        }
        return null;
    }
}
