package defpackage;

import android.content.Context;
import java.util.List;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class n31 extends g31 {
    public n31(Context context) {
        super(context);
    }

    @Override // m41.c
    public int a(int i) {
        return 0;
    }

    @Override // defpackage.g31, m41.c
    public int b(IndicatorInfo indicatorInfo) {
        return 1;
    }

    @Override // defpackage.g31, m41.c
    public void c(int i, IndicatorInfo indicatorInfo, IndicatorInfo.GraphInfo graphInfo) {
        IndicatorInfo.GraphInfo graphInfo2;
        List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
        if (list == null || (graphInfo2 = list.get(1)) == null) {
            return;
        }
        graphInfo2.width = graphInfo.width;
        graphInfo2.colors[0] = graphInfo.colors[0];
    }

    @Override // m41.c
    public int getCount() {
        return 0;
    }

    @Override // m41.c
    public int getType(int i) {
        return 0;
    }
}
