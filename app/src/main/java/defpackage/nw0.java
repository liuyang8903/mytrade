package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import net.metaquotes.metatrader4.types.TradeRecord;
import net.metaquotes.metatrader4.ui.trade.TradeRecordView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class nw0 extends TradeRecordView {
    public nw0(Context context) {
        super(context);
    }

    @Override // net.metaquotes.metatrader4.ui.trade.TradeRecordView
    protected void b(Canvas canvas) {
        byte b;
        double d;
        double d2;
        double d3;
        canvas.drawColor(TradeRecordView.M.getColorForState(getDrawableState(), TradeRecordView.M.getDefaultColor()));
        TradeRecord tradeRecord = (TradeRecord) getTag();
        if (tradeRecord == null || (b = tradeRecord.b) < 0 || b > 5) {
            return;
        }
        double pow = Math.pow(10.0d, -b);
        int i = tradeRecord.e;
        if (i == 0) {
            double d4 = tradeRecord.g;
            double d5 = d4 > 0.0d ? tradeRecord.n - d4 : 1000.0d;
            double d6 = tradeRecord.h;
            r5 = d6 > 0.0d ? d6 - tradeRecord.n : 1000.0d;
            d = d5;
        } else if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    d2 = tradeRecord.m;
                    d3 = tradeRecord.n;
                    r5 = d2 - d3;
                    d = 1000.0d;
                } else if (i != 5) {
                    d = 1000.0d;
                }
            }
            d2 = tradeRecord.n;
            d3 = tradeRecord.m;
            r5 = d2 - d3;
            d = 1000.0d;
        } else {
            double d7 = tradeRecord.g;
            d = d7 > 0.0d ? d7 - tradeRecord.n : 1000.0d;
            double d8 = tradeRecord.h;
            if (d8 > 0.0d) {
                r5 = tradeRecord.n - d8;
            }
        }
        if (r5 <= pow) {
            if (tradeRecord.d()) {
                TradeRecordView.x.setColor(TradeRecordView.I);
            } else {
                TradeRecordView.x.setColor(TradeRecordView.G);
            }
        } else if (d > pow) {
            TradeRecordView.x.setColor(TradeRecordView.M.getDefaultColor());
        } else if (tradeRecord.d()) {
            TradeRecordView.x.setColor(TradeRecordView.H);
        } else {
            TradeRecordView.x.setColor(TradeRecordView.F);
        }
        canvas.drawRect(0.0f, 0.0f, TradeRecordView.v * 4.0f, canvas.getHeight(), TradeRecordView.x);
    }

    @Override // net.metaquotes.metatrader4.ui.trade.TradeRecordView
    protected void h(String str, int i, Canvas canvas) {
        if (str == null || canvas == null) {
            return;
        }
        TextPaint textPaint = TradeRecordView.x;
        textPaint.setColor(i);
        textPaint.setTypeface(ro0.a(3, getContext()));
        textPaint.setTextSize(TradeRecordView.v * 13.0f);
        canvas.drawText(str, getMeasuredWidth() - (textPaint.measureText(str) + TradeRecordView.y), TradeRecordView.u - TradeRecordView.A, textPaint);
    }

    @Override // net.metaquotes.metatrader4.ui.trade.TradeRecordView
    protected void i(String str, Canvas canvas) {
        TradeRecord tradeRecord = (TradeRecord) getTag();
        if (tradeRecord == null || tradeRecord.e < 6) {
            super.i(str, canvas);
        }
    }

    @Override // net.metaquotes.metatrader4.ui.trade.TradeRecordView
    protected void j(String str, int i, Canvas canvas) {
        int i2;
        TradeRecord tradeRecord = (TradeRecord) getTag();
        if (tradeRecord == null || (i2 = tradeRecord.e) <= 1 || i2 >= 6) {
            TextPaint textPaint = TradeRecordView.x;
            textPaint.setColor(i);
            textPaint.setTextSize(TradeRecordView.v * 18.0f);
            textPaint.setTypeface(ro0.a(3, getContext()));
            canvas.drawText(str, (getMeasuredWidth() - textPaint.measureText(str)) - TradeRecordView.y, ((TradeRecordView.u - (textPaint.descent() - textPaint.ascent())) / 2.0f) - textPaint.ascent(), textPaint);
        }
    }

    @Override // net.metaquotes.metatrader4.ui.trade.TradeRecordView
    protected float k(String str, Canvas canvas) {
        TradeRecord tradeRecord = (TradeRecord) getTag();
        return (tradeRecord == null || tradeRecord.e <= 5) ? super.k(str, canvas) : super.k(tradeRecord.b(), canvas);
    }

    @Override // net.metaquotes.metatrader4.ui.trade.TradeRecordView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        TradeRecord tradeRecord = (TradeRecord) getTag();
        if (tradeRecord == null) {
            return;
        }
        p(yn2.d(tradeRecord.j), canvas);
    }

    protected void p(String str, Canvas canvas) {
        if (str == null || canvas == null) {
            return;
        }
        TextPaint textPaint = TradeRecordView.x;
        textPaint.setColor(TradeRecordView.K);
        textPaint.setTypeface(ro0.a(2, getContext()));
        textPaint.setTextSize(TradeRecordView.v * 13.0f);
        canvas.drawText(str, getMeasuredWidth() - (TradeRecordView.y + textPaint.measureText(str)), this.m, textPaint);
    }
}
