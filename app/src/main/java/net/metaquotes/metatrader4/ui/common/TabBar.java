package net.metaquotes.metatrader4.ui.common;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.LinearLayout;
import defpackage.ml1;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class TabBar extends LinearLayout implements View.OnClickListener {
    private static float o = -1.0f;
    protected static int p = -1;
    protected static int q = -1;
    protected static int r = -1;
    private int m;
    private View.OnClickListener n;

    public TabBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = -1;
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
            paint.setColor(p);
            canvas.drawRect(i3, getMeasuredHeight() - ml1.b(2.0f), r0.getWidth() + i3, getMeasuredHeight(), paint);
        }
    }

    protected void b() {
        Resources resources;
        DisplayMetrics displayMetrics;
        if (o < 0.0f || p == -1 || r == -1 || q == -1) {
            Context context = getContext();
            if (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
                return;
            }
            o = displayMetrics.density;
            p = resources.getColor(R.color.tabbar_selected);
            r = resources.getColor(R.color.tabbar_separator);
            q = resources.getColor(R.color.tabbar_underline);
        }
        setSelected(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint paint = new Paint();
        if (this.m >= getChildCount()) {
            return;
        }
        a(canvas, paint);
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
        b();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
    }
}
