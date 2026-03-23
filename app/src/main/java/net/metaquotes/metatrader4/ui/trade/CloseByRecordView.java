package net.metaquotes.metatrader4.ui.trade;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import net.metaquotes.metatrader4.types.TradeRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class CloseByRecordView extends TradeRecordView {
    private boolean N;
    private boolean O;

    public CloseByRecordView(Context context) {
        super(context);
        this.N = false;
        this.O = false;
    }

    @Override // net.metaquotes.metatrader4.ui.trade.TradeRecordView
    protected void b(Canvas canvas) {
        if (this.N && this.O) {
            canvas.drawColor(TradeRecordView.L);
        }
        super.b(canvas);
    }

    @Override // net.metaquotes.metatrader4.ui.trade.TradeRecordView
    protected float k(String str, Canvas canvas) {
        StringBuilder sb = new StringBuilder("#");
        TradeRecord tradeRecord = (TradeRecord) getTag();
        if (tradeRecord == null) {
            throw new IllegalStateException();
        }
        sb.append(tradeRecord.c);
        sb.append(", ");
        return super.k(sb.toString(), canvas);
    }

    public void setCheckable(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setChecked(boolean z) {
        this.N = z;
        invalidate();
    }

    public CloseByRecordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.N = false;
        this.O = false;
    }

    public CloseByRecordView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.N = false;
        this.O = false;
    }
}
