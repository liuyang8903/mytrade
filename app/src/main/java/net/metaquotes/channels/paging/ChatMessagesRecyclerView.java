package net.metaquotes.channels.paging;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.uw;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatMessagesRecyclerView extends RecyclerView {
    private final uw W0;

    public ChatMessagesRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.W0 = new uw();
        C1();
    }

    private void C1() {
        setItemAnimator(this.W0);
    }

    public boolean D1() {
        return getScrollState() == 0;
    }

    public ChatMessagesRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.W0 = new uw();
        C1();
    }
}
