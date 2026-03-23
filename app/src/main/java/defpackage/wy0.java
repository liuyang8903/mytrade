package defpackage;

import android.content.Context;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class wy0 extends xy0 {
    private final IndicatorInfo.GraphInfo b;

    public wy0(Context context) {
        super(context);
        this.b = new IndicatorInfo.GraphInfo();
    }

    @Override // d01.c
    public int a(int i) {
        return 0;
    }

    @Override // defpackage.xy0, d01.c
    public int b(IndicatorInfo indicatorInfo) {
        return 4;
    }

    @Override // defpackage.xy0, d01.c
    public void c(int i, IndicatorInfo indicatorInfo, IndicatorInfo.GraphInfo graphInfo) {
        IndicatorInfo.GraphInfo graphInfo2;
        List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
        if (list == null || (graphInfo2 = list.get(0)) == null) {
            return;
        }
        graphInfo2.width = graphInfo.width;
        graphInfo2.colors[i] = graphInfo.colors[0];
    }

    @Override // d01.c
    public int getCount() {
        return 0;
    }

    @Override // d01.c
    public int getType(int i) {
        return 0;
    }

    @Override // defpackage.xy0, d01.c
    public IndicatorInfo.GraphInfo h(int i, IndicatorInfo indicatorInfo) {
        List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
        if (list != null) {
            this.b.a(list.get(0));
            int[] iArr = this.b.colors;
            iArr[0] = iArr[i];
        }
        return this.b;
    }

    @Override // defpackage.xy0, d01.c
    public String j(Context context, int i) {
        return i != 0 ? i != 1 ? i != 2 ? context.getString(R.string.mfi_down_vol_up) : context.getString(R.string.mfi_up_vol_down) : context.getString(R.string.mfi_down_vol_down) : context.getString(R.string.mfi_up_vol_up);
    }
}
