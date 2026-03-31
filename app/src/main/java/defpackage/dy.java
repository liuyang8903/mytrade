package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class dy extends o01 {
    e2 M0;
    wb N0;
    private p11 O0;
    private p11 P0;
    private p11 Q0;
    private p11 R0;

    private ChatUser d3() {
        return this.M0.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        p11 p11Var = this.O0;
        if (p11Var != null) {
            p11Var.a();
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        p11 p11Var = this.O0;
        if (p11Var != null) {
            p11Var.a();
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j3(View view) {
        p11 p11Var = this.Q0;
        if (p11Var != null) {
            p11Var.a();
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k3(View view) {
        p11 p11Var = this.R0;
        if (p11Var != null) {
            p11Var.a();
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        p11 p11Var = this.P0;
        if (p11Var != null) {
            p11Var.a();
        }
        n2();
    }

    @Override // defpackage.kg
    protected int H2() {
        return za2.g;
    }

    @Override // defpackage.kg
    public String I2() {
        return dy.class.getSimpleName();
    }

    @Override // defpackage.kg
    protected void L2() {
        ImageView imageView = (ImageView) F2(ma2.m);
        TextView textView = (TextView) F2(ma2.A2);
        TextView textView2 = (TextView) F2(ma2.Y1);
        ChatUser d3 = d3();
        if (d3 != null) {
            fn.c(d3).c(imageView).e();
        }
        textView.setText(f3());
        textView2.setText(String.format("%s%s", "@", e3()));
        if (this.N0.b().isEmpty()) {
            K2(F2(ma2.G3), F2(ma2.q));
        }
        F2(ma2.l0).setOnClickListener(new View.OnClickListener() { // from class: wx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dy.this.g3(view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: xx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dy.this.h3(view);
            }
        });
        F2(ma2.Z2).setOnClickListener(new View.OnClickListener() { // from class: yx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dy.this.i3(view);
            }
        });
        F2(ma2.q).setOnClickListener(new View.OnClickListener() { // from class: zx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dy.this.j3(view);
            }
        });
        F2(ma2.v3).setOnClickListener(new View.OnClickListener() { // from class: ay
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dy.this.k3(view);
            }
        });
        F2(ma2.e2).setOnClickListener(new View.OnClickListener() { // from class: cy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dy.this.l3(view);
            }
        });
    }

    public String e3() {
        return this.M0.C();
    }

    public String f3() {
        return lz.b(d3());
    }

    public dy m3(p11 p11Var) {
        this.Q0 = p11Var;
        return this;
    }

    public dy n3(p11 p11Var) {
        this.P0 = p11Var;
        return this;
    }

    public dy o3(p11 p11Var) {
        this.O0 = p11Var;
        return this;
    }

    public dy p3(p11 p11Var) {
        this.R0 = p11Var;
        return this;
    }
}
