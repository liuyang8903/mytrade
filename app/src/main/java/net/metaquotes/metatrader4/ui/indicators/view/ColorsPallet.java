package net.metaquotes.metatrader4.ui.indicators.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import defpackage.of1;
import java.lang.ref.WeakReference;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ColorsPallet extends View {
    private static final int[] t = {-15329770, -18603, -486142, -2522624, -4559359, -6595839, -13619152, -38307, -49120, -2220533, -4646903, -6614266, -11842998, -42581, -454780, -2225035, -4650655, -6617776, -8750469, -4694785, -6938631, -8054050, -9562951, -10809445, -7303024, -9804801, -14078996, -14802722, -15198023, -15527269, -5723992, -11228161, -15954433, -16746531, -16751943, -16756325, -4210753, -11341575, -16718864, -16659754, -16075861, -16740971, -2829100, -11469130, -16648300, -16718199, -16721021, -13257617, -723724, -5702320, -8260095, -9315583, -10569984, -11691776, -197380, -1050543, -1839614, -3484671, -5656320, -7564287};
    private static final int[] u = {-723724, -197380};
    private final Paint m;
    private int n;
    private WeakReference o;
    private final RectF p;
    private int q;
    private int r;
    private Bitmap s;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void a(int i);
    }

    public ColorsPallet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = new Paint();
        this.n = 0;
        this.p = new RectF();
        this.q = 8;
        this.r = 2;
        a();
    }

    private void a() {
        Resources resources = getResources();
        if (resources == null) {
            return;
        }
        this.q = (int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics());
        this.r = (int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics());
        this.m.setFlags(1);
        this.s = BitmapFactory.decodeResource(resources, R.drawable.ic_check_color);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap;
        super.onDraw(canvas);
        int i = 6;
        int measuredWidth = getMeasuredWidth() / 6;
        int measuredHeight = getMeasuredHeight() / 10;
        Bitmap bitmap2 = this.s;
        int width = bitmap2 == null ? 0 : (measuredWidth - bitmap2.getWidth()) / 2;
        Bitmap bitmap3 = this.s;
        int height = bitmap3 == null ? 0 : (measuredHeight - bitmap3.getHeight()) / 2;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 10; i2 < i4; i4 = 10) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < i) {
                int i7 = (i2 * 6) + i5;
                this.m.setColor(t[i7]);
                RectF rectF = this.p;
                int i8 = this.q;
                rectF.left = i6 + i8;
                int i9 = this.r;
                rectF.top = i3 + i9;
                rectF.right = (i6 - i8) + measuredWidth;
                rectF.bottom = (i3 - i9) + measuredHeight;
                canvas.drawOval(rectF, this.m);
                for (int i10 : u) {
                    if (t[i7] == i10) {
                        this.m.setStyle(Paint.Style.STROKE);
                        this.m.setColor(-2631721);
                        canvas.drawOval(this.p, this.m);
                        this.m.setStyle(Paint.Style.FILL);
                    }
                }
                if (this.n == t[i7] && (bitmap = this.s) != null) {
                    canvas.drawBitmap(bitmap, i6 + width, i3 + height, this.m);
                }
                i6 += measuredWidth;
                i5++;
                i = 6;
            }
            i3 += measuredHeight;
            i2++;
            i = 6;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (of1.j()) {
            int size = View.MeasureSpec.getSize(i2);
            setMeasuredDimension((((size / 10) - (this.r * 2)) + (this.q * 2)) * 6, size);
        } else {
            int size2 = View.MeasureSpec.getSize(i);
            setMeasuredDimension(size2, (((size2 / 6) - (this.q * 2)) + (this.r * 2)) * 10);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        int measuredWidth = getMeasuredWidth() / 6;
        int measuredHeight = getMeasuredHeight() / 10;
        int floor = (int) Math.floor(motionEvent.getX() / measuredWidth);
        int floor2 = (int) Math.floor(motionEvent.getY() / measuredHeight);
        if (action != 0) {
            if (action == 1) {
                this.n = 0;
                if (floor >= 0 && floor2 >= 0 && floor < 6 && floor2 < 10) {
                    setCurrentColor(t[(floor2 * 6) + floor]);
                    z = true;
                    if (super.onTouchEvent(motionEvent) && !z) {
                        return false;
                    }
                }
            }
            z = false;
            if (super.onTouchEvent(motionEvent)) {
            }
        }
        return true;
    }

    public void setCurrentColor(int i) {
        WeakReference weakReference = this.o;
        a aVar = weakReference == null ? null : (a) weakReference.get();
        if (this.n != i) {
            int red = Color.red(i);
            int green = Color.green(i);
            int blue = Color.blue(i);
            int i2 = -1;
            for (int i3 = 0; i3 < 10; i3++) {
                for (int i4 = 0; i4 < 6; i4++) {
                    int i5 = t[(i3 * 6) + i4];
                    int abs = Math.abs(Color.red(i5) - red) + Math.abs(Color.green(i5) - green) + Math.abs(Color.blue(i5) - blue);
                    if (abs < i2 || i2 < 0) {
                        this.n = i5;
                        i2 = abs;
                    }
                }
            }
            if (aVar != null) {
                aVar.a(i);
                invalidate();
            }
        }
        invalidate();
    }

    public void setOnColorSelectedListener(a aVar) {
        this.o = new WeakReference(aVar);
    }

    public ColorsPallet(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new Paint();
        this.n = 0;
        this.p = new RectF();
        this.q = 8;
        this.r = 2;
        a();
    }
}
