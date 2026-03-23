package defpackage;

import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class lm extends cg {
    private sx0 H0;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        sx0 sx0Var = this.H0;
        if (sx0Var != null) {
            sx0Var.a(Integer.valueOf(x12.N0));
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        sx0 sx0Var = this.H0;
        if (sx0Var != null) {
            sx0Var.a(Integer.valueOf(x12.P0));
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        sx0 sx0Var = this.H0;
        if (sx0Var != null) {
            sx0Var.a(Integer.valueOf(x12.O0));
        }
        n2();
    }

    @Override // defpackage.cg
    protected int I2() {
        return p12.b;
    }

    @Override // defpackage.cg
    public String J2() {
        return lm.class.getSimpleName();
    }

    @Override // defpackage.cg
    protected void M2() {
        G2(c12.O).setOnClickListener(new View.OnClickListener() { // from class: im
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lm.this.X2(view);
            }
        });
        G2(c12.s1).setOnClickListener(new View.OnClickListener() { // from class: jm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lm.this.Y2(view);
            }
        });
        G2(c12.n1).setOnClickListener(new View.OnClickListener() { // from class: km
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lm.this.Z2(view);
            }
        });
    }

    public lm a3(sx0 sx0Var) {
        this.H0 = sx0Var;
        return this;
    }
}
