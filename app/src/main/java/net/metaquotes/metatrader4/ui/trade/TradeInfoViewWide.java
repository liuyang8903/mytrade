package net.metaquotes.metatrader4.ui.trade;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import defpackage.yn2;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.TradeInfoRecord;
import net.metaquotes.metatrader4.ui.widgets.InfoViewWide;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        a(resources.getString(R.string.balance), yn2.n(tradeInfoRecord.b, tradeInfoRecord.a, 0));
        a(resources.getString(R.string.credit), yn2.n(tradeInfoRecord.h, tradeInfoRecord.a, 0));
        a(resources.getString(R.string.equity), yn2.n(tradeInfoRecord.g, tradeInfoRecord.a, 0));
        if (tradeInfoRecord.c != 0.0d) {
            a(resources.getString(R.string.margin), yn2.n(tradeInfoRecord.c, tradeInfoRecord.a, 0));
        }
        if (tradeInfoRecord.d != 0.0d) {
            a(resources.getString(R.string.margin_free), yn2.n(tradeInfoRecord.d, tradeInfoRecord.a, 0));
        }
        if (tradeInfoRecord.e != 0.0d) {
            a(resources.getString(R.string.margin_level), yn2.f(tradeInfoRecord.e, 2));
        }
        invalidate();
    }

    public TradeInfoViewWide(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
