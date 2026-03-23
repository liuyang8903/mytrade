package net.metaquotes.channels;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import defpackage.c12;
import defpackage.k22;
import defpackage.p12;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k22.m2, 0, 0);
        try {
            String string = obtainStyledAttributes.getString(k22.n2);
            String string2 = obtainStyledAttributes.getString(k22.o2);
            setHint(string);
            setText(string2);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private void b() {
        View.inflate(getContext(), p12.b0, this);
        this.m = (TextView) findViewById(c12.z1);
        this.n = (TextView) findViewById(c12.E4);
        View findViewById = findViewById(c12.r0);
        if (findViewById == null || getBackground() == null) {
            return;
        }
        findViewById.setBackground(null);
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

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
    }
}
