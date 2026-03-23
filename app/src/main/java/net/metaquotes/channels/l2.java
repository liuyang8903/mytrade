package net.metaquotes.channels;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import defpackage.c12;
import defpackage.ij1;
import defpackage.qr1;
import defpackage.sk1;
import defpackage.tq2;
import net.metaquotes.channels.l2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class l2 {
    private final Toolbar a;
    private final ij1 b;
    private final b c;
    private final ij1.c d;
    private a e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        boolean a();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class b implements View.OnClickListener {
        boolean m = false;
        private final ij1 n;
        private final qr1 o;

        b(ij1 ij1Var, qr1 qr1Var) {
            this.n = ij1Var;
            this.o = qr1Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            qr1 qr1Var;
            if (!this.m || (qr1Var = this.o) == null) {
                if (this.n.P() || l2.this.e == null) {
                    return;
                }
                l2.this.e.a();
                return;
            }
            if (qr1Var.isOpen()) {
                this.o.close();
            } else {
                this.o.a();
            }
        }
    }

    public l2(Toolbar toolbar, final int i, ij1 ij1Var, qr1 qr1Var) {
        View findViewById;
        this.a = toolbar;
        this.b = ij1Var;
        this.c = new b(ij1Var, qr1Var);
        ij1.c cVar = new ij1.c() { // from class: kq2
            @Override // ij1.c
            public final void a(ij1 ij1Var2, sk1 sk1Var, Bundle bundle) {
                l2.this.d(i, ij1Var2, sk1Var, bundle);
            }
        };
        this.d = cVar;
        if (toolbar != null && (findViewById = toolbar.findViewById(c12.g)) != null) {
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        }
        ij1Var.i(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(int i, ij1 ij1Var, sk1 sk1Var, Bundle bundle) {
        f(i, sk1Var.s());
    }

    public void c(boolean z) {
        Toolbar toolbar = this.a;
        if (toolbar != null) {
            toolbar.l(z);
            this.c.m = z;
            if (this.a.getOnBackListener() != null) {
                return;
            }
            this.a.setOnBackListener(this.c);
        }
    }

    public void e() {
        this.e = null;
        ij1 ij1Var = this.b;
        if (ij1Var != null) {
            ij1Var.W(this.d);
        }
    }

    public void f(int i, int i2) {
        if (this.a != null) {
            c(tq2.c(i, i2));
        }
    }

    public void g(a aVar) {
        this.e = aVar;
    }
}
