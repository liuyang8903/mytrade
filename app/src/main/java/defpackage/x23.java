package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import defpackage.qp1;
import java.util.Set;
import net.metaquotes.channels.Toolbar;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class x23 {
    private a a;
    private final View b;
    private final b c;
    private final qp1 d;
    private qp1.c e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        boolean a();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class b implements View.OnClickListener {
        boolean m = false;
        private final qp1 n;
        private final qz1 o;

        b(qp1 qp1Var, qz1 qz1Var) {
            this.n = qp1Var;
            this.o = qz1Var;
        }

        private void a(qz1 qz1Var) {
            if (qz1Var != null) {
                if (qz1Var.isOpen()) {
                    qz1Var.close();
                } else {
                    qz1Var.a();
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.m) {
                a(this.o);
            } else {
                if (this.n.P() || x23.this.a == null) {
                    return;
                }
                x23.this.a.a();
            }
        }
    }

    public x23(View view, final int i, qp1 qp1Var, qz1 qz1Var) {
        View findViewById;
        View findViewById2;
        this.b = view;
        this.d = qp1Var;
        this.c = new b(qp1Var, qz1Var);
        if (view != null && (findViewById2 = view.findViewById(R.id.actionbar_back_icon)) != null) {
            findViewById2.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        }
        if (!ml1.j() && view != null && (findViewById = view.findViewById(R.id.action_bar_phone)) != null) {
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        }
        qp1.c cVar = new qp1.c() { // from class: v23
            @Override // qp1.c
            public final void a(qp1 qp1Var2, ar1 ar1Var, Bundle bundle) {
                x23.this.f(i, qp1Var2, ar1Var, bundle);
            }
        };
        this.e = cVar;
        qp1Var.i(cVar);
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
    public /* synthetic */ void f(int i, qp1 qp1Var, ar1 ar1Var, Bundle bundle) {
        h(i, ar1Var.r());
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
        qp1.c cVar;
        this.a = null;
        qp1 qp1Var = this.d;
        if (qp1Var == null || (cVar = this.e) == null) {
            return;
        }
        qp1Var.W(cVar);
    }

    public void h(int i, int i2) {
        if (this.b != null) {
            Set c = xe0.c();
            e((c == null || c.isEmpty()) ? xe0.f(i, i2) : c.contains(Integer.valueOf(i2)));
        }
    }

    public void i(a aVar) {
        this.a = aVar;
    }
}
