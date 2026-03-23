package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class hf0 extends m21 {
    private sx0 e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a extends RecyclerView.d0 {
        private final ImageView u;
        private final ImageButton v;
        private final TextView w;

        public a(View view) {
            super(view);
            this.u = (ImageView) view.findViewById(c12.h4);
            this.v = (ImageButton) view.findViewById(c12.G0);
            this.w = (TextView) view.findViewById(c12.o1);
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
    public /* synthetic */ void W(k9 k9Var, View view) {
        this.e.a(k9Var);
    }

    @Override // defpackage.m21
    protected int O(int i) {
        return p12.L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean I(k9 k9Var, k9 k9Var2) {
        if (k9Var.c() == null && k9Var2.c() == null) {
            return true;
        }
        if (k9Var.c() != null) {
            return k9Var.c().equals(k9Var2.c());
        }
        if (k9Var2.c() != null) {
            return k9Var2.c().equals(k9Var.c());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public boolean J(k9 k9Var, k9 k9Var2) {
        return k9Var.b() == k9Var2.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void P(a aVar, final k9 k9Var) {
        Bitmap a2 = new np2().a(k9Var.c(), aVar.a.getContext());
        if (a2 != null) {
            aVar.Q(a2);
        }
        aVar.O(k9Var.a());
        aVar.P(new View.OnClickListener() { // from class: gf0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                hf0.this.W(k9Var, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view);
    }

    public hf0 Z(sx0 sx0Var) {
        this.e = sx0Var;
        return this;
    }
}
