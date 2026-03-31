package defpackage;

import android.view.View;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class dn extends kg {
    private e21 H0;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        e21 e21Var = this.H0;
        if (e21Var != null) {
            e21Var.a(Integer.valueOf(hb2.N0));
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        e21 e21Var = this.H0;
        if (e21Var != null) {
            e21Var.a(Integer.valueOf(hb2.P0));
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        e21 e21Var = this.H0;
        if (e21Var != null) {
            e21Var.a(Integer.valueOf(hb2.O0));
        }
        n2();
    }

    @Override // defpackage.kg
    protected int H2() {
        return za2.b;
    }

    @Override // defpackage.kg
    public String I2() {
        return dn.class.getSimpleName();
    }

    @Override // defpackage.kg
    protected void L2() {
        F2(ma2.L).setOnClickListener(new View.OnClickListener() { // from class: an
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dn.this.W2(view);
            }
        });
        F2(ma2.n1).setOnClickListener(new View.OnClickListener() { // from class: bn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dn.this.X2(view);
            }
        });
        F2(ma2.i1).setOnClickListener(new View.OnClickListener() { // from class: cn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dn.this.Y2(view);
            }
        });
    }

    public dn Z2(e21 e21Var) {
        this.H0 = e21Var;
        return this;
    }
}
