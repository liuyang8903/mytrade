package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class mf3 {
    private static final mf3 a = new hf3("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    private static final mf3 b = new hf3("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
    private static final mf3 c = new if3("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
    private static final mf3 d = new if3("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
    private static final mf3 e = new ff3("base16()", "0123456789ABCDEF");

    mf3() {
    }

    public static mf3 c() {
        return e;
    }

    abstract void a(Appendable appendable, byte[] bArr, int i, int i2);

    abstract int b(int i);

    public final String d(byte[] bArr, int i, int i2) {
        ed3.e(0, i2, bArr.length);
        StringBuilder sb = new StringBuilder(b(i2));
        try {
            a(sb, bArr, 0, i2);
            return sb.toString();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }
}
