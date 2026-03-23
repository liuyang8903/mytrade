package net.metaquotes.common.ui.WrappedPopup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ListViewWrap extends ListView {
    public ListViewWrap(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public int a() {
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return 0;
        }
        View view = null;
        int i = 0;
        for (int i2 = 0; i2 < adapter.getCount(); i2++) {
            view = adapter.getView(i2, view, this);
            if (view != null) {
                if (view instanceof ViewGroup) {
                    view.setLayoutParams(new AbsListView.LayoutParams(-2, -2));
                }
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredWidth = view.getMeasuredWidth();
                View findViewById = view.findViewById(R.id.check);
                if (findViewById != null) {
                    findViewById.measure(0, 0);
                    measuredWidth += findViewById.getMeasuredWidth();
                }
                if (measuredWidth > i) {
                    i = measuredWidth;
                }
            }
        }
        return i;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i, int i2) {
        try {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(a() + getPaddingLeft() + getPaddingRight(), 1073741824), i2);
        } catch (IllegalStateException | NullPointerException unused) {
            setMeasuredDimension(0, 0);
        }
    }

    public ListViewWrap(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
