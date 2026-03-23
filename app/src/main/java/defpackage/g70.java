package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class g70 extends m21 {
    private pq1 e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a extends RecyclerView.d0 {
        private final ImageView u;
        private final TextView v;

        public a(View view) {
            super(view);
            this.u = (ImageView) view.findViewById(c12.D1);
            this.v = (TextView) view.findViewById(c12.k4);
        }

        public void O(int i) {
            this.u.setImageDrawable(u42.e(this.u.getResources(), i, null));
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
    public /* synthetic */ void W(i70 i70Var, View view) {
        pq1 pq1Var = this.e;
        if (pq1Var != null) {
            pq1Var.b(i70Var);
        }
    }

    @Override // defpackage.m21
    protected int O(int i) {
        return p12.j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean I(i70 i70Var, i70 i70Var2) {
        return i70Var.a() == i70Var2.a() && i70Var.e() == i70Var2.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public boolean J(i70 i70Var, i70 i70Var2) {
        return i70Var.c() == i70Var2.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void P(a aVar, final i70 i70Var) {
        aVar.O(i70Var.a());
        aVar.R(i70Var.e());
        aVar.Q(i70Var.d());
        aVar.P(i70Var.b());
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: f70
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g70.this.W(i70Var, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view);
    }

    public void Z(pq1 pq1Var) {
        this.e = pq1Var;
    }
}
