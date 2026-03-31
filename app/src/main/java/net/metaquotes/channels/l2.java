package net.metaquotes.channels;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import defpackage.ar1;
import defpackage.f33;
import defpackage.ma2;
import defpackage.qp1;
import defpackage.qz1;
import net.metaquotes.channels.l2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class l2 {
    private final Toolbar a;
    private final qp1 b;
    private final b c;
    private final qp1.c d;
    private a e;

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

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            qz1 qz1Var;
            if (!this.m || (qz1Var = this.o) == null) {
                if (this.n.P() || l2.this.e == null) {
                    return;
                }
                l2.this.e.a();
                return;
            }
            if (qz1Var.isOpen()) {
                this.o.close();
            } else {
                this.o.a();
            }
        }
    }

    public l2(Toolbar toolbar, final int i, qp1 qp1Var, qz1 qz1Var) {
        View findViewById;
        this.a = toolbar;
        this.b = qp1Var;
        this.c = new b(qp1Var, qz1Var);
        qp1.c cVar = new qp1.c() { // from class: w23
            @Override // qp1.c
            public final void a(qp1 qp1Var2, ar1 ar1Var, Bundle bundle) {
                l2.this.d(i, qp1Var2, ar1Var, bundle);
            }
        };
        this.d = cVar;
        if (toolbar != null && (findViewById = toolbar.findViewById(ma2.g)) != null) {
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        }
        qp1Var.i(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(int i, qp1 qp1Var, ar1 ar1Var, Bundle bundle) {
        f(i, ar1Var.r());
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
        qp1 qp1Var = this.b;
        if (qp1Var != null) {
            qp1Var.W(this.d);
        }
    }

    public void f(int i, int i2) {
        if (this.a != null) {
            c(f33.c(i, i2));
        }
    }

    public void g(a aVar) {
        this.e = aVar;
    }
}
