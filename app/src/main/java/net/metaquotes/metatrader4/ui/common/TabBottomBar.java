package net.metaquotes.metatrader4.ui.common;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import defpackage.ml1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class TabBottomBar extends TabBar {
    private static final float s = ml1.a() * 5.0f;
    private static final float t;
    private static final float[] u;
    private static final float v;

    static {
        float a = ml1.a() * 18.0f;
        t = a;
        v = (float) (6.283185307179586d / a);
        u = new float[(int) a];
        int i = 0;
        while (true) {
            float[] fArr = u;
            if (i >= fArr.length - 1) {
                return;
            }
            fArr[i] = (float) ((s / 2.0f) * (Math.cos((-3.141592653589793d) + (v * i)) + 1.0d));
            i++;
        }
    }

    public TabBottomBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // net.metaquotes.metatrader4.ui.common.TabBar
    protected void a(Canvas canvas, Paint paint) {
        int i = 0;
        for (int i2 = 0; i2 < getSelected(); i2++) {
            i += getChildAt(i2).getWidth();
        }
        int measuredWidth = (int) (i + ((getChildAt(getSelected()).getMeasuredWidth() - t) / 2.0f));
        paint.setColor(-1);
        paint.setStrokeWidth(ml1.a());
        int i3 = 0;
        while (true) {
            float[] fArr = u;
            if (i3 >= fArr.length) {
                break;
            }
            canvas.drawLine(measuredWidth + i3, getMeasuredHeight() - fArr[i3], ((fArr.length - 1) - i3) + measuredWidth, getMeasuredHeight() - fArr[(fArr.length - 1) - i3], paint);
            i3++;
        }
        paint.setColor(TabBar.q);
        paint.setAntiAlias(true);
        int i4 = 1;
        while (true) {
            float[] fArr2 = u;
            if (i4 >= fArr2.length) {
                return;
            }
            canvas.drawLine(measuredWidth + r1, getMeasuredHeight() - fArr2[i4 - 1], measuredWidth + i4, getMeasuredHeight() - fArr2[i4], paint);
            i4++;
        }
    }

    @Override // net.metaquotes.metatrader4.ui.common.TabBar
    protected void b() {
        super.b();
    }

    public TabBottomBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
