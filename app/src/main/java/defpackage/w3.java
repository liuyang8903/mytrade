package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.w3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class w3 extends c71 {
    private static final int f = za2.n0;
    private qy1 e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends RecyclerView.d0 {
        private final TextView u;
        private final ImageView v;

        public a(View view) {
            super(view);
            this.u = (TextView) view.findViewById(ma2.e4);
            this.v = (ImageView) view.findViewById(ma2.F1);
        }

        public static /* synthetic */ void O(qy1 qy1Var, gl0 gl0Var, View view) {
            if (qy1Var != null) {
                qy1Var.b(gl0Var);
            }
        }

        public void P(final gl0 gl0Var, final qy1 qy1Var) {
            this.u.setText(gl0Var.c());
            this.u.setTextColor(i80.c(this.a.getContext(), gl0Var.b()));
            if (gl0Var.a() != null) {
                this.v.setVisibility(0);
                this.v.setImageResource(gl0Var.a().intValue());
            } else {
                this.v.setVisibility(8);
            }
            this.a.setOnClickListener(new View.OnClickListener() { // from class: v3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    w3.a.O(qy1.this, gl0Var, view);
                }
            });
        }
    }

    @Override // defpackage.c71
    protected int O(int i) {
        return f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public boolean I(gl0 gl0Var, gl0 gl0Var2) {
        return gl0Var.c() == gl0Var2.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean J(gl0 gl0Var, gl0 gl0Var2) {
        return gl0Var.equals(gl0Var2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public void P(a aVar, gl0 gl0Var) {
        aVar.P(gl0Var, this.e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view);
    }

    public w3 X(qy1 qy1Var) {
        this.e = qy1Var;
        return this;
    }
}
