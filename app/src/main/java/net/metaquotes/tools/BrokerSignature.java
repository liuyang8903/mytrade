package net.metaquotes.tools;

import defpackage.tf2;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class BrokerSignature implements tf2 {
    private String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Integer.valueOf(b & 255)));
        }
        return sb.toString();
    }

    private native byte[] generate(byte[] bArr);

    @Override // defpackage.tf2
    public String a(String str) {
        byte[] generate = generate(str.getBytes(StandardCharsets.UTF_8));
        if (generate != null) {
            return b(generate);
        }
        return null;
    }
}
