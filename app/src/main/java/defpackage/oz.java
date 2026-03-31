package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import defpackage.cb1;
import java.util.HashMap;
import java.util.Map;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class oz extends cb1 {
    private final e2 g;
    private long h;
    private final Map i;
    private qy1 j;

    public oz(Context context, e2 e2Var) {
        super(context);
        this.i = new HashMap();
        this.g = e2Var;
    }

    private int U(int i) {
        if (i == 0) {
            return hb2.X;
        }
        if (i == 3) {
            return hb2.Q;
        }
        if (i != 7) {
            return 0;
        }
        return hb2.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(int i, View view) {
        qy1 qy1Var = this.j;
        if (qy1Var != null) {
            qy1Var.b(Integer.valueOf(i));
        }
    }

    @Override // defpackage.cb1
    protected View M(ViewGroup viewGroup) {
        return LayoutInflater.from(this.d).inflate(za2.S, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.cb1
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public void J(ChatUser chatUser, final int i, cb1.b bVar) {
        if (bVar instanceof cb1.a) {
            return;
        }
        View view = bVar.a;
        if (chatUser == null) {
            view.setVisibility(8);
            return;
        }
        view.setVisibility(0);
        ((TextView) view.findViewById(ma2.A2)).setText(lz.b(chatUser));
        ((TextView) view.findViewById(ma2.Y1)).setText(chatUser.login);
        fn.c(chatUser).c((ImageView) view.findViewById(ma2.y1)).e();
        view.findViewById(ma2.A1).setVisibility(8);
        TextView textView = (TextView) view.findViewById(ma2.v4);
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
        view.setOnClickListener(new View.OnClickListener() { // from class: nz
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                oz.this.V(i, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.cb1
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public ChatUser K(int i) {
        int[] iArr = new int[1];
        ChatUser O = this.g.O(this.h, i, iArr);
        this.i.put(O, iArr);
        return O;
    }

    public void W(qy1 qy1Var) {
        this.j = qy1Var;
    }

    public void X(long j) {
        e2 e2Var = this.g;
        this.h = j;
        Q(e2Var.P(j));
    }
}
