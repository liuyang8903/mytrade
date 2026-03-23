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
import defpackage.o22;
import defpackage.o50;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, o22.M2);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == o22.N2) {
                    this.m = obtainStyledAttributes.getResourceId(index, this.m);
                } else if (index == o22.O2) {
                    this.o = obtainStyledAttributes.getInt(index, this.o);
                }
            }
        }
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.n == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.n.getLayoutParams();
        layoutParams2.n0.E0(0);
        o50.b z = layoutParams.n0.z();
        o50.b bVar = o50.b.FIXED;
        if (z != bVar) {
            layoutParams.n0.F0(layoutParams2.n0.Q());
        }
        if (layoutParams.n0.N() != bVar) {
            layoutParams.n0.i0(layoutParams2.n0.w());
        }
        layoutParams2.n0.E0(8);
    }

    public void c(ConstraintLayout constraintLayout) {
        if (this.m == -1 && !isInEditMode()) {
            setVisibility(this.o);
        }
        View findViewById = constraintLayout.findViewById(this.m);
        this.n = findViewById;
        if (findViewById != null) {
            ((ConstraintLayout.LayoutParams) findViewById.getLayoutParams()).b0 = true;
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
            ((ConstraintLayout.LayoutParams) this.n.getLayoutParams()).b0 = false;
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
