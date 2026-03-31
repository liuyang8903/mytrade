package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.List;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class x31 extends g31 {
    public x31(Context context) {
        super(context);
    }

    @Override // m41.c
    public int a(int i) {
        if (i == 0) {
            return R.string.period;
        }
        if (i == 1) {
            return R.string.shift;
        }
        if (i == 2) {
            return R.string.method;
        }
        if (i != 3) {
            return 0;
        }
        return R.string.apply_to;
    }

    @Override // defpackage.g31, m41.c
    public String d(int i, IndicatorInfo indicatorInfo) {
        List<IndicatorInfo.GraphInfo> list;
        return (i != 1 || (list = indicatorInfo.graph) == null) ? super.d(i, indicatorInfo) : String.valueOf(list.get(0).shift);
    }

    @Override // defpackage.g31, m41.c
    public MetaTraderSpinner.a g(int i) {
        return m();
    }

    @Override // m41.c
    public int getCount() {
        return 4;
    }

    @Override // m41.c
    public int getType(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 1 : 4;
        }
        return 5;
    }

    @Override // defpackage.g31, m41.c
    public void i(int i, Object obj, IndicatorInfo indicatorInfo) {
        if (i != 1) {
            super.i(i, obj, indicatorInfo);
            return;
        }
        List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
        if (list != null) {
            list.get(0).shift = ((Integer) obj).intValue();
        }
    }

    @Override // defpackage.g31
    protected void k(int i, Object obj, ByteBuffer byteBuffer) {
        IntBuffer asIntBuffer = byteBuffer.asIntBuffer();
        if (i == 2) {
            asIntBuffer.position(1);
        }
        asIntBuffer.put(((Integer) obj).intValue());
    }

    @Override // defpackage.g31
    protected int q(int i, ByteBuffer byteBuffer) {
        if (i != 2) {
            return 0;
        }
        IntBuffer asIntBuffer = byteBuffer.asIntBuffer();
        asIntBuffer.position(1);
        return asIntBuffer.get();
    }

    @Override // defpackage.g31
    protected String r(int i, ByteBuffer byteBuffer) {
        IntBuffer asIntBuffer = byteBuffer.asIntBuffer();
        if (i == 0) {
            return String.valueOf(asIntBuffer.get());
        }
        if (i != 2) {
            return null;
        }
        asIntBuffer.position(1);
        return s(asIntBuffer.get());
    }
}
