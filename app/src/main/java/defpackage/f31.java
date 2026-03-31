package defpackage;

import android.content.Context;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f31 extends g31 {
    private final IndicatorInfo.GraphInfo b;

    public f31(Context context) {
        super(context);
        this.b = new IndicatorInfo.GraphInfo();
    }

    @Override // m41.c
    public int a(int i) {
        return 0;
    }

    @Override // defpackage.g31, m41.c
    public int b(IndicatorInfo indicatorInfo) {
        return 4;
    }

    @Override // defpackage.g31, m41.c
    public void c(int i, IndicatorInfo indicatorInfo, IndicatorInfo.GraphInfo graphInfo) {
        IndicatorInfo.GraphInfo graphInfo2;
        List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
        if (list == null || (graphInfo2 = list.get(0)) == null) {
            return;
        }
        graphInfo2.width = graphInfo.width;
        graphInfo2.colors[i] = graphInfo.colors[0];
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
            int[] iArr = this.b.colors;
            iArr[0] = iArr[i];
        }
        return this.b;
    }

    @Override // defpackage.g31, m41.c
    public String j(Context context, int i) {
        return i != 0 ? i != 1 ? i != 2 ? context.getString(R.string.mfi_down_vol_up) : context.getString(R.string.mfi_up_vol_down) : context.getString(R.string.mfi_down_vol_down) : context.getString(R.string.mfi_up_vol_up);
    }
}
