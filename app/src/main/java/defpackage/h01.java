package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class h01 extends xy0 {
    public h01(Context context) {
        super(context);
    }

    @Override // d01.c
    public int a(int i) {
        return i != 0 ? R.string.maximum : R.string.step;
    }

    @Override // d01.c
    public int getCount() {
        return 2;
    }

    @Override // d01.c
    public int getType(int i) {
        return 6;
    }

    @Override // defpackage.xy0
    protected void k(int i, Object obj, ByteBuffer byteBuffer) {
        DoubleBuffer asDoubleBuffer = byteBuffer.asDoubleBuffer();
        asDoubleBuffer.position(i);
        asDoubleBuffer.put(((Double) obj).doubleValue());
    }

    @Override // defpackage.xy0
    protected String r(int i, ByteBuffer byteBuffer) {
        DoubleBuffer asDoubleBuffer = byteBuffer.asDoubleBuffer();
        asDoubleBuffer.position(i);
        return String.valueOf(asDoubleBuffer.get());
    }
}
