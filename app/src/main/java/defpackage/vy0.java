package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class vy0 extends xy0 {
    public vy0(Context context) {
        super(context);
    }

    @Override // d01.c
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

    @Override // defpackage.xy0, d01.c
    public int b(IndicatorInfo indicatorInfo) {
        return 1;
    }

    @Override // defpackage.xy0, d01.c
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
        return yn2.f(wrap.asDoubleBuffer().get(), 3);
    }

    @Override // d01.c
    public int getCount() {
        return 4;
    }

    @Override // d01.c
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

    @Override // defpackage.xy0, d01.c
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
