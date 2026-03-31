package defpackage;

import android.content.Context;
import defpackage.m41;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class g31 implements m41.c {
    private final Context a;

    protected g31(Context context) {
        this.a = context;
    }

    @Override // m41.c
    public int b(IndicatorInfo indicatorInfo) {
        List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // m41.c
    public String d(int i, IndicatorInfo indicatorInfo) {
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        return r(i, wrap);
    }

    @Override // m41.c
    public int e(int i, IndicatorInfo indicatorInfo) {
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        return l(i, wrap);
    }

    @Override // m41.c
    public int f(int i, IndicatorInfo indicatorInfo) {
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        return q(i, wrap);
    }

    @Override // m41.c
    public MetaTraderSpinner.a g(int i) {
        return null;
    }

    @Override // m41.c
    public IndicatorInfo.GraphInfo h(int i, IndicatorInfo indicatorInfo) {
        List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
        if (list != null) {
            return list.get(i);
        }
        return null;
    }

    @Override // m41.c
    public void i(int i, Object obj, IndicatorInfo indicatorInfo) {
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        k(i, obj, wrap);
    }

    @Override // m41.c
    public String j(Context context, int i) {
        return context.getString(R.string.style);
    }

    protected int l(int i, ByteBuffer byteBuffer) {
        return 0;
    }

    protected MetaTraderSpinner.a m() {
        MetaTraderSpinner.a aVar = new MetaTraderSpinner.a(this.a, R.layout.record_param_spinner, R.id.param_title);
        aVar.setDropDownViewResource(R.layout.record_param_spinner_dropdown);
        aVar.add(this.a.getString(R.string.simple));
        aVar.add(this.a.getString(R.string.exponential));
        aVar.add(this.a.getString(R.string.smoothed));
        aVar.add(this.a.getString(R.string.linear_weight));
        return aVar;
    }

    protected int n() {
        return 4;
    }

    protected MetaTraderSpinner.a o() {
        MetaTraderSpinner.a aVar = new MetaTraderSpinner.a(this.a, R.layout.record_param_spinner, R.id.param_title);
        aVar.setDropDownViewResource(R.layout.record_param_spinner_dropdown);
        aVar.add(this.a.getString(R.string.price_low_high));
        aVar.add(this.a.getString(R.string.price_close_close));
        return aVar;
    }

    protected int p() {
        return 2;
    }

    protected int q(int i, ByteBuffer byteBuffer) {
        return 0;
    }

    protected String r(int i, ByteBuffer byteBuffer) {
        return null;
    }

    protected String s(int i) {
        return i != 1 ? i != 2 ? i != 3 ? this.a.getString(R.string.simple) : this.a.getString(R.string.linear_weight) : this.a.getString(R.string.smoothed) : this.a.getString(R.string.exponential);
    }

    protected String t(int i) {
        return i != 1 ? this.a.getString(R.string.price_low_high) : this.a.getString(R.string.price_close_close);
    }

    @Override // m41.c
    public void c(int i, IndicatorInfo indicatorInfo, IndicatorInfo.GraphInfo graphInfo) {
    }

    protected void k(int i, Object obj, ByteBuffer byteBuffer) {
    }
}
