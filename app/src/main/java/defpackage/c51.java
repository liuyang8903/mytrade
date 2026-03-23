package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class c51 extends m21 {
    private int e;
    private pq1 f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a extends RecyclerView.d0 {
        TextView u;
        RadioButton v;

        public a(View view) {
            super(view);
            this.u = (TextView) view.findViewById(c12.k4);
            this.v = (RadioButton) view.findViewById(c12.l3);
        }

        public void O(Boolean bool) {
            this.v.setChecked(bool.booleanValue());
        }

        public void P(String str) {
            this.u.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(a aVar, a51 a51Var, View view) {
        b0((a51) M(aVar.k()));
        pq1 pq1Var = this.f;
        if (pq1Var != null) {
            pq1Var.b(a51Var);
        }
    }

    @Override // defpackage.m21
    protected int O(int i) {
        return p12.W;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean I(a51 a51Var, a51 a51Var2) {
        return (a51Var == null || a51Var2 == null || a51Var.a() != a51Var2.a()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public boolean J(a51 a51Var, a51 a51Var2) {
        return (a51Var == null || a51Var2 == null || !TextUtils.equals(a51Var.b(), a51Var2.b())) ? false : true;
    }

    public int W() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void P(final a aVar, final a51 a51Var) {
        aVar.P(a51Var.b());
        aVar.O(Boolean.valueOf(this.e == aVar.k()));
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: b51
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c51.this.X(aVar, a51Var, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view);
    }

    public void a0(pq1 pq1Var) {
        this.f = pq1Var;
    }

    public void b0(a51 a51Var) {
        o(this.e);
        int i = 0;
        while (true) {
            if (i >= a()) {
                break;
            }
            if (J((a51) M(i), a51Var)) {
                this.e = i;
                break;
            }
            i++;
        }
        o(this.e);
    }
}
