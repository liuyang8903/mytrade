package net.metaquotes.metatrader4.ui.trade;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import defpackage.c03;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.TradeInfoRecord;
import net.metaquotes.metatrader4.ui.widgets.InfoViewWide;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class TradeInfoViewWide extends InfoViewWide {
    public TradeInfoViewWide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setInfo(TradeInfoRecord tradeInfoRecord) {
        Resources resources;
        super.b();
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null || tradeInfoRecord == null) {
            return;
        }
        a(resources.getString(R.string.balance), c03.n(tradeInfoRecord.b, tradeInfoRecord.a, 0));
        a(resources.getString(R.string.credit), c03.n(tradeInfoRecord.h, tradeInfoRecord.a, 0));
        a(resources.getString(R.string.equity), c03.n(tradeInfoRecord.g, tradeInfoRecord.a, 0));
        if (tradeInfoRecord.c != 0.0d) {
            a(resources.getString(R.string.margin), c03.n(tradeInfoRecord.c, tradeInfoRecord.a, 0));
        }
        if (tradeInfoRecord.d != 0.0d) {
            a(resources.getString(R.string.margin_free), c03.n(tradeInfoRecord.d, tradeInfoRecord.a, 0));
        }
        if (tradeInfoRecord.e != 0.0d) {
            a(resources.getString(R.string.margin_level), c03.f(tradeInfoRecord.e, 2));
        }
        invalidate();
    }

    public TradeInfoViewWide(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
