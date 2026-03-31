package net.metaquotes.metatrader4.ui.widgets;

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
public class PassDots extends View {
    private static int q;
    private static float r;
    private static float s;
    private static float t;
    char[] m;
    a n;
    Paint o;
    RectF p;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        void f(char[] cArr);
    }

    public PassDots(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = new char[4];
        this.o = new Paint();
        this.p = new RectF();
        d();
    }

    private void d() {
        Resources resources = getResources();
        if (resources != null) {
            q = resources.getColor(R.color.otp_progress);
        }
        r = ml1.a() * 16.0f;
        s = ml1.a() * 20.0f;
        t = ml1.a() * 2.0f;
    }

    public boolean a(char c) {
        int i = 0;
        while (true) {
            char[] cArr = this.m;
            if (i >= cArr.length) {
                return false;
            }
            if (cArr[i] == 0) {
                cArr[i] = c;
                if (i == cArr.length - 1) {
                    this.n.f(cArr);
                }
                return true;
            }
            i++;
        }
    }

    public void b() {
        int i = 0;
        while (true) {
            char[] cArr = this.m;
            if (i >= cArr.length) {
                return;
            }
            cArr[i] = 0;
            i++;
        }
    }

    public boolean c() {
        for (int length = this.m.length - 1; length >= 0; length--) {
            char[] cArr = this.m;
            if (cArr[length] != 0) {
                cArr[length] = 0;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.o.setColor(q);
        this.o.setStrokeWidth(t);
        this.o.setAntiAlias(true);
        RectF rectF = this.p;
        float f = t;
        float f2 = f / 2.0f;
        rectF.left = f2;
        float f3 = r;
        rectF.right = f3 - f2;
        float f4 = f / 2.0f;
        rectF.top = f4;
        rectF.bottom = f3 - f4;
        int i = 0;
        while (i < 4) {
            if (this.m[i] != 0) {
                this.o.setStyle(Paint.Style.FILL);
            } else {
                this.o.setStyle(Paint.Style.STROKE);
            }
            Canvas canvas2 = canvas;
            canvas2.drawArc(this.p, 0.0f, 360.0f, false, this.o);
            RectF rectF2 = this.p;
            float f5 = rectF2.right + s;
            rectF2.left = f5;
            rectF2.right = (f5 + r) - t;
            i++;
            canvas = canvas2;
        }
    }

    public void setOnFilledListener(a aVar) {
        this.n = aVar;
    }

    public PassDots(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new char[4];
        this.o = new Paint();
        this.p = new RectF();
        d();
    }
}
