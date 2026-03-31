package net.metaquotes.metatrader4.ui.selected;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import defpackage.c03;
import defpackage.ms0;
import net.metaquotes.metatrader4.types.SelectedRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        SelectedRecord selectedRecord = (SelectedRecord) getTag();
        float measuredHeight = getMeasuredHeight();
        Paint paint = BaseSelectedView.v;
        float descent = ((measuredHeight - (paint.descent() - paint.ascent())) / 2.0f) - paint.ascent();
        float measuredWidth = getMeasuredWidth();
        float f2 = BaseSelectedView.A - BaseSelectedView.z;
        super.onDraw(canvas);
        if (selectedRecord == null || canvas == null) {
            return;
        }
        paint.setTextSize(BaseSelectedView.u * 22.0f);
        paint.setTypeface(ms0.a(2, getContext()));
        TextPaint textPaint = BaseSelectedView.w;
        textPaint.set(paint);
        if (selectedRecord.a() != 0.0d) {
            float f3 = f2 - (BaseSelectedView.z / 2.0f);
            setTextColor(selectedRecord.c());
            f = 2.0f;
            String n = c03.n(selectedRecord.a(), selectedRecord.d, 0);
            textPaint.getTextBounds(n, 0, n.length(), E);
            if (r15.width() > f3) {
                paint.setTextSize(((BaseSelectedView.u * 22.0f) * f3) / r15.width());
            }
            measuredWidth -= BaseSelectedView.z + paint.measureText(n);
            canvas.drawText(n, measuredWidth, descent, paint);
        } else {
            f = 2.0f;
        }
        paint.setTextSize(BaseSelectedView.u * 22.0f);
        if (selectedRecord.b() != 0.0d) {
            float f4 = f2 - (BaseSelectedView.z / f);
            float measuredWidth2 = getMeasuredWidth() - (BaseSelectedView.A + (BaseSelectedView.z / f));
            setTextColor(selectedRecord.c());
            String n2 = c03.n(selectedRecord.b(), selectedRecord.d, 0);
            textPaint.getTextBounds(n2, 0, n2.length(), E);
            if (r12.width() > f4) {
                paint.setTextSize(((BaseSelectedView.u * 22.0f) * f4) / r12.width());
            }
            float measureText = measuredWidth2 - paint.measureText(n2);
            canvas.drawText(n2, measureText, descent, paint);
            measuredWidth = measureText;
        }
        paint.setTextSize(BaseSelectedView.u * 22.0f);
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
