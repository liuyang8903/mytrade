package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class l80 extends c71 {
    private qy1 e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a extends RecyclerView.d0 {
        private final ImageView u;
        private final TextView v;

        public a(View view) {
            super(view);
            this.u = (ImageView) view.findViewById(ma2.y1);
            this.v = (TextView) view.findViewById(ma2.e4);
        }

        public void O(int i) {
            this.u.setImageDrawable(oe2.e(this.u.getResources(), i, null));
        }

        public void P(int i) {
            this.u.setColorFilter(this.u.getResources().getColor(i));
        }

        public void Q(int i) {
            this.v.setTextColor(this.u.getResources().getColor(i));
        }

        public void R(int i) {
            this.v.setText(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(n80 n80Var, View view) {
        qy1 qy1Var = this.e;
        if (qy1Var != null) {
            qy1Var.b(n80Var);
        }
    }

    @Override // defpackage.c71
    protected int O(int i) {
        return za2.j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean I(n80 n80Var, n80 n80Var2) {
        return n80Var.a() == n80Var2.a() && n80Var.e() == n80Var2.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public boolean J(n80 n80Var, n80 n80Var2) {
        return n80Var.c() == n80Var2.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void P(a aVar, final n80 n80Var) {
        aVar.O(n80Var.a());
        aVar.R(n80Var.e());
        aVar.Q(n80Var.d());
        aVar.P(n80Var.b());
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: k80
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l80.this.W(n80Var, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view);
    }

    public void Z(qy1 qy1Var) {
        this.e = qy1Var;
    }
}
