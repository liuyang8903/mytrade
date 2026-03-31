package net.metaquotes.channels;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import defpackage.ma2;
import defpackage.ub2;
import defpackage.za2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ValueField extends FrameLayout {
    private TextView m;
    private TextView n;

    public ValueField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ub2.u2, 0, 0);
        try {
            String string = obtainStyledAttributes.getString(ub2.v2);
            String string2 = obtainStyledAttributes.getString(ub2.w2);
            setHint(string);
            setText(string2);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private void b() {
        View.inflate(getContext(), za2.a0, this);
        this.m = (TextView) findViewById(ma2.u1);
        this.n = (TextView) findViewById(ma2.y4);
        View findViewById = findViewById(ma2.o0);
        if (findViewById == null || getBackground() == null) {
            return;
        }
        findViewById.setBackground(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    public void setHint(CharSequence charSequence) {
        TextView textView = this.m;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setText(CharSequence charSequence) {
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public ValueField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b();
        a(context, attributeSet);
    }
}
