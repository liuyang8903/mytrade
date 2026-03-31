package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class m31 extends g31 {
    public m31(Context context) {
        super(context);
    }

    @Override // m41.c
    public int a(int i) {
        if (i == 0) {
            return R.string.period;
        }
        if (i == 1) {
            return R.string.method;
        }
        if (i != 2) {
            return 0;
        }
        return R.string.apply_to;
    }

    @Override // defpackage.g31, m41.c
    public int f(int i, IndicatorInfo indicatorInfo) {
        if (i != 1) {
            return 0;
        }
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        IntBuffer asIntBuffer = wrap.asIntBuffer();
        asIntBuffer.position(1);
        return asIntBuffer.get();
    }

    @Override // defpackage.g31, m41.c
    public MetaTraderSpinner.a g(int i) {
        return m();
    }

    @Override // m41.c
    public int getCount() {
        return 3;
    }

    @Override // m41.c
    public int getType(int i) {
        if (i == 0) {
            return 1;
        }
        if (i != 1) {
            return i != 2 ? 0 : 4;
        }
        return 5;
    }

    @Override // defpackage.g31, m41.c
    public String j(Context context, int i) {
        return i == 0 ? context.getString(R.string.upper_band) : context.getString(R.string.lower_band);
    }

    @Override // defpackage.g31
    public void k(int i, Object obj, ByteBuffer byteBuffer) {
        IntBuffer asIntBuffer = byteBuffer.asIntBuffer();
        if (i == 0) {
            asIntBuffer.put(((Integer) obj).intValue());
        } else {
            asIntBuffer.position(1);
            asIntBuffer.put(((Integer) obj).intValue());
        }
    }

    @Override // defpackage.g31
    public String r(int i, ByteBuffer byteBuffer) {
        IntBuffer asIntBuffer = byteBuffer.asIntBuffer();
        if (i == 0) {
            return String.valueOf(asIntBuffer.get());
        }
        asIntBuffer.position(1);
        return s(asIntBuffer.get());
    }
}
