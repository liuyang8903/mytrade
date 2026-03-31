package net.metaquotes.channels;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
