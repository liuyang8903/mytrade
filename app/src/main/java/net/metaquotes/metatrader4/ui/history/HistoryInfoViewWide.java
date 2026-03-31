package net.metaquotes.metatrader4.ui.history;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import defpackage.c03;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.HistoryInfoRecord;
import net.metaquotes.metatrader4.ui.widgets.InfoViewWide;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class HistoryInfoViewWide extends InfoViewWide {
    public HistoryInfoViewWide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setInfo(HistoryInfoRecord historyInfoRecord) {
        Resources resources;
        super.b();
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null || historyInfoRecord == null) {
            return;
        }
        a(resources.getString(R.string.profit), c03.n(historyInfoRecord.a, historyInfoRecord.f, 0));
        a(resources.getString(R.string.credit), c03.n(historyInfoRecord.b, historyInfoRecord.f, 0));
        a(resources.getString(R.string.deposit), c03.n(historyInfoRecord.c, historyInfoRecord.f, 0));
        a(resources.getString(R.string.withdrawal), c03.n(historyInfoRecord.d, historyInfoRecord.f, 0));
        invalidate();
    }

    public HistoryInfoViewWide(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
