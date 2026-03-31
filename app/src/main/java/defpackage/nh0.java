package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class nh0 extends c71 {
    private e21 e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends RecyclerView.d0 {
        private final ImageView u;
        private final ImageButton v;
        private final TextView w;

        public a(View view) {
            super(view);
            this.u = (ImageView) view.findViewById(ma2.b4);
            this.v = (ImageButton) view.findViewById(ma2.D0);
            this.w = (TextView) view.findViewById(ma2.j1);
        }

        public void O(String str) {
            this.w.setVisibility(str == null ? 8 : 0);
            this.w.setText(str);
        }

        public void P(View.OnClickListener onClickListener) {
            this.v.setOnClickListener(onClickListener);
        }

        public void Q(Bitmap bitmap) {
            this.u.setImageBitmap(bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(h9 h9Var, View view) {
        this.e.a(h9Var);
    }

    @Override // defpackage.c71
    protected int O(int i) {
        return za2.K;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean I(h9 h9Var, h9 h9Var2) {
        if (h9Var.c() == null && h9Var2.c() == null) {
            return true;
        }
        if (h9Var.c() != null) {
            return h9Var.c().equals(h9Var2.c());
        }
        if (h9Var2.c() != null) {
            return h9Var2.c().equals(h9Var.c());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public boolean J(h9 h9Var, h9 h9Var2) {
        return h9Var.b() == h9Var2.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void P(a aVar, final h9 h9Var) {
        Bitmap a2 = new w13().a(h9Var.c(), aVar.a.getContext());
        if (a2 != null) {
            aVar.Q(a2);
        }
        aVar.O(h9Var.a());
        aVar.P(new View.OnClickListener() { // from class: mh0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                nh0.this.W(h9Var, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view);
    }

    public nh0 Z(e21 e21Var) {
        this.e = e21Var;
        return this;
    }
}
