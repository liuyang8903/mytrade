package net.metaquotes.common.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import defpackage.i80;
import defpackage.ml1;
import defpackage.oe2;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MetaTraderSpinner extends AppCompatSpinner {
    private Drawable v;
    private Paint w;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends ArrayAdapter {
        private String m;

        public a(Context context, int i, int i2) {
            super(context, i, i2);
        }

        public void a(int i) {
            Resources resources;
            if (getContext() == null || (resources = getContext().getResources()) == null) {
                return;
            }
            c(resources.getString(i));
        }

        public void c(String str) {
            this.m = str;
            notifyDataSetChanged();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            String str;
            View view2 = super.getView(i, view, viewGroup);
            TextView textView = (TextView) view2.findViewById(R.id.param_hint);
            if (textView != null && (str = this.m) != null) {
                textView.setText(str);
            }
            return view2;
        }
    }

    public MetaTraderSpinner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    private void c() {
        Resources resources = getResources();
        if (resources == null) {
            return;
        }
        this.w = new Paint();
        this.v = oe2.e(resources, R.drawable.param_spinner, null);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i80.c(getContext(), R.color.underline_gray), PorterDuff.Mode.SRC_ATOP);
        Drawable drawable = this.v;
        if (drawable != null) {
            drawable.mutate();
            this.v.setColorFilter(porterDuffColorFilter);
        }
        this.w.setColor(resources.getColor(R.color.controls_underline));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() - this.v.getMinimumWidth();
        int height = getHeight() - this.v.getMinimumHeight();
        float c = ml1.c(1.0f, getResources());
        float c2 = ml1.c(6.0f, getResources());
        this.w.setStrokeWidth(ml1.c(1.0f, getResources()));
        float f = c / 2.0f;
        canvas.drawLine(0.0f, getHeight() - f, getWidth(), getHeight() - f, this.w);
        canvas.drawLine(f, getHeight() - c2, f, getHeight(), this.w);
        Drawable drawable = this.v;
        if (drawable != null) {
            drawable.setBounds(width, height, drawable.getMinimumWidth() + width, this.v.getMinimumHeight() + height);
            this.v.draw(canvas);
        }
    }

    public void setSelectionInternal(int i) {
        AdapterView.OnItemSelectedListener onItemSelectedListener = getOnItemSelectedListener();
        setOnItemSelectedListener(null);
        setSelection(i);
        setOnItemSelectedListener(onItemSelectedListener);
    }

    public MetaTraderSpinner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c();
    }
}
