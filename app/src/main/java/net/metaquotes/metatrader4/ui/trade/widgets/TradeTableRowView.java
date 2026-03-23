package net.metaquotes.metatrader4.ui.trade.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import defpackage.ir2;
import defpackage.of1;
import defpackage.ro0;
import defpackage.yn2;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class TradeTableRowView extends View {
    protected static final String B = new String(Character.toChars(8212));
    private static int C = -7829368;
    protected String[] A;
    private final Paint m;
    private final TextPaint n;
    private Rect o;
    private int p;
    private Drawable q;
    private Drawable r;
    private int s;
    private int t;
    private boolean u;
    private float[] v;
    private int[] w;
    private int[] x;
    private a y;
    private b z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class a {
        public abstract int a();

        public int b() {
            return 0;
        }

        public abstract void c(int i, int[] iArr);

        public abstract String d(int i);

        public int e(int i) {
            return TradeTableRowView.C;
        }

        public abstract int f(int i);

        public abstract float g(int i);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        boolean a(View view, int i, int i2, int i3);

        boolean c(View view, int i);
    }

    public TradeTableRowView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.m = paint;
        this.n = new TextPaint(paint);
        this.o = new Rect();
        this.p = -3355444;
        this.s = -1;
        this.t = -1;
        this.u = false;
        this.v = null;
        this.w = null;
        this.x = new int[2];
        this.y = null;
        this.z = null;
        this.A = null;
        setupUi(context);
    }

    private void b() {
        int a2 = this.y.a();
        float[] fArr = this.v;
        if (fArr == null || fArr.length != a2) {
            this.v = new float[a2];
        }
        int[] iArr = this.w;
        if (iArr == null || iArr.length != a2) {
            this.w = new int[a2];
        }
        float f = 0.0f;
        for (int i = 0; i < a2; i++) {
            float g = this.y.g(i);
            this.v[i] = f;
            f += g;
        }
        for (int i2 = 0; i2 < a2; i2++) {
            float[] fArr2 = this.v;
            fArr2[i2] = fArr2[i2] / f;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < a2; i4++) {
            this.y.c(i4, this.x);
            this.w[i4] = i3;
            int[] iArr2 = this.x;
            i3 += iArr2[0] + iArr2[1];
        }
    }

    private void c(Canvas canvas, String str, int i, int i2, int i3, int i4) {
        this.n.getTextBounds(str, 0, str.length(), this.o);
        float textSize = this.n.getTextSize();
        if (this.o.width() > i3) {
            this.n.setTextSize((i3 * textSize) / this.o.width());
            canvas.drawText(str, i, i2, this.n);
        } else {
            canvas.drawText(str, i, i2, this.n);
        }
        this.n.setTextSize(textSize);
    }

    private int d(int i) {
        if (i > this.v.length || i < 0) {
            return 0;
        }
        int b2 = (int) of1.b(this.w.length == 0 ? 0.0f : r0[r0.length - 1]);
        return i == this.v.length ? getWidth() : (int) (((int) of1.b(4.0f)) + of1.b(this.w[i]) + ((int) ((((getWidth() - r1) - ((int) of1.b(16.0f))) - b2) * this.v[i])));
    }

    private void setupUi(Context context) {
        setClickable(true);
        this.n.setStyle(Paint.Style.FILL);
        this.n.setAntiAlias(true);
        this.n.setTextSize(of1.m(14.0f));
        this.n.setTextAlign(Paint.Align.LEFT);
        this.n.setLinearText(true);
        this.n.setTypeface(ro0.a(0, context));
        Resources resources = getResources();
        if (resources != null) {
            C = resources.getColor(R.color.hint_text);
            this.p = resources.getColor(R.color.list_header_selected);
            this.q = resources.getDrawable(R.drawable.ic_sort_up);
            this.r = resources.getDrawable(R.drawable.ic_sort_down);
        }
    }

    protected String e(double d, int i) {
        return ir2.d(d, i) == 0.0d ? B : yn2.n(d, i, 0);
    }

    public void f(int i, boolean z) {
        this.t = i;
        this.u = z;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float intrinsicWidth;
        TradeTableRowView tradeTableRowView = this;
        if (canvas == null || tradeTableRowView.m == null || tradeTableRowView.y == null) {
            return;
        }
        int height = tradeTableRowView.getHeight();
        int a2 = tradeTableRowView.y.a();
        int b2 = (int) of1.b(4.0f);
        Paint.FontMetrics fontMetrics = tradeTableRowView.m.getFontMetrics();
        tradeTableRowView.b();
        int i = tradeTableRowView.s;
        if (i >= 0 && i < tradeTableRowView.v.length) {
            int d = tradeTableRowView.d(i);
            int d2 = tradeTableRowView.d(tradeTableRowView.s + 1);
            tradeTableRowView.m.setColor(tradeTableRowView.p);
            canvas.drawRect(d, 0.0f, d2, height, tradeTableRowView.m);
        }
        tradeTableRowView.m.setColor(tradeTableRowView.y.b());
        int i2 = 0;
        Canvas canvas2 = canvas;
        canvas2.drawRect(0.0f, 0.0f, tradeTableRowView.d(0), height, tradeTableRowView.m);
        int abs = Math.abs((int) (fontMetrics.top - fontMetrics.bottom));
        int i3 = 0;
        while (i3 < a2) {
            tradeTableRowView.n.setColor(tradeTableRowView.y.e(i3));
            int d3 = tradeTableRowView.d(i3);
            int i4 = i3 + 1;
            int d4 = tradeTableRowView.d(i4) - d3;
            int f = tradeTableRowView.y.f(i3);
            String d5 = tradeTableRowView.y.d(i3);
            tradeTableRowView.n.getTextBounds(d5, i2, d5.length(), tradeTableRowView.o);
            tradeTableRowView.y.c(i3, tradeTableRowView.x);
            int[] iArr = tradeTableRowView.x;
            int b3 = (int) ((d4 - of1.b(iArr[i2] + iArr[1])) - b2);
            if (tradeTableRowView.t == i3) {
                b3 = (int) (b3 - (tradeTableRowView.q.getIntrinsicWidth() + of1.b(4.0f)));
            }
            int width = tradeTableRowView.o.width() < b3 ? tradeTableRowView.o.width() : b3;
            int b4 = tradeTableRowView.y.f(i3) == 5 ? ((d3 + (d4 - width)) - ((int) of1.b(tradeTableRowView.x[1]))) - b2 : d3 + ((int) of1.b(tradeTableRowView.x[0]));
            if (tradeTableRowView.t == i3) {
                Drawable drawable = tradeTableRowView.u ? tradeTableRowView.q : tradeTableRowView.r;
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (f == 5) {
                    int intrinsicWidth2 = b4 - drawable.getIntrinsicWidth();
                    int i5 = width + intrinsicWidth2;
                    int i6 = (height - intrinsicHeight) / 2;
                    drawable.setBounds(i5, i6, drawable.getIntrinsicWidth() + i5, drawable.getIntrinsicHeight() + i6);
                    intrinsicWidth = intrinsicWidth2 - of1.b(4.0f);
                } else {
                    int i7 = (height - intrinsicHeight) / 2;
                    drawable.setBounds(b4, i7, drawable.getIntrinsicWidth() + b4, drawable.getIntrinsicHeight() + i7);
                    intrinsicWidth = b4 + drawable.getIntrinsicWidth() + of1.b(4.0f);
                }
                b4 = (int) intrinsicWidth;
                drawable.draw(canvas2);
            }
            tradeTableRowView.c(canvas2, d5, b4, height - ((height - abs) / 2), b3, height);
            tradeTableRowView = this;
            canvas2 = canvas;
            i3 = i4;
            i2 = 0;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth(), (int) of1.b(20.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r1 != 3) goto L30;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L6d
            int r1 = r9.getPointerCount()
            r2 = 1
            if (r1 != r2) goto L6d
            net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView$b r1 = r8.z
            if (r1 == 0) goto L6d
            float[] r1 = r8.v
            if (r1 != 0) goto L13
            goto L6d
        L13:
            float r1 = r9.getX()
            int r1 = (int) r1
            float[] r3 = r8.v
            int r3 = r3.length
            int r3 = r3 - r2
            r4 = 0
        L1d:
            float[] r5 = r8.v
            int r6 = r5.length
            if (r4 >= r6) goto L36
            float r6 = (float) r1
            r5 = r5[r4]
            int r7 = r8.getWidth()
            float r7 = (float) r7
            float r5 = r5 * r7
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 >= 0) goto L33
            int r3 = r4 + (-1)
            goto L36
        L33:
            int r4 = r4 + 1
            goto L1d
        L36:
            int r1 = r9.getActionMasked()
            r4 = -1
            if (r1 == 0) goto L50
            if (r1 == r2) goto L43
            r9 = 3
            if (r1 == r9) goto L4a
            goto L6c
        L43:
            net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView$b r9 = r8.z
            int r0 = r8.s
            r9.c(r8, r0)
        L4a:
            r8.s = r4
            r8.invalidate()
            goto L6c
        L50:
            r8.s = r3
            r8.invalidate()
            net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView$b r1 = r8.z
            int r3 = r8.s
            float r5 = r9.getX()
            int r5 = (int) r5
            float r9 = r9.getY()
            int r9 = (int) r9
            boolean r9 = r1.a(r8, r3, r5, r9)
            if (r9 != 0) goto L6c
            r8.s = r4
            return r0
        L6c:
            return r2
        L6d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.trade.widgets.TradeTableRowView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAdapter(a aVar) {
        this.y = aVar;
        invalidate();
    }

    public void setOnClickListener(b bVar) {
        this.z = bVar;
    }

    public TradeTableRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.m = paint;
        this.n = new TextPaint(paint);
        this.o = new Rect();
        this.p = -3355444;
        this.s = -1;
        this.t = -1;
        this.u = false;
        this.v = null;
        this.w = null;
        this.x = new int[2];
        this.y = null;
        this.z = null;
        this.A = null;
        setupUi(context);
    }

    public TradeTableRowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.m = paint;
        this.n = new TextPaint(paint);
        this.o = new Rect();
        this.p = -3355444;
        this.s = -1;
        this.t = -1;
        this.u = false;
        this.v = null;
        this.w = null;
        this.x = new int[2];
        this.y = null;
        this.z = null;
        this.A = null;
        setupUi(context);
    }
}
