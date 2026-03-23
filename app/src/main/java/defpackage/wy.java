package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import defpackage.d61;
import java.util.HashMap;
import java.util.Map;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class wy extends d61 {
    private final d2 g;
    private long h;
    private final Map i;
    private pq1 j;

    public wy(Context context, d2 d2Var) {
        super(context);
        this.i = new HashMap();
        this.g = d2Var;
    }

    private int U(int i) {
        if (i == 0) {
            return x12.X;
        }
        if (i == 3) {
            return x12.Q;
        }
        if (i != 7) {
            return 0;
        }
        return x12.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(int i, View view) {
        pq1 pq1Var = this.j;
        if (pq1Var != null) {
            pq1Var.b(Integer.valueOf(i));
        }
    }

    @Override // defpackage.d61
    protected View M(ViewGroup viewGroup) {
        return LayoutInflater.from(this.d).inflate(p12.T, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.d61
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public void J(ChatUser chatUser, final int i, d61.b bVar) {
        if (bVar instanceof d61.a) {
            return;
        }
        View view = bVar.a;
        if (chatUser == null) {
            view.setVisibility(8);
            return;
        }
        view.setVisibility(0);
        ((TextView) view.findViewById(c12.F2)).setText(ty.b(chatUser));
        ((TextView) view.findViewById(c12.d2)).setText(chatUser.login);
        nm.c(chatUser).c((ImageView) view.findViewById(c12.D1)).e();
        view.findViewById(c12.F1).setVisibility(8);
        TextView textView = (TextView) view.findViewById(c12.B4);
        int[] iArr = (int[]) this.i.get(chatUser);
        if (iArr != null && iArr.length > 0) {
            int U = U(iArr[0]);
            if (U == 0) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(U);
            }
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: vy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                wy.this.V(i, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.d61
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public ChatUser K(int i) {
        int[] iArr = new int[1];
        ChatUser O = this.g.O(this.h, i, iArr);
        this.i.put(O, iArr);
        return O;
    }

    public void W(pq1 pq1Var) {
        this.j = pq1Var;
    }

    public void X(long j) {
        d2 d2Var = this.g;
        this.h = j;
        Q(d2Var.P(j));
    }
}
