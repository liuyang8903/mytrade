package net.metaquotes.metatrader4.ui.charts;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import defpackage.u20;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class h extends BaseAdapter {
    private static int[] o = {R.drawable.ic_change_symbol, R.drawable.ic_actionbar_new_order, R.drawable.ic_chart_indicator, R.drawable.ic_objects, R.drawable.ic_chart_cross, R.drawable.ic_chart_bars, R.drawable.ic_chart_candles, R.drawable.ic_chart_lines};
    private float m;
    private final Context n;

    public h(Context context) {
        this.n = context;
        if (context == null) {
            return;
        }
        this.m = context.getResources().getDisplayMetrics().scaledDensity;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return o.length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        int[] iArr = o;
        if (iArr == null || i < 0 || i >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i]);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!(view instanceof ImageView)) {
            view = new ImageView(this.n);
        }
        ((ImageView) view).setImageDrawable(new u20(this.n).c(o[i], R.color.trade_blue));
        int i2 = (int) (this.m * 8.0f);
        view.setPadding(i2, i2, i2, i2);
        return view;
    }
}
