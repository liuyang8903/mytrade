package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import defpackage.ij1;
import java.util.Set;
import net.metaquotes.channels.Toolbar;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class lq2 {
    private a a;
    private final View b;
    private final b c;
    private final ij1 d;
    private ij1.c e;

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

        private void a(qr1 qr1Var) {
            if (qr1Var != null) {
                if (qr1Var.isOpen()) {
                    qr1Var.close();
                } else {
                    qr1Var.a();
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.m) {
                a(this.o);
            } else {
                if (this.n.P() || lq2.this.a == null) {
                    return;
                }
                lq2.this.a.a();
            }
        }
    }

    public lq2(View view, final int i, ij1 ij1Var, qr1 qr1Var) {
        View findViewById;
        View findViewById2;
        this.b = view;
        this.d = ij1Var;
        this.c = new b(ij1Var, qr1Var);
        if (view != null && (findViewById2 = view.findViewById(R.id.actionbar_back_icon)) != null) {
            findViewById2.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        }
        if (!of1.j() && view != null && (findViewById = view.findViewById(R.id.action_bar_phone)) != null) {
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        }
        ij1.c cVar = new ij1.c() { // from class: jq2
            @Override // ij1.c
            public final void a(ij1 ij1Var2, sk1 sk1Var, Bundle bundle) {
                lq2.this.f(i, ij1Var2, sk1Var, bundle);
            }
        };
        this.e = cVar;
        ij1Var.i(cVar);
    }

    private void c(Toolbar toolbar, boolean z) {
        if (toolbar != null) {
            toolbar.l(z);
            this.c.m = z;
            if (toolbar.getOnBackListener() != null) {
                return;
            }
            toolbar.setOnBackListener(this.c);
        }
    }

    private void d(net.metaquotes.common.ui.Toolbar toolbar, boolean z) {
        if (toolbar != null) {
            toolbar.i(z);
            this.c.m = z;
            if (toolbar.getOnBackListener() != null) {
                return;
            }
            toolbar.setOnBackListener(this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(int i, ij1 ij1Var, sk1 sk1Var, Bundle bundle) {
        h(i, sk1Var.s());
    }

    public void e(boolean z) {
        View view = this.b;
        if (view instanceof net.metaquotes.common.ui.Toolbar) {
            d((net.metaquotes.common.ui.Toolbar) view, z);
        }
        View view2 = this.b;
        if (view2 instanceof Toolbar) {
            c((Toolbar) view2, z);
        }
    }

    public void g() {
        ij1.c cVar;
        this.a = null;
        ij1 ij1Var = this.d;
        if (ij1Var == null || (cVar = this.e) == null) {
            return;
        }
        ij1Var.W(cVar);
    }

    public void h(int i, int i2) {
        if (this.b != null) {
            Set c = xc0.c();
            e((c == null || c.isEmpty()) ? xc0.f(i, i2) : c.contains(Integer.valueOf(i2)));
        }
    }

    public void i(a aVar) {
        this.a = aVar;
    }
}
