package net.metaquotes.metatrader4.ui.trade;

import android.content.Context;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.TradeRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class CloseByList extends LinearLayout implements View.OnClickListener {
    private ListAdapter m;
    private int n;
    private int o;
    private View p;
    private c q;
    private DataSetObserver r;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CloseByList.this.c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CloseByList.this.c();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class b extends FrameLayout {
        public b(Context context) {
            super(context);
            View.inflate(context, R.layout.control_close_by_line, this);
        }

        protected void a(boolean z) {
            View findViewById = findViewById(R.id.divider);
            if (findViewById != null) {
                findViewById.setBackgroundResource(z ? R.color.color_list_divider_selected : R.color.color_list_divider);
            }
        }

        protected void b(boolean z) {
            CloseByRecordView closeByRecordView = (CloseByRecordView) findViewById(R.id.close_by_record);
            if (closeByRecordView != null) {
                closeByRecordView.setChecked(z);
            }
        }

        protected void c(int i) {
            CloseByRecordView closeByRecordView = (CloseByRecordView) findViewById(R.id.close_by_record);
            if (closeByRecordView != null) {
                closeByRecordView.setCheckable(i == 1);
            }
        }

        @Override // android.view.View
        public Object getTag() {
            View findViewById = findViewById(R.id.close_by_record);
            if (findViewById == null) {
                return null;
            }
            return findViewById.getTag();
        }

        @Override // android.view.View
        public void setTag(Object obj) {
            View findViewById = findViewById(R.id.close_by_record);
            if (findViewById != null) {
                findViewById.setTag(obj);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface c {
        void p(int i);
    }

    public CloseByList(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = 0;
        this.p = null;
        this.q = null;
        this.r = new a();
        c();
    }

    private void b() {
        View view;
        View view2 = this.p;
        if (view2 != null) {
            view2.setBackgroundResource(R.color.color_list_divider);
        }
        for (int i = 0; i < getChildCount(); i++) {
            b bVar = (b) getChildAt(i);
            TradeRecord tradeRecord = (TradeRecord) bVar.getTag();
            if (tradeRecord != null) {
                if (this.o == tradeRecord.c && this.n == 1) {
                    bVar.b(true);
                    bVar.a(true);
                    if (i > 0) {
                        ((b) getChildAt(i - 1)).a(true);
                    }
                    if (i == 0 && (view = this.p) != null) {
                        view.setBackgroundResource(R.color.color_list_divider_selected);
                    }
                } else {
                    bVar.b(false);
                    bVar.a(false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        c cVar;
        b bVar;
        if (this.m == null) {
            removeAllViewsInLayout();
            return;
        }
        while (getChildCount() > this.m.getCount()) {
            removeViewAt(0);
        }
        boolean z = false;
        for (int i = 0; i < this.m.getCount(); i++) {
            TradeRecord tradeRecord = (TradeRecord) this.m.getItem(i);
            if (i == getChildCount()) {
                bVar = new b(getContext());
                bVar.setClickable(true);
                bVar.setOnClickListener(this);
                addView(bVar);
            } else {
                bVar = (b) getChildAt(i);
            }
            bVar.setTag(tradeRecord);
            bVar.c(this.n);
            if (tradeRecord.c == this.o) {
                bVar.b(true);
                z = true;
            } else {
                bVar.b(false);
            }
        }
        if (z || (cVar = this.q) == null) {
            return;
        }
        this.o = 0;
        cVar.p(0);
    }

    public int getSelectedOrder() {
        return this.o;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        TradeRecord tradeRecord = (TradeRecord) view.getTag();
        if (tradeRecord == null) {
            return;
        }
        this.o = tradeRecord.c;
        b();
        c cVar = this.q;
        if (cVar != null) {
            cVar.p(this.o);
        }
    }

    public void setAdapter(ListAdapter listAdapter) {
        ListAdapter listAdapter2 = this.m;
        if (listAdapter2 != null) {
            listAdapter2.unregisterDataSetObserver(this.r);
        }
        this.m = listAdapter;
        listAdapter.registerDataSetObserver(this.r);
        c();
    }

    public void setChoiceMode(int i) {
        this.n = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            ((b) getChildAt(i2)).c(i);
        }
        b();
    }

    public void setOnOrderSelectedListener(c cVar) {
        this.q = cVar;
    }

    public void setSelectedOrder(int i) {
        this.o = i;
        b();
        c cVar = this.q;
        if (cVar != null) {
            cVar.p(i);
        }
    }

    public void setTopDivider(View view) {
        this.p = view;
    }

    public CloseByList(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = 0;
        this.p = null;
        this.q = null;
        this.r = new a();
        c();
    }
}
