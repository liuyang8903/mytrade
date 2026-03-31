package net.metaquotes.channels;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.LinearLayout;
import defpackage.nl1;
import defpackage.t92;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class TabBar extends LinearLayout implements View.OnClickListener {
    private static float r = -1.0f;
    private int m;
    private View.OnClickListener n;
    protected int o;
    protected int p;
    protected int q;

    public TabBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        b();
    }

    protected void a(Canvas canvas, Paint paint) {
        int i;
        if (canvas == null || paint == null) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.m;
            if (i2 >= i) {
                break;
            }
            View childAt = getChildAt(i2);
            if (childAt != null) {
                i3 += childAt.getWidth();
            }
            i2++;
        }
        if (getChildAt(i) != null) {
            paint.setColor(this.o);
            float measuredHeight = getMeasuredHeight();
            canvas.drawRect(i3, measuredHeight - nl1.b(2.0f), r0.getWidth() + i3, measuredHeight, paint);
        }
    }

    protected void b() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return;
        }
        r = displayMetrics.density;
        this.o = resources.getColor(t92.C);
        this.q = resources.getColor(t92.D);
        this.p = resources.getColor(t92.E);
        setSelected(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
            Paint paint = new Paint();
            if (this.m >= getChildCount()) {
                return;
            }
            a(canvas, paint);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getSelected() {
        return this.m;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int indexOfChild = indexOfChild(view);
        if (this.m != indexOfChild) {
            setSelected(indexOfChild);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        while (i5 < getChildCount()) {
            View childAt = getChildAt(i5);
            if (childAt != null) {
                childAt.setSelected(i5 == this.m);
                childAt.setOnClickListener(this);
            }
            i5++;
        }
    }

    public void setOnItemSelected(View.OnClickListener onClickListener) {
        this.n = onClickListener;
    }

    public void setSelected(int i) {
        if (this.m != i) {
            this.m = i;
            int i2 = 0;
            while (i2 < getChildCount()) {
                View childAt = getChildAt(i2);
                if (childAt != null) {
                    childAt.setSelected(i2 == this.m);
                    View.OnClickListener onClickListener = this.n;
                    if (onClickListener != null && i2 == this.m) {
                        onClickListener.onClick(childAt);
                    }
                }
                i2++;
            }
            invalidate();
        }
    }

    public TabBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        b();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
    }
}
