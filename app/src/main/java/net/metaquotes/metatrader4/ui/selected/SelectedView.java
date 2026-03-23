package net.metaquotes.metatrader4.ui.selected;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import defpackage.ro0;
import defpackage.yn2;
import net.metaquotes.metatrader4.types.SelectedRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SelectedView extends BaseSelectedView {
    private static final Rect E = new Rect();

    public SelectedView(Context context) {
        super(context);
    }

    private void setTextColor(int i) {
        if (i == 1) {
            BaseSelectedView.v.setColor(BaseSelectedView.q);
        } else if (i != 2) {
            BaseSelectedView.v.setColor(BaseSelectedView.p);
        } else {
            BaseSelectedView.v.setColor(BaseSelectedView.r);
        }
    }

    @Override // net.metaquotes.metatrader4.ui.selected.BaseSelectedView, android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        float f2;
        SelectedRecord selectedRecord = (SelectedRecord) getTag();
        float measuredHeight = getMeasuredHeight();
        Paint paint = BaseSelectedView.v;
        float descent = ((measuredHeight - (paint.descent() - paint.ascent())) / 2.0f) - paint.ascent();
        float measuredWidth = getMeasuredWidth();
        float f3 = BaseSelectedView.A - BaseSelectedView.z;
        super.onDraw(canvas);
        if (selectedRecord == null || canvas == null) {
            return;
        }
        paint.setTextSize(BaseSelectedView.u * 22.0f);
        paint.setTypeface(ro0.a(2, getContext()));
        TextPaint textPaint = BaseSelectedView.w;
        textPaint.set(paint);
        if (selectedRecord.a() != 0.0d) {
            float f4 = f3 - (BaseSelectedView.z / 2.0f);
            setTextColor(selectedRecord.c());
            f = 2.0f;
            f2 = 22.0f;
            String n = yn2.n(selectedRecord.a(), selectedRecord.d, 0);
            textPaint.getTextBounds(n, 0, n.length(), E);
            if (r9.width() > f4) {
                paint.setTextSize(((BaseSelectedView.u * 22.0f) * f4) / r9.width());
            }
            measuredWidth -= BaseSelectedView.z + paint.measureText(n);
            canvas.drawText(n, measuredWidth, descent, paint);
        } else {
            f = 2.0f;
            f2 = 22.0f;
        }
        paint.setTextSize(BaseSelectedView.u * f2);
        if (selectedRecord.b() != 0.0d) {
            float f5 = f3 - (BaseSelectedView.z / f);
            float measuredWidth2 = getMeasuredWidth() - (BaseSelectedView.A + (BaseSelectedView.z / f));
            setTextColor(selectedRecord.c());
            String n2 = yn2.n(selectedRecord.b(), selectedRecord.d, 0);
            textPaint.getTextBounds(n2, 0, n2.length(), E);
            if (r10.width() > f5) {
                paint.setTextSize(((BaseSelectedView.u * f2) * f5) / r10.width());
            }
            float measureText = measuredWidth2 - paint.measureText(n2);
            canvas.drawText(n2, measureText, descent, paint);
            measuredWidth = measureText;
        }
        paint.setTextSize(BaseSelectedView.u * f2);
        String str = selectedRecord.b;
        if (str == null) {
            return;
        }
        String charSequence = TextUtils.ellipsize(str, textPaint, measuredWidth - BaseSelectedView.z, TextUtils.TruncateAt.END).toString();
        paint.setColor(this.m ? BaseSelectedView.t : BaseSelectedView.s);
        textPaint.set(paint);
        canvas.drawText(charSequence, BaseSelectedView.z, descent, textPaint);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), (int) (BaseSelectedView.u * 48.0f));
    }

    public SelectedView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SelectedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
