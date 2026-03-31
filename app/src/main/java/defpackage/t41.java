package defpackage;

import android.content.Context;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class t41 extends g31 {
    private final IndicatorInfo.GraphInfo b;

    public t41(Context context) {
        super(context);
        this.b = new IndicatorInfo.GraphInfo();
    }

    @Override // m41.c
    public int a(int i) {
        return 0;
    }

    @Override // defpackage.g31, m41.c
    public int b(IndicatorInfo indicatorInfo) {
        return 2;
    }

    @Override // defpackage.g31, m41.c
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

    @Override // m41.c
    public int getCount() {
        return 0;
    }

    @Override // m41.c
    public int getType(int i) {
        return 0;
    }

    @Override // defpackage.g31, m41.c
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

    @Override // defpackage.g31, m41.c
    public String j(Context context, int i) {
        return i == 1 ? context.getString(R.string.value_down) : context.getString(R.string.value_up);
    }
}
