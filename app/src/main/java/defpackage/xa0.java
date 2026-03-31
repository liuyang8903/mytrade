package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.widget.Toast;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class xa0 extends cy1 {
    private final Handler d;
    private boolean e;
    private final Activity f;
    private final jg2 g;
    private final g22 h;

    public xa0(jg2 jg2Var, Activity activity, g22 g22Var) {
        super(true);
        this.d = new Handler();
        this.g = jg2Var;
        this.f = activity;
        this.h = g22Var;
    }

    private void m() {
        if (this.e) {
            this.f.moveTaskToBack(true);
            return;
        }
        this.e = true;
        Toast.makeText(this.f, R.string.repeat_to_exit, 0).show();
        this.d.postDelayed(new Runnable() { // from class: wa0
            @Override // java.lang.Runnable
            public final void run() {
                xa0.this.n();
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.e = false;
    }

    @Override // defpackage.cy1
    public void d() {
        ar1 a = this.g.a(R.id.content);
        if (!ml1.j() && a != null && xe0.i(R.id.content, a.r())) {
            g22 g22Var = this.h;
            if (g22Var == null || !g22Var.i()) {
                m();
                return;
            }
            return;
        }
        if ((a == null || a.r() != R.id.nav_order_send) && !this.g.g(null)) {
            g22 g22Var2 = this.h;
            if (g22Var2 == null || !g22Var2.i()) {
                m();
            }
        }
    }
}
