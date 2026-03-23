package defpackage;

import android.content.Context;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class k01 extends xy0 {
    private final IndicatorInfo.GraphInfo b;

    public k01(Context context) {
        super(context);
        this.b = new IndicatorInfo.GraphInfo();
    }

    @Override // d01.c
    public int a(int i) {
        return 0;
    }

    @Override // defpackage.xy0, d01.c
    public int b(IndicatorInfo indicatorInfo) {
        return 2;
    }

    @Override // defpackage.xy0, d01.c
    public void c(int i, IndicatorInfo indicatorInfo, IndicatorInfo.GraphInfo graphInfo) {
        List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
        if (list != null) {
            IndicatorInfo.GraphInfo graphInfo2 = list.get(0);
            if (i == 1) {
                int[] iArr = graphInfo.colors;
                iArr[1] = iArr[0];
                iArr[0] = graphInfo2.colors[0];
            } else {
                graphInfo.colors[1] = graphInfo2.colors[1];
            }
            graphInfo2.a(graphInfo);
        }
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
            if (i == 1) {
                int[] iArr = this.b.colors;
                iArr[0] = iArr[1];
            }
        }
        return this.b;
    }

    @Override // defpackage.xy0, d01.c
    public String j(Context context, int i) {
        return i == 1 ? context.getString(R.string.value_down) : context.getString(R.string.value_up);
    }
}
