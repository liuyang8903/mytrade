package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import defpackage.i80;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private final Paint I;
    private final Rect J;
    private int K;
    private boolean L;
    private boolean M;
    private int N;
    private boolean O;
    private float P;
    private float Q;
    private int R;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PagerTabStrip.this.m.setCurrentItem(r2.getCurrentItem() - 1);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.m;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.I = paint;
        this.J = new Rect();
        this.K = 255;
        this.L = false;
        this.M = false;
        int i = this.z;
        this.C = i;
        paint.setColor(i);
        float f = context.getResources().getDisplayMetrics().density;
        this.D = (int) ((3.0f * f) + 0.5f);
        this.E = (int) ((6.0f * f) + 0.5f);
        this.F = (int) (64.0f * f);
        this.H = (int) ((16.0f * f) + 0.5f);
        this.N = (int) ((1.0f * f) + 0.5f);
        this.G = (int) ((f * 32.0f) + 0.5f);
        this.R = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.n.setFocusable(true);
        this.n.setOnClickListener(new a());
        this.p.setFocusable(true);
        this.p.setOnClickListener(new b());
        if (getBackground() == null) {
            this.L = true;
        }
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    void d(int i, float f, boolean z) {
        Rect rect = this.J;
        int height = getHeight();
        int left = this.o.getLeft() - this.H;
        int right = this.o.getRight() + this.H;
        int i2 = height - this.D;
        rect.set(left, i2, right, height);
        super.d(i, f, z);
        this.K = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(this.o.getLeft() - this.H, i2, this.o.getRight() + this.H, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.L;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    int getMinHeight() {
        return Math.max(super.getMinHeight(), this.G);
    }

    public int getTabIndicatorColor() {
        return this.C;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.o.getLeft() - this.H;
        int right = this.o.getRight() + this.H;
        int i = height - this.D;
        this.I.setColor((this.K << 24) | (this.C & 16777215));
        float f = height;
        canvas.drawRect(left, i, right, f, this.I);
        if (this.L) {
            this.I.setColor((this.C & 16777215) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.N, getWidth() - getPaddingRight(), f, this.I);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.O) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.P = x;
            this.Q = y;
            this.O = false;
        } else if (action != 1) {
            if (action == 2 && (Math.abs(x - this.P) > this.R || Math.abs(y - this.Q) > this.R)) {
                this.O = true;
            }
        } else if (x < this.o.getLeft() - this.H) {
            ViewPager viewPager = this.m;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        } else if (x > this.o.getRight() + this.H) {
            ViewPager viewPager2 = this.m;
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        if (this.M) {
            return;
        }
        this.L = (i & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.M) {
            return;
        }
        this.L = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        if (this.M) {
            return;
        }
        this.L = i == 0;
    }

    public void setDrawFullUnderline(boolean z) {
        this.L = z;
        this.M = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        int i5 = this.E;
        if (i4 < i5) {
            i4 = i5;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setTabIndicatorColor(int i) {
        this.C = i;
        this.I.setColor(i);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i) {
        setTabIndicatorColor(i80.c(getContext(), i));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i) {
        int i2 = this.F;
        if (i < i2) {
            i = i2;
        }
        super.setTextSpacing(i);
    }
}
