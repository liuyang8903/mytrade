package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.v60;
import defpackage.yb2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class Placeholder extends View {
    private int m;
    private View n;
    private int o;

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = -1;
        this.n = null;
        this.o = 4;
        a(attributeSet);
    }

    private void a(AttributeSet attributeSet) {
        super.setVisibility(this.o);
        this.m = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, yb2.A3);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == yb2.B3) {
                    this.m = obtainStyledAttributes.getResourceId(index, this.m);
                } else if (index == yb2.C3) {
                    this.o = obtainStyledAttributes.getInt(index, this.o);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.n == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.n.getLayoutParams();
        layoutParams2.u0.e1(0);
        v60.b B = layoutParams.u0.B();
        v60.b bVar = v60.b.FIXED;
        if (B != bVar) {
            layoutParams.u0.f1(layoutParams2.u0.U());
        }
        if (layoutParams.u0.R() != bVar) {
            layoutParams.u0.G0(layoutParams2.u0.y());
        }
        layoutParams2.u0.e1(8);
    }

    public void c(ConstraintLayout constraintLayout) {
        if (this.m == -1 && !isInEditMode()) {
            setVisibility(this.o);
        }
        View findViewById = constraintLayout.findViewById(this.m);
        this.n = findViewById;
        if (findViewById != null) {
            ((ConstraintLayout.LayoutParams) findViewById.getLayoutParams()).i0 = true;
            this.n.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.n;
    }

    public int getEmptyVisibility() {
        return this.o;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((width / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((height / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i) {
        View findViewById;
        if (this.m == i) {
            return;
        }
        View view = this.n;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.LayoutParams) this.n.getLayoutParams()).i0 = false;
            this.n = null;
        }
        this.m = i;
        if (i == -1 || (findViewById = ((View) getParent()).findViewById(i)) == null) {
            return;
        }
        findViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i) {
        this.o = i;
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = -1;
        this.n = null;
        this.o = 4;
        a(attributeSet);
    }
}
