package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class mf1 extends jm2 {
    public static mf1 h(ByteBuffer byteBuffer) {
        return i(byteBuffer, new mf1());
    }

    public static mf1 i(ByteBuffer byteBuffer, mf1 mf1Var) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return mf1Var.f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public mf1 f(int i, ByteBuffer byteBuffer) {
        g(i, byteBuffer);
        return this;
    }

    public void g(int i, ByteBuffer byteBuffer) {
        c(i, byteBuffer);
    }

    public lf1 j(lf1 lf1Var, int i) {
        int b = b(6);
        if (b != 0) {
            return lf1Var.f(a(d(b) + (i * 4)), this.b);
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
