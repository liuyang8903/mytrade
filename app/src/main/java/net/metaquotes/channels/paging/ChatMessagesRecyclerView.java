package net.metaquotes.channels.paging;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.cw;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatMessagesRecyclerView extends RecyclerView {
    private final cw W0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends RecyclerView.t {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i) {
            ChatMessagesRecyclerView chatMessagesRecyclerView = ChatMessagesRecyclerView.this;
            chatMessagesRecyclerView.setItemAnimator(i == 0 ? chatMessagesRecyclerView.W0 : null);
        }
    }

    public ChatMessagesRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.W0 = new cw();
        D1();
    }

    private void D1() {
        setItemAnimator(this.W0);
        l(new a());
    }

    public boolean E1() {
        return getScrollState() == 0;
    }

    public ChatMessagesRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.W0 = new cw();
        D1();
    }
}
