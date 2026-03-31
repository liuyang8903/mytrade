package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class aa1 extends c71 {
    private int e;
    private qy1 f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a extends RecyclerView.d0 {
        TextView u;
        RadioButton v;

        public a(View view) {
            super(view);
            this.u = (TextView) view.findViewById(ma2.e4);
            this.v = (RadioButton) view.findViewById(ma2.g3);
        }

        public void O(Boolean bool) {
            this.v.setChecked(bool.booleanValue());
        }

        public void P(String str) {
            this.u.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(a aVar, y91 y91Var, View view) {
        b0((y91) M(aVar.k()));
        qy1 qy1Var = this.f;
        if (qy1Var != null) {
            qy1Var.b(y91Var);
        }
    }

    @Override // defpackage.c71
    protected int O(int i) {
        return za2.V;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean I(y91 y91Var, y91 y91Var2) {
        return (y91Var == null || y91Var2 == null || y91Var.a() != y91Var2.a()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public boolean J(y91 y91Var, y91 y91Var2) {
        return (y91Var == null || y91Var2 == null || !TextUtils.equals(y91Var.b(), y91Var2.b())) ? false : true;
    }

    public int W() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void P(final a aVar, final y91 y91Var) {
        aVar.P(y91Var.b());
        aVar.O(Boolean.valueOf(this.e == aVar.k()));
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: z91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                aa1.this.X(aVar, y91Var, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view);
    }

    public void a0(qy1 qy1Var) {
        this.f = qy1Var;
    }

    public void b0(y91 y91Var) {
        o(this.e);
        int i = 0;
        while (true) {
            if (i >= a()) {
                break;
            }
            if (J((y91) M(i), y91Var)) {
                this.e = i;
                break;
            }
            i++;
        }
        o(this.e);
    }
}
