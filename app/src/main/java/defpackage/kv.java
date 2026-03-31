package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import net.metaquotes.channels.paging.ChatMessagesRecyclerView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class kv {
    public static double a = 2.0d;

    public static /* synthetic */ void a(RecyclerView recyclerView, float f, int i) {
        wb1 wb1Var = new wb1(recyclerView.getContext(), 1, f);
        wb1Var.p(i);
        recyclerView.getLayoutManager().P1(wb1Var);
    }

    private static void b(RecyclerView recyclerView, int i) {
        int i2;
        RecyclerView.p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int i22 = linearLayoutManager.i2();
            int f2 = linearLayoutManager.f2();
            int round = (int) Math.round((i22 - f2) * a);
            int i3 = (i22 + f2) / 2;
            int i4 = i - round;
            if (i4 != i && i3 < i4) {
                recyclerView.m1(i4);
                return;
            }
            int i5 = i + round;
            if (i5 != i && i3 > i5) {
                recyclerView.m1(i5);
            } else {
                if (i4 != i5 || round != 0 || (i2 = i + 5) < 0 || f2 <= i2) {
                    return;
                }
                recyclerView.m1(i2);
            }
        }
    }

    public static void c(ChatMessagesRecyclerView chatMessagesRecyclerView, int i) {
        d(chatMessagesRecyclerView, i, 1.0f);
    }

    public static void d(ChatMessagesRecyclerView chatMessagesRecyclerView, int i, float f) {
        if (chatMessagesRecyclerView == null || i < 0) {
            return;
        }
        b(chatMessagesRecyclerView, i);
        e(chatMessagesRecyclerView, i, f);
    }

    private static void e(final RecyclerView recyclerView, final int i, final float f) {
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        recyclerView.post(new Runnable() { // from class: jv
            @Override // java.lang.Runnable
            public final void run() {
                kv.a(RecyclerView.this, f, i);
            }
        });
    }
}
