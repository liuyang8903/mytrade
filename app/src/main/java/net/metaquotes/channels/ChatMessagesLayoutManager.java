package net.metaquotes.channels;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatMessagesLayoutManager extends LinearLayoutManager {
    private boolean I;

    public ChatMessagesLayoutManager(Context context) {
        super(context);
        this.I = true;
        J2(false);
        I2(true);
    }

    public int S2() {
        return f2();
    }

    public boolean T2(int i) {
        return i <= g2() && i >= b2();
    }

    public boolean U2(int i) {
        return i2() >= i;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
    public boolean r() {
        return this.I && super.r();
    }
}
