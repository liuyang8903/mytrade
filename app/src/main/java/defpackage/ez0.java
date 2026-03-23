package defpackage;

import android.content.Context;
import java.util.List;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ez0 extends xy0 {
    public ez0(Context context) {
        super(context);
    }

    @Override // d01.c
    public int a(int i) {
        return 0;
    }

    @Override // defpackage.xy0, d01.c
    public int b(IndicatorInfo indicatorInfo) {
        return 1;
    }

    @Override // defpackage.xy0, d01.c
    public void c(int i, IndicatorInfo indicatorInfo, IndicatorInfo.GraphInfo graphInfo) {
        IndicatorInfo.GraphInfo graphInfo2;
        List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
        if (list == null || (graphInfo2 = list.get(1)) == null) {
            return;
        }
        graphInfo2.width = graphInfo.width;
        graphInfo2.colors[0] = graphInfo.colors[0];
    }

    @Override // d01.c
    public int getCount() {
        return 0;
    }

    @Override // d01.c
    public int getType(int i) {
        return 0;
    }
}
