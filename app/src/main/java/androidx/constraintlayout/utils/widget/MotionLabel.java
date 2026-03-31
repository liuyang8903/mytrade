package androidx.constraintlayout.utils.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import defpackage.cr0;
import defpackage.gc0;
import defpackage.n92;
import defpackage.yb2;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MotionLabel extends View implements cr0 {
    static String k0 = "MotionLabel";
    private String A;
    boolean B;
    private Rect C;
    private int D;
    private int E;
    private int F;
    private int G;
    private String H;
    private Layout I;
    private int J;
    private int K;
    private boolean L;
    private float M;
    private float N;
    private float O;
    private Drawable P;
    Matrix Q;
    private Bitmap R;
    private BitmapShader S;
    private Matrix T;
    private float U;
    private float V;
    private float W;
    private float a0;
    Paint b0;
    private int c0;
    Rect d0;
    Paint e0;
    float f0;
    float g0;
    float h0;
    float i0;
    float j0;
    TextPaint m;
    Path n;
    private int o;
    private int p;
    private boolean q;
    private float r;
    private float s;
    ViewOutlineProvider t;
    RectF u;
    private float v;
    private float w;
    private int x;
    private int y;
    private float z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), (Math.min(r3, r4) * MotionLabel.this.r) / 2.0f);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), MotionLabel.this.s);
        }
    }

    public MotionLabel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = new TextPaint();
        this.n = new Path();
        this.o = 65535;
        this.p = 65535;
        this.q = false;
        this.r = 0.0f;
        this.s = Float.NaN;
        this.v = 48.0f;
        this.w = Float.NaN;
        this.z = 0.0f;
        this.A = "Hello World";
        this.B = true;
        this.C = new Rect();
        this.D = 1;
        this.E = 1;
        this.F = 1;
        this.G = 1;
        this.J = 8388659;
        this.K = 0;
        this.L = false;
        this.U = Float.NaN;
        this.V = Float.NaN;
        this.W = 0.0f;
        this.a0 = 0.0f;
        this.b0 = new Paint();
        this.c0 = 0;
        this.g0 = Float.NaN;
        this.h0 = Float.NaN;
        this.i0 = Float.NaN;
        this.j0 = Float.NaN;
        g(context, attributeSet);
    }

    private void d(float f, float f2, float f3, float f4) {
        if (this.T == null) {
            return;
        }
        this.N = f3 - f;
        this.O = f4 - f2;
        l();
    }

    private void g(Context context, AttributeSet attributeSet) {
        i(context, attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yb2.A8);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.G8) {
                    setText(obtainStyledAttributes.getText(index));
                } else if (index == yb2.H8) {
                    this.H = obtainStyledAttributes.getString(index);
                } else if (index == yb2.L8) {
                    this.w = obtainStyledAttributes.getDimensionPixelSize(index, (int) this.w);
                } else if (index == yb2.B8) {
                    this.v = obtainStyledAttributes.getDimensionPixelSize(index, (int) this.v);
                } else if (index == yb2.D8) {
                    this.x = obtainStyledAttributes.getInt(index, this.x);
                } else if (index == yb2.C8) {
                    this.y = obtainStyledAttributes.getInt(index, this.y);
                } else if (index == yb2.E8) {
                    this.o = obtainStyledAttributes.getColor(index, this.o);
                } else if (index == yb2.J8) {
                    float dimension = obtainStyledAttributes.getDimension(index, this.s);
                    this.s = dimension;
                    setRound(dimension);
                } else if (index == yb2.K8) {
                    float f = obtainStyledAttributes.getFloat(index, this.r);
                    this.r = f;
                    setRoundPercent(f);
                } else if (index == yb2.F8) {
                    setGravity(obtainStyledAttributes.getInt(index, -1));
                } else if (index == yb2.I8) {
                    this.K = obtainStyledAttributes.getInt(index, 0);
                } else if (index == yb2.R8) {
                    this.p = obtainStyledAttributes.getInt(index, this.p);
                    this.q = true;
                } else if (index == yb2.S8) {
                    this.z = obtainStyledAttributes.getDimension(index, this.z);
                    this.q = true;
                } else if (index == yb2.M8) {
                    this.P = obtainStyledAttributes.getDrawable(index);
                    this.q = true;
                } else if (index == yb2.N8) {
                    this.g0 = obtainStyledAttributes.getFloat(index, this.g0);
                } else if (index == yb2.O8) {
                    this.h0 = obtainStyledAttributes.getFloat(index, this.h0);
                } else if (index == yb2.T8) {
                    this.W = obtainStyledAttributes.getFloat(index, this.W);
                } else if (index == yb2.U8) {
                    this.a0 = obtainStyledAttributes.getFloat(index, this.a0);
                } else if (index == yb2.P8) {
                    this.j0 = obtainStyledAttributes.getFloat(index, this.j0);
                } else if (index == yb2.Q8) {
                    this.i0 = obtainStyledAttributes.getFloat(index, this.i0);
                } else if (index == yb2.W8) {
                    this.U = obtainStyledAttributes.getDimension(index, this.U);
                } else if (index == yb2.X8) {
                    this.V = obtainStyledAttributes.getDimension(index, this.V);
                } else if (index == yb2.V8) {
                    this.c0 = obtainStyledAttributes.getInt(index, this.c0);
                }
            }
            obtainStyledAttributes.recycle();
        }
        k();
        j();
    }

    private float getHorizontalOffset() {
        float f = Float.isNaN(this.w) ? 1.0f : this.v / this.w;
        TextPaint textPaint = this.m;
        String str = this.A;
        return (((((Float.isNaN(this.N) ? getMeasuredWidth() : this.N) - getPaddingLeft()) - getPaddingRight()) - (f * textPaint.measureText(str, 0, str.length()))) * (this.W + 1.0f)) / 2.0f;
    }

    private float getVerticalOffset() {
        float f = Float.isNaN(this.w) ? 1.0f : this.v / this.w;
        Paint.FontMetrics fontMetrics = this.m.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.O) ? getMeasuredHeight() : this.O) - getPaddingTop()) - getPaddingBottom();
        float f2 = fontMetrics.descent;
        float f3 = fontMetrics.ascent;
        return (((measuredHeight - ((f2 - f3) * f)) * (1.0f - this.a0)) / 2.0f) - (f * f3);
    }

    private void h(String str, int i, int i2) {
        Typeface typeface;
        if (str != null) {
            typeface = Typeface.create(str, i2);
            if (typeface != null) {
                setTypeface(typeface);
                return;
            }
        } else {
            typeface = null;
        }
        if (i == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i == 2) {
            typeface = Typeface.SERIF;
        } else if (i == 3) {
            typeface = Typeface.MONOSPACE;
        }
        if (i2 <= 0) {
            this.m.setFakeBoldText(false);
            this.m.setTextSkewX(0.0f);
            setTypeface(typeface);
        } else {
            Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i2) : Typeface.create(typeface, i2);
            setTypeface(defaultFromStyle);
            int i3 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i2;
            this.m.setFakeBoldText((i3 & 1) != 0);
            this.m.setTextSkewX((i3 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    private void i(Context context, AttributeSet attributeSet) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(n92.w, typedValue, true);
        TextPaint textPaint = this.m;
        int i = typedValue.data;
        this.o = i;
        textPaint.setColor(i);
    }

    private void k() {
        if (this.P != null) {
            this.T = new Matrix();
            int intrinsicWidth = this.P.getIntrinsicWidth();
            int intrinsicHeight = this.P.getIntrinsicHeight();
            int i = ChatMessage.IS_IMAGE;
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                intrinsicWidth = Float.isNaN(this.V) ? 128 : (int) this.V;
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                if (!Float.isNaN(this.U)) {
                    i = (int) this.U;
                }
                intrinsicHeight = i;
            }
            if (this.c0 != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.R = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.R);
            this.P.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.P.setFilterBitmap(true);
            this.P.draw(canvas);
            if (this.c0 != 0) {
                this.R = e(this.R, 4);
            }
            Bitmap bitmap = this.R;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.S = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    private void l() {
        float f = Float.isNaN(this.g0) ? 0.0f : this.g0;
        float f2 = Float.isNaN(this.h0) ? 0.0f : this.h0;
        float f3 = Float.isNaN(this.i0) ? 1.0f : this.i0;
        float f4 = Float.isNaN(this.j0) ? 0.0f : this.j0;
        this.T.reset();
        float width = this.R.getWidth();
        float height = this.R.getHeight();
        float f5 = Float.isNaN(this.V) ? this.N : this.V;
        float f6 = Float.isNaN(this.U) ? this.O : this.U;
        float f7 = f3 * (width * f6 < height * f5 ? f5 / width : f6 / height);
        this.T.postScale(f7, f7);
        float f8 = width * f7;
        float f9 = f5 - f8;
        float f10 = f7 * height;
        float f11 = f6 - f10;
        if (!Float.isNaN(this.U)) {
            f11 = this.U / 2.0f;
        }
        if (!Float.isNaN(this.V)) {
            f9 = this.V / 2.0f;
        }
        this.T.postTranslate((((f * f9) + f5) - f8) * 0.5f, (((f2 * f11) + f6) - f10) * 0.5f);
        this.T.postRotate(f4, f5 / 2.0f, f6 / 2.0f);
        this.S.setLocalMatrix(this.T);
    }

    @Override // defpackage.cr0
    public void a(float f, float f2, float f3, float f4) {
        int i = (int) (f + 0.5f);
        this.M = f - i;
        int i2 = (int) (f3 + 0.5f);
        int i3 = i2 - i;
        int i4 = (int) (f4 + 0.5f);
        int i5 = (int) (0.5f + f2);
        int i6 = i4 - i5;
        float f5 = f3 - f;
        this.N = f5;
        float f6 = f4 - f2;
        this.O = f6;
        d(f, f2, f3, f4);
        if (getMeasuredHeight() == i6 && getMeasuredWidth() == i3) {
            super.layout(i, i5, i2, i4);
        } else {
            measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i6, 1073741824));
            super.layout(i, i5, i2, i4);
        }
        if (this.L) {
            if (this.d0 == null) {
                this.e0 = new Paint();
                this.d0 = new Rect();
                this.e0.set(this.m);
                this.f0 = this.e0.getTextSize();
            }
            this.N = f5;
            this.O = f6;
            Paint paint = this.e0;
            String str = this.A;
            paint.getTextBounds(str, 0, str.length(), this.d0);
            float height = this.d0.height() * 1.3f;
            float f7 = (f5 - this.E) - this.D;
            float f8 = (f6 - this.G) - this.F;
            float width = this.d0.width();
            if (width * f8 > height * f7) {
                this.m.setTextSize((this.f0 * f7) / width);
            } else {
                this.m.setTextSize((this.f0 * f8) / height);
            }
            if (this.q || !Float.isNaN(this.w)) {
                f(Float.isNaN(this.w) ? 1.0f : this.v / this.w);
            }
        }
    }

    Bitmap e(Bitmap bitmap, int i) {
        System.nanoTime();
        int width = bitmap.getWidth() / 2;
        int height = bitmap.getHeight() / 2;
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        for (int i2 = 0; i2 < i && width >= 32 && height >= 32; i2++) {
            width /= 2;
            height /= 2;
            createScaledBitmap = Bitmap.createScaledBitmap(createScaledBitmap, width, height, true);
        }
        return createScaledBitmap;
    }

    void f(float f) {
        if (this.q || f != 1.0f) {
            this.n.reset();
            String str = this.A;
            int length = str.length();
            this.m.getTextBounds(str, 0, length, this.C);
            this.m.getTextPath(str, 0, length, 0.0f, 0.0f, this.n);
            if (f != 1.0f) {
                Log.v(k0, gc0.a() + " scale " + f);
                Matrix matrix = new Matrix();
                matrix.postScale(f, f);
                this.n.transform(matrix);
            }
            Rect rect = this.C;
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.B = false;
        }
    }

    public float getRound() {
        return this.s;
    }

    public float getRoundPercent() {
        return this.r;
    }

    public float getScaleFromTextSize() {
        return this.w;
    }

    public float getTextBackgroundPanX() {
        return this.g0;
    }

    public float getTextBackgroundPanY() {
        return this.h0;
    }

    public float getTextBackgroundRotate() {
        return this.j0;
    }

    public float getTextBackgroundZoom() {
        return this.i0;
    }

    public int getTextOutlineColor() {
        return this.p;
    }

    public float getTextPanX() {
        return this.W;
    }

    public float getTextPanY() {
        return this.a0;
    }

    public float getTextureHeight() {
        return this.U;
    }

    public float getTextureWidth() {
        return this.V;
    }

    public Typeface getTypeface() {
        return this.m.getTypeface();
    }

    void j() {
        this.D = getPaddingLeft();
        this.E = getPaddingRight();
        this.F = getPaddingTop();
        this.G = getPaddingBottom();
        h(this.H, this.y, this.x);
        this.m.setColor(this.o);
        this.m.setStrokeWidth(this.z);
        this.m.setStyle(Paint.Style.FILL_AND_STROKE);
        this.m.setFlags(ChatMessage.IS_IMAGE);
        setTextSize(this.v);
        this.m.setAntiAlias(true);
    }

    @Override // android.view.View
    public void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        boolean isNaN = Float.isNaN(this.w);
        float f = isNaN ? 1.0f : this.v / this.w;
        this.N = i3 - i;
        this.O = i4 - i2;
        if (this.L) {
            if (this.d0 == null) {
                this.e0 = new Paint();
                this.d0 = new Rect();
                this.e0.set(this.m);
                this.f0 = this.e0.getTextSize();
            }
            Paint paint = this.e0;
            String str = this.A;
            paint.getTextBounds(str, 0, str.length(), this.d0);
            int width = this.d0.width();
            int height = (int) (this.d0.height() * 1.3f);
            float f2 = (this.N - this.E) - this.D;
            float f3 = (this.O - this.G) - this.F;
            if (isNaN) {
                float f4 = width;
                float f5 = height;
                if (f4 * f3 > f5 * f2) {
                    this.m.setTextSize((this.f0 * f2) / f4);
                } else {
                    this.m.setTextSize((this.f0 * f3) / f5);
                }
            } else {
                float f6 = width;
                float f7 = height;
                f = f6 * f3 > f7 * f2 ? f2 / f6 : f3 / f7;
            }
        }
        if (this.q || !isNaN) {
            d(i, i2, i3, i4);
            f(f);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f = Float.isNaN(this.w) ? 1.0f : this.v / this.w;
        super.onDraw(canvas);
        if (!this.q && f == 1.0f) {
            canvas.drawText(this.A, this.M + this.D + getHorizontalOffset(), this.F + getVerticalOffset(), this.m);
            return;
        }
        if (this.B) {
            f(f);
        }
        if (this.Q == null) {
            this.Q = new Matrix();
        }
        if (!this.q) {
            float horizontalOffset = this.D + getHorizontalOffset();
            float verticalOffset = this.F + getVerticalOffset();
            this.Q.reset();
            this.Q.preTranslate(horizontalOffset, verticalOffset);
            this.n.transform(this.Q);
            this.m.setColor(this.o);
            this.m.setStyle(Paint.Style.FILL_AND_STROKE);
            this.m.setStrokeWidth(this.z);
            canvas.drawPath(this.n, this.m);
            this.Q.reset();
            this.Q.preTranslate(-horizontalOffset, -verticalOffset);
            this.n.transform(this.Q);
            return;
        }
        this.b0.set(this.m);
        this.Q.reset();
        float horizontalOffset2 = this.D + getHorizontalOffset();
        float verticalOffset2 = this.F + getVerticalOffset();
        this.Q.postTranslate(horizontalOffset2, verticalOffset2);
        this.Q.preScale(f, f);
        this.n.transform(this.Q);
        if (this.S != null) {
            this.m.setFilterBitmap(true);
            this.m.setShader(this.S);
        } else {
            this.m.setColor(this.o);
        }
        this.m.setStyle(Paint.Style.FILL);
        this.m.setStrokeWidth(this.z);
        canvas.drawPath(this.n, this.m);
        if (this.S != null) {
            this.m.setShader(null);
        }
        this.m.setColor(this.p);
        this.m.setStyle(Paint.Style.STROKE);
        this.m.setStrokeWidth(this.z);
        canvas.drawPath(this.n, this.m);
        this.Q.reset();
        this.Q.postTranslate(-horizontalOffset2, -verticalOffset2);
        this.n.transform(this.Q);
        this.m.set(this.b0);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.L = false;
        this.D = getPaddingLeft();
        this.E = getPaddingRight();
        this.F = getPaddingTop();
        this.G = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            TextPaint textPaint = this.m;
            String str = this.A;
            textPaint.getTextBounds(str, 0, str.length(), this.C);
            if (mode != 1073741824) {
                size = (int) (this.C.width() + 0.99999f);
            }
            size += this.D + this.E;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (this.m.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.F + this.G + fontMetricsInt;
            }
        } else if (this.K != 0) {
            this.L = true;
        }
        setMeasuredDimension(size, size2);
    }

    @SuppressLint({"RtlHardcoded"})
    public void setGravity(int i) {
        if ((i & 8388615) == 0) {
            i |= 8388611;
        }
        if ((i & 112) == 0) {
            i |= 48;
        }
        if (i != this.J) {
            invalidate();
        }
        this.J = i;
        int i2 = i & 112;
        if (i2 == 48) {
            this.a0 = -1.0f;
        } else if (i2 != 80) {
            this.a0 = 0.0f;
        } else {
            this.a0 = 1.0f;
        }
        int i3 = i & 8388615;
        if (i3 != 3) {
            if (i3 != 5) {
                if (i3 != 8388611) {
                    if (i3 != 8388613) {
                        this.W = 0.0f;
                        return;
                    }
                }
            }
            this.W = 1.0f;
            return;
        }
        this.W = -1.0f;
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.s = f;
            float f2 = this.r;
            this.r = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.s != f;
        this.s = f;
        if (f != 0.0f) {
            if (this.n == null) {
                this.n = new Path();
            }
            if (this.u == null) {
                this.u = new RectF();
            }
            if (this.t == null) {
                b bVar = new b();
                this.t = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.u.set(0.0f, 0.0f, getWidth(), getHeight());
            this.n.reset();
            Path path = this.n;
            RectF rectF = this.u;
            float f3 = this.s;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.r != f;
        this.r = f;
        if (f != 0.0f) {
            if (this.n == null) {
                this.n = new Path();
            }
            if (this.u == null) {
                this.u = new RectF();
            }
            if (this.t == null) {
                a aVar = new a();
                this.t = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float min = (Math.min(width, height) * this.r) / 2.0f;
            this.u.set(0.0f, 0.0f, width, height);
            this.n.reset();
            this.n.addRoundRect(this.u, min, min, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f) {
        this.w = f;
    }

    public void setText(CharSequence charSequence) {
        this.A = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f) {
        this.g0 = f;
        l();
        invalidate();
    }

    public void setTextBackgroundPanY(float f) {
        this.h0 = f;
        l();
        invalidate();
    }

    public void setTextBackgroundRotate(float f) {
        this.j0 = f;
        l();
        invalidate();
    }

    public void setTextBackgroundZoom(float f) {
        this.i0 = f;
        l();
        invalidate();
    }

    public void setTextFillColor(int i) {
        this.o = i;
        invalidate();
    }

    public void setTextOutlineColor(int i) {
        this.p = i;
        this.q = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f) {
        this.z = f;
        this.q = true;
        if (Float.isNaN(f)) {
            this.z = 1.0f;
            this.q = false;
        }
        invalidate();
    }

    public void setTextPanX(float f) {
        this.W = f;
        invalidate();
    }

    public void setTextPanY(float f) {
        this.a0 = f;
        invalidate();
    }

    public void setTextSize(float f) {
        this.v = f;
        Log.v(k0, gc0.a() + "  " + f + " / " + this.w);
        TextPaint textPaint = this.m;
        if (!Float.isNaN(this.w)) {
            f = this.w;
        }
        textPaint.setTextSize(f);
        f(Float.isNaN(this.w) ? 1.0f : this.v / this.w);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f) {
        this.U = f;
        l();
        invalidate();
    }

    public void setTextureWidth(float f) {
        this.V = f;
        l();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        if (this.m.getTypeface() != typeface) {
            this.m.setTypeface(typeface);
            if (this.I != null) {
                this.I = null;
                requestLayout();
                invalidate();
            }
        }
    }

    public MotionLabel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new TextPaint();
        this.n = new Path();
        this.o = 65535;
        this.p = 65535;
        this.q = false;
        this.r = 0.0f;
        this.s = Float.NaN;
        this.v = 48.0f;
        this.w = Float.NaN;
        this.z = 0.0f;
        this.A = "Hello World";
        this.B = true;
        this.C = new Rect();
        this.D = 1;
        this.E = 1;
        this.F = 1;
        this.G = 1;
        this.J = 8388659;
        this.K = 0;
        this.L = false;
        this.U = Float.NaN;
        this.V = Float.NaN;
        this.W = 0.0f;
        this.a0 = 0.0f;
        this.b0 = new Paint();
        this.c0 = 0;
        this.g0 = Float.NaN;
        this.h0 = Float.NaN;
        this.i0 = Float.NaN;
        this.j0 = Float.NaN;
        g(context, attributeSet);
    }
}
