package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.List;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class cz0 extends xy0 {
    public cz0(Context context) {
        super(context);
    }

    @Override // d01.c
    public int a(int i) {
        if (i == 0) {
            return R.string.period;
        }
        if (i == 1) {
            return R.string.shift;
        }
        if (i == 2) {
            return R.string.indicator_deviation;
        }
        if (i == 3) {
            return R.string.method;
        }
        if (i != 4) {
            return 0;
        }
        return R.string.apply_to;
    }

    @Override // defpackage.xy0, d01.c
    public String d(int i, IndicatorInfo indicatorInfo) {
        if (i == 1) {
            List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
            if (list != null) {
                return String.valueOf(list.get(0).shift);
            }
            return null;
        }
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        if (i == 2) {
            wrap.position(8);
            return yn2.f(wrap.asDoubleBuffer().get(), 3);
        }
        IntBuffer asIntBuffer = wrap.asIntBuffer();
        if (i == 0) {
            return String.valueOf(asIntBuffer.get());
        }
        asIntBuffer.position(1);
        return s(asIntBuffer.get());
    }

    @Override // defpackage.xy0, d01.c
    public int f(int i, IndicatorInfo indicatorInfo) {
        if (i != 3) {
            return 0;
        }
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        IntBuffer asIntBuffer = wrap.asIntBuffer();
        asIntBuffer.position(1);
        return asIntBuffer.get();
    }

    @Override // defpackage.xy0, d01.c
    public MetaTraderSpinner.a g(int i) {
        return m();
    }

    @Override // d01.c
    public int getCount() {
        return 5;
    }

    @Override // d01.c
    public int getType(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 6;
        }
        if (i != 3) {
            return i != 4 ? 0 : 4;
        }
        return 5;
    }

    @Override // defpackage.xy0, d01.c
    public void i(int i, Object obj, IndicatorInfo indicatorInfo) {
        if (i == 1) {
            List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
            if (list != null) {
                list.get(0).shift = ((Integer) obj).intValue();
                return;
            }
            return;
        }
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        if (i == 2) {
            wrap.position(8);
            wrap.asDoubleBuffer().put(((Double) obj).doubleValue());
            return;
        }
        IntBuffer asIntBuffer = wrap.asIntBuffer();
        if (i == 0) {
            asIntBuffer.put(((Integer) obj).intValue());
        } else {
            asIntBuffer.position(1);
            asIntBuffer.put(((Integer) obj).intValue());
        }
    }

    @Override // defpackage.xy0, d01.c
    public String j(Context context, int i) {
        return i == 0 ? context.getString(R.string.upper_band) : context.getString(R.string.lower_band);
    }
}
