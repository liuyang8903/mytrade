package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class kx extends bw0 {
    d2 M0;
    sb N0;
    private dx0 O0;
    private dx0 P0;
    private dx0 Q0;
    private dx0 R0;

    private ChatUser e3() {
        return this.M0.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        dx0 dx0Var = this.O0;
        if (dx0Var != null) {
            dx0Var.a();
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j3(View view) {
        dx0 dx0Var = this.O0;
        if (dx0Var != null) {
            dx0Var.a();
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k3(View view) {
        dx0 dx0Var = this.Q0;
        if (dx0Var != null) {
            dx0Var.a();
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        dx0 dx0Var = this.R0;
        if (dx0Var != null) {
            dx0Var.a();
        }
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m3(View view) {
        dx0 dx0Var = this.P0;
        if (dx0Var != null) {
            dx0Var.a();
        }
        n2();
    }

    @Override // defpackage.cg
    protected int I2() {
        return p12.g;
    }

    @Override // defpackage.cg
    public String J2() {
        return kx.class.getSimpleName();
    }

    @Override // defpackage.cg
    protected void M2() {
        ImageView imageView = (ImageView) G2(c12.m);
        TextView textView = (TextView) G2(c12.F2);
        TextView textView2 = (TextView) G2(c12.d2);
        ChatUser e3 = e3();
        if (e3 != null) {
            nm.c(e3).c(imageView).e();
        }
        textView.setText(g3());
        textView2.setText(String.format("%s%s", "@", f3()));
        if (this.N0.b().isEmpty()) {
            L2(G2(c12.M3), G2(c12.q));
        }
        G2(c12.o0).setOnClickListener(new View.OnClickListener() { // from class: ex
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kx.this.h3(view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: fx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kx.this.i3(view);
            }
        });
        G2(c12.e3).setOnClickListener(new View.OnClickListener() { // from class: gx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kx.this.j3(view);
            }
        });
        G2(c12.q).setOnClickListener(new View.OnClickListener() { // from class: hx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kx.this.k3(view);
            }
        });
        G2(c12.A3).setOnClickListener(new View.OnClickListener() { // from class: ix
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kx.this.l3(view);
            }
        });
        G2(c12.j2).setOnClickListener(new View.OnClickListener() { // from class: jx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kx.this.m3(view);
            }
        });
    }

    public String f3() {
        return this.M0.C();
    }

    public String g3() {
        return ty.b(e3());
    }

    public kx n3(dx0 dx0Var) {
        this.Q0 = dx0Var;
        return this;
    }

    public kx o3(dx0 dx0Var) {
        this.P0 = dx0Var;
        return this;
    }

    public kx p3(dx0 dx0Var) {
        this.O0 = dx0Var;
        return this;
    }

    public kx q3(dx0 dx0Var) {
        this.R0 = dx0Var;
        return this;
    }
}
