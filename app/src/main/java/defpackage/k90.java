package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.widget.Toast;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class k90 extends bq1 {
    private final Handler d;
    private boolean e;
    private final Activity f;
    private final e62 g;
    private final au1 h;

    public k90(e62 e62Var, Activity activity, au1 au1Var) {
        super(true);
        this.d = new Handler();
        this.g = e62Var;
        this.f = activity;
        this.h = au1Var;
    }

    private void m() {
        if (this.e) {
            this.f.moveTaskToBack(true);
            return;
        }
        this.e = true;
        Toast.makeText(this.f, R.string.repeat_to_exit, 0).show();
        this.d.postDelayed(new Runnable() { // from class: j90
            @Override // java.lang.Runnable
            public final void run() {
                k90.this.n();
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.e = false;
    }

    @Override // defpackage.bq1
    public void d() {
        sk1 a = this.g.a(R.id.content);
        if (!of1.j() && a != null && xc0.g(R.id.content, a.s())) {
            au1 au1Var = this.h;
            if (au1Var == null || !au1Var.i()) {
                m();
                return;
            }
            return;
        }
        if ((a == null || a.s() != R.id.nav_order_send) && !this.g.g(null)) {
            au1 au1Var2 = this.h;
            if (au1Var2 == null || !au1Var2.i()) {
                m();
            }
        }
    }
}
