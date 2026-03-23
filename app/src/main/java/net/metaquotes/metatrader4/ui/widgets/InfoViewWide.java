package net.metaquotes.metatrader4.ui.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import defpackage.of1;
import defpackage.ro0;
import java.util.ArrayList;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class InfoViewWide extends View {
    private ArrayList m;
    private final Paint n;
    private final Rect o;
    private final Rect p;
    private int q;
    private int r;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        final String a;
        String b;
        final int c;

        a(String str, String str2, int i) {
            this.a = str;
            this.b = str2;
            this.c = i;
        }
    }

    public InfoViewWide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = new Paint();
        this.o = new Rect();
        this.p = new Rect();
        setupUi(context);
    }

    private void setupUi(Context context) {
        this.n.setTypeface(ro0.a(1, context));
        Resources resources = getResources();
        if (resources != null) {
            this.n.setTextSize(getResources().getDisplayMetrics().scaledDensity * 14.0f);
            this.r = resources.getColor(R.color.info_view_wide_text);
        } else {
            this.n.setTextSize(of1.b(14.0f));
            this.r = -16777216;
        }
        this.n.setAntiAlias(true);
        this.q = (int) Math.max(of1.b(30.0f), this.n.getTextSize());
    }

    public void a(String str, String str2) {
        this.m.add(new a(str, str2, this.r));
    }

    public void b() {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            this.m = new ArrayList();
        } else {
            arrayList.clear();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.o == null || this.p == null || this.n == null || this.m == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i = this.q;
        int textSize = ((int) (i - this.n.getTextSize())) / 2;
        int i2 = paddingLeft;
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            a aVar = (a) this.m.get(i3);
            if (aVar != null) {
                Paint paint = this.n;
                String str = aVar.a;
                paint.getTextBounds(str, 0, str.length(), this.o);
                Paint paint2 = this.n;
                String str2 = aVar.b;
                paint2.getTextBounds(str2, 0, str2.length(), this.p);
                if (((int) of1.b(10.0f)) + ((int) of1.b(8.0f)) + this.o.width() + this.p.width() + i2 + paddingRight >= getWidth()) {
                    i += this.q;
                    i2 = paddingLeft;
                }
                this.n.setColor(this.r);
                float f = i - textSize;
                canvas.drawText(aVar.a, i2, f, this.n);
                int width = i2 + ((int) (this.o.width() + of1.b(8.0f)));
                this.n.setColor(aVar.c);
                canvas.drawText(aVar.b, width, f, this.n);
                i2 = width + this.p.width() + ((int) of1.b(10.0f));
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.o == null || this.p == null || this.n == null || this.m == null) {
            return;
        }
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i3 = this.q;
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            a aVar = (a) obj;
            if (aVar != null) {
                Paint paint = this.n;
                String str = aVar.a;
                paint.getTextBounds(str, 0, str.length(), this.o);
                Paint paint2 = this.n;
                String str2 = aVar.b;
                paint2.getTextBounds(str2, 0, str2.length(), this.p);
                int b = ((int) of1.b(10.0f)) + ((int) of1.b(8.0f)) + this.o.width() + this.p.width();
                if (paddingLeft + b + paddingRight >= getMeasuredWidth()) {
                    i3 += this.q;
                    paddingLeft = 0;
                }
                paddingLeft += b;
            }
        }
        setMeasuredDimension(i, i3);
    }

    public InfoViewWide(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = new Paint();
        this.o = new Rect();
        this.p = new Rect();
        setupUi(context);
    }
}
