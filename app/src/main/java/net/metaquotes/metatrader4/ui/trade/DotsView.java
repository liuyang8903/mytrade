package net.metaquotes.metatrader4.ui.trade;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import defpackage.ml1;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class DotsView extends View {
    private final RectF m;
    private final Paint n;

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = new RectF();
        this.n = new Paint();
        a();
    }

    private void a() {
        Resources resources = getResources();
        if (resources == null) {
            return;
        }
        this.n.setColor(resources.getColor(R.color.color_list_divider));
        this.n.setAntiAlias(true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int c = (int) ml1.c(8.0f, getResources());
        float c2 = ml1.c(2.5f, getResources());
        int width = getWidth() / c;
        this.m.bottom = getHeight();
        RectF rectF = this.m;
        rectF.top = rectF.bottom - c2;
        for (int i = 0; i < width; i++) {
            RectF rectF2 = this.m;
            float f = i * c;
            rectF2.left = f - c2;
            rectF2.right = f;
            canvas.drawOval(rectF2, this.n);
        }
    }

    public DotsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new RectF();
        this.n = new Paint();
        a();
    }
}
