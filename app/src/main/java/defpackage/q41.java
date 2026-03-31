package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class q41 extends g31 {
    public q41(Context context) {
        super(context);
    }

    @Override // m41.c
    public int a(int i) {
        return i != 0 ? R.string.maximum : R.string.step;
    }

    @Override // m41.c
    public int getCount() {
        return 2;
    }

    @Override // m41.c
    public int getType(int i) {
        return 6;
    }

    @Override // defpackage.g31
    protected void k(int i, Object obj, ByteBuffer byteBuffer) {
        DoubleBuffer asDoubleBuffer = byteBuffer.asDoubleBuffer();
        asDoubleBuffer.position(i);
        asDoubleBuffer.put(((Double) obj).doubleValue());
    }

    @Override // defpackage.g31
    protected String r(int i, ByteBuffer byteBuffer) {
        DoubleBuffer asDoubleBuffer = byteBuffer.asDoubleBuffer();
        asDoubleBuffer.position(i);
        return String.valueOf(asDoubleBuffer.get());
    }
}
