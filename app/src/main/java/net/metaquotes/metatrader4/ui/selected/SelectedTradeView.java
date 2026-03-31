package net.metaquotes.metatrader4.ui.selected;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import defpackage.c03;
import defpackage.ms0;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.SelectedRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SelectedTradeView extends View {
    private static final Paint m = new Paint();
    private static ColorStateList n = null;
    private static ColorStateList o = null;
    private static ColorStateList p = null;
    private static float q;

    public SelectedTradeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setupUI(context);
    }

    private void setTextColor(int i) {
        if (i == 1) {
            m.setColor(o.getColorForState(getDrawableState(), o.getDefaultColor()));
        } else if (i != 2) {
            m.setColor(n.getColorForState(getDrawableState(), n.getDefaultColor()));
        } else {
            m.setColor(p.getColorForState(getDrawableState(), p.getDefaultColor()));
        }
    }

    private void setupUI(Context context) {
        Resources resources = context.getResources();
        if (n == null) {
            q = resources.getDisplayMetrics().scaledDensity;
            Paint paint = m;
            paint.setAntiAlias(true);
            paint.setTypeface(ms0.a(1, context));
            n = resources.getColorStateList(R.color.symbol_color_unknown);
            o = resources.getColorStateList(R.color.symbol_color_up);
            p = resources.getColorStateList(R.color.symbol_color_down);
        }
    }

    protected void a(Canvas canvas, float f, boolean z, float f2, String[] strArr, int i) {
        String str;
        if (strArr[0] == null) {
            return;
        }
        Paint paint = m;
        paint.setTextSize(q * 25.0f);
        String str2 = strArr[1];
        float measureText = str2 == null ? 0.0f : paint.measureText(str2);
        float ascent = paint.ascent() + f2;
        paint.setTextSize(q * 17.0f);
        float measureText2 = measureText + paint.measureText(strArr[0]) + (q * 2.0f);
        if (i > 2 && (str = strArr[2]) != null) {
            measureText2 += paint.measureText(str) + (q * 2.0f);
        }
        float measuredWidth = z ? (getMeasuredWidth() / 2) + f : ((getMeasuredWidth() / 2) - f) - measureText2;
        canvas.drawText(strArr[0], measuredWidth, f2, paint);
        float measureText3 = paint.measureText(strArr[0]);
        float f3 = q;
        float f4 = measuredWidth + measureText3 + (f3 * 2.0f);
        paint.setTextSize(f3 * 25.0f);
        String str3 = strArr[1];
        if (str3 != null) {
            canvas.drawText(str3, f4, f2, paint);
            f4 += paint.measureText(strArr[1]) + (q * 2.0f);
        }
        if (i > 2) {
            paint.setTextSize(q * 15.0f);
            canvas.drawText(strArr[2], f4, (ascent - paint.ascent()) + (q * 2.0f), paint);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        SelectedTradeView selectedTradeView;
        Canvas canvas2;
        int v;
        int v2;
        String[] strArr = new String[3];
        try {
            SelectedRecord selectedRecord = (SelectedRecord) getTag();
            if (selectedRecord == null) {
                return;
            }
            Paint paint = m;
            paint.setTextSize(q * 25.0f);
            float measuredHeight = (getMeasuredHeight() - paint.ascent()) / 2.0f;
            if (selectedRecord.a() == 0.0d || (v2 = c03.v(selectedRecord.a(), selectedRecord.d, strArr)) <= 0) {
                selectedTradeView = this;
                canvas2 = canvas;
            } else {
                setTextColor(selectedRecord.c());
                selectedTradeView = this;
                canvas2 = canvas;
                selectedTradeView.a(canvas2, q * 16.0f, true, measuredHeight, strArr, v2);
            }
            if (selectedRecord.b() == 0.0d || (v = c03.v(selectedRecord.b(), selectedRecord.d, strArr)) <= 0) {
                return;
            }
            setTextColor(selectedRecord.c());
            selectedTradeView.a(canvas2, q * 16.0f, false, measuredHeight, strArr, v);
        } catch (ClassCastException unused) {
        }
    }

    public SelectedTradeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setupUI(context);
    }
}
