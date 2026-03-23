package net.metaquotes.metatrader4.ui.history;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import defpackage.yn2;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.HistoryInfoRecord;
import net.metaquotes.metatrader4.ui.widgets.InfoViewWide;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        a(resources.getString(R.string.profit), yn2.n(historyInfoRecord.a, historyInfoRecord.f, 0));
        a(resources.getString(R.string.credit), yn2.n(historyInfoRecord.b, historyInfoRecord.f, 0));
        a(resources.getString(R.string.deposit), yn2.n(historyInfoRecord.c, historyInfoRecord.f, 0));
        a(resources.getString(R.string.withdrawal), yn2.n(historyInfoRecord.d, historyInfoRecord.f, 0));
        invalidate();
    }

    public HistoryInfoViewWide(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
