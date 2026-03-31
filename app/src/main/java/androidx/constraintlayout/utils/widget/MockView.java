package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import defpackage.yb2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MockView extends View {
    private Paint m;
    private Paint n;
    private Paint o;
    private boolean p;
    private boolean q;
    protected String r;
    private Rect s;
    private int t;
    private int u;
    private int v;
    private int w;

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = new Paint();
        this.n = new Paint();
        this.o = new Paint();
        this.p = true;
        this.q = true;
        this.r = null;
        this.s = new Rect();
        this.t = Color.argb(255, 0, 0, 0);
        this.u = Color.argb(255, 200, 200, 200);
        this.v = Color.argb(255, 50, 50, 50);
        this.w = 4;
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, yb2.W7);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.Y7) {
                    this.r = obtainStyledAttributes.getString(index);
                } else if (index == yb2.b8) {
                    this.p = obtainStyledAttributes.getBoolean(index, this.p);
                } else if (index == yb2.X7) {
                    this.t = obtainStyledAttributes.getColor(index, this.t);
                } else if (index == yb2.Z7) {
                    this.v = obtainStyledAttributes.getColor(index, this.v);
                } else if (index == yb2.a8) {
                    this.u = obtainStyledAttributes.getColor(index, this.u);
                } else if (index == yb2.c8) {
                    this.q = obtainStyledAttributes.getBoolean(index, this.q);
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.r == null) {
            try {
                this.r = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.m.setColor(this.t);
        this.m.setAntiAlias(true);
        this.n.setColor(this.u);
        this.n.setAntiAlias(true);
        this.o.setColor(this.v);
        this.w = Math.round(this.w * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.p) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, 0.0f, f, f2, this.m);
            canvas2.drawLine(0.0f, f2, f, 0.0f, this.m);
            canvas2.drawLine(0.0f, 0.0f, f, 0.0f, this.m);
            canvas2.drawLine(f, 0.0f, f, f2, this.m);
            canvas2.drawLine(f, f2, 0.0f, f2, this.m);
            canvas2.drawLine(0.0f, f2, 0.0f, 0.0f, this.m);
        } else {
            canvas2 = canvas;
        }
        String str = this.r;
        if (str == null || !this.q) {
            return;
        }
        this.n.getTextBounds(str, 0, str.length(), this.s);
        float width2 = (width - this.s.width()) / 2.0f;
        float height2 = ((height - this.s.height()) / 2.0f) + this.s.height();
        this.s.offset((int) width2, (int) height2);
        Rect rect = this.s;
        int i = rect.left;
        int i2 = this.w;
        rect.set(i - i2, rect.top - i2, rect.right + i2, rect.bottom + i2);
        canvas2.drawRect(this.s, this.o);
        canvas2.drawText(this.r, width2, height2, this.n);
    }

    public MockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new Paint();
        this.n = new Paint();
        this.o = new Paint();
        this.p = true;
        this.q = true;
        this.r = null;
        this.s = new Rect();
        this.t = Color.argb(255, 0, 0, 0);
        this.u = Color.argb(255, 200, 200, 200);
        this.v = Color.argb(255, 50, 50, 50);
        this.w = 4;
        a(context, attributeSet);
    }
}
