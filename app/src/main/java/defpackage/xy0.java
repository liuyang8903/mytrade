package defpackage;

import android.content.Context;
import defpackage.d01;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.IndicatorInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class xy0 implements d01.c {
    private final Context a;

    protected xy0(Context context) {
        this.a = context;
    }

    @Override // d01.c
    public int b(IndicatorInfo indicatorInfo) {
        List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // d01.c
    public String d(int i, IndicatorInfo indicatorInfo) {
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        return r(i, wrap);
    }

    @Override // d01.c
    public int e(int i, IndicatorInfo indicatorInfo) {
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        return l(i, wrap);
    }

    @Override // d01.c
    public int f(int i, IndicatorInfo indicatorInfo) {
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        return q(i, wrap);
    }

    @Override // d01.c
    public MetaTraderSpinner.a g(int i) {
        return null;
    }

    @Override // d01.c
    public IndicatorInfo.GraphInfo h(int i, IndicatorInfo indicatorInfo) {
        List<IndicatorInfo.GraphInfo> list = indicatorInfo.graph;
        if (list != null) {
            return list.get(i);
        }
        return null;
    }

    @Override // d01.c
    public void i(int i, Object obj, IndicatorInfo indicatorInfo) {
        ByteBuffer wrap = ByteBuffer.wrap(indicatorInfo.data);
        wrap.order(ByteOrder.nativeOrder());
        k(i, obj, wrap);
    }

    @Override // d01.c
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

    @Override // d01.c
    public void c(int i, IndicatorInfo indicatorInfo, IndicatorInfo.GraphInfo graphInfo) {
    }

    protected void k(int i, Object obj, ByteBuffer byteBuffer) {
    }
}
