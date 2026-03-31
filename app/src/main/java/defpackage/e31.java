package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class e31 extends g31 {
    public e31(Context context) {
        super(context);
    }

    @Override // m41.c
    public int a(int i) {
        if (i == 0) {
            return R.string.period;
        }
        if (i == 1) {
            return R.string.indicator_deviation;
        }
        if (i == 2) {
            return R.string.shift;
        }
        if (i != 3) {
            return 0;
        }
        return R.string.apply_to;
    }

    @Override // defpackage.g31, m41.c
    public int b(IndicatorInfo indicatorInfo) {
        return 1;
    }

    @Override // defpackage.g31, m41.c
    public String d(int i, IndicatorInfo indicatorInfo) {
        if (i == 2) {
            List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
            if (list != null) {
                return String.valueOf(list.get(0).shift);
            }
            return null;
        }
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        if (i == 0) {
            return String.valueOf(wrap.asIntBuffer().get());
        }
        if (i != 1) {
            return null;
        }
        wrap.position(4);
        return c03.f(wrap.asDoubleBuffer().get(), 3);
    }

    @Override // m41.c
    public int getCount() {
        return 4;
    }

    @Override // m41.c
    public int getType(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 6;
        }
        if (i != 2) {
            return i != 3 ? 0 : 4;
        }
        return 2;
    }

    @Override // defpackage.g31, m41.c
    public void i(int i, Object obj, IndicatorInfo indicatorInfo) {
        if (i == 2) {
            List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
            if (list != null) {
                list.get(0).shift = ((Integer) obj).intValue();
                return;
            }
            return;
        }
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        if (i == 0) {
            wrap.asIntBuffer().put(((Integer) obj).intValue());
        } else if (i == 1) {
            wrap.position(4);
            wrap.asDoubleBuffer().put(((Double) obj).doubleValue());
        }
    }
}
