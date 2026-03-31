package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class b41 extends g31 {
    public b41(Context context) {
        super(context);
    }

    @Override // m41.c
    public int a(int i) {
        return i != 0 ? i != 1 ? i != 2 ? R.string.apply_to : R.string.macd_sma : R.string.slow_ema : R.string.fast_ema;
    }

    @Override // m41.c
    public int getCount() {
        return 4;
    }

    @Override // m41.c
    public int getType(int i) {
        return i != 3 ? 1 : 4;
    }

    @Override // defpackage.g31
    public void k(int i, Object obj, ByteBuffer byteBuffer) {
        IntBuffer asIntBuffer = byteBuffer.asIntBuffer();
        if (i == 1) {
            asIntBuffer.position(1);
        } else if (i == 2) {
            asIntBuffer.position(2);
        }
        asIntBuffer.put(((Integer) obj).intValue());
    }

    @Override // defpackage.g31
    public String r(int i, ByteBuffer byteBuffer) {
        IntBuffer asIntBuffer = byteBuffer.asIntBuffer();
        if (i == 1) {
            asIntBuffer.position(1);
        } else if (i == 2) {
            asIntBuffer.position(2);
        }
        return String.valueOf(asIntBuffer.get());
    }
}
