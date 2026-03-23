package net.metaquotes.channels;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class CustomScrollView extends ScrollView {
    private Integer m;

    public CustomScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Integer num = this.m;
        if (num != null) {
            scrollTo(0, num.intValue());
        }
    }

    public void setStartPosition(int i) {
        this.m = Integer.valueOf(i);
    }

    public CustomScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
