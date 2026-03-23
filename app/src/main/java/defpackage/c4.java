package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.c4;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class c4 extends m21 {
    private static final int f = p12.o0;
    private pq1 e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a extends RecyclerView.d0 {
        private final TextView u;
        private final ImageView v;

        public a(View view) {
            super(view);
            this.u = (TextView) view.findViewById(c12.k4);
            this.v = (ImageView) view.findViewById(c12.K1);
        }

        public static /* synthetic */ void O(pq1 pq1Var, ti0 ti0Var, View view) {
            if (pq1Var != null) {
                pq1Var.b(ti0Var);
            }
        }

        public void P(final ti0 ti0Var, final pq1 pq1Var) {
            this.u.setText(ti0Var.c());
            this.u.setTextColor(c70.c(this.a.getContext(), ti0Var.b()));
            if (ti0Var.a() != null) {
                this.v.setVisibility(0);
                this.v.setImageResource(ti0Var.a().intValue());
            } else {
                this.v.setVisibility(8);
            }
            this.a.setOnClickListener(new View.OnClickListener() { // from class: b4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c4.a.O(pq1.this, ti0Var, view);
                }
            });
        }
    }

    @Override // defpackage.m21
    protected int O(int i) {
        return f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public boolean I(ti0 ti0Var, ti0 ti0Var2) {
        return ti0Var.c() == ti0Var2.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean J(ti0 ti0Var, ti0 ti0Var2) {
        return ti0Var.equals(ti0Var2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public void P(a aVar, ti0 ti0Var) {
        aVar.P(ti0Var, this.e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view);
    }

    public c4 X(pq1 pq1Var) {
        this.e = pq1Var;
        return this;
    }
}
