package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class kl1 extends oy2 {
    public static kl1 h(ByteBuffer byteBuffer) {
        return i(byteBuffer, new kl1());
    }

    public static kl1 i(ByteBuffer byteBuffer, kl1 kl1Var) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return kl1Var.f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public kl1 f(int i, ByteBuffer byteBuffer) {
        g(i, byteBuffer);
        return this;
    }

    public void g(int i, ByteBuffer byteBuffer) {
        c(i, byteBuffer);
    }

    public jl1 j(jl1 jl1Var, int i) {
        int b = b(6);
        if (b != 0) {
            return jl1Var.f(a(d(b) + (i * 4)), this.b);
        }
        return null;
    }

    public int k() {
        int b = b(6);
        if (b != 0) {
            return e(b);
        }
        return 0;
    }

    public int l() {
        int b = b(4);
        if (b != 0) {
            return this.b.getInt(b + this.a);
        }
        return 0;
    }
}
