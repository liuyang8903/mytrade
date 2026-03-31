package defpackage;

import android.view.View;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.common.TabBar;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class dg implements View.OnClickListener {
    public static final a o = new a(null);
    private final TabBar m;
    private final jg2 n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    public dg(TabBar tabBar, jg2 jg2Var) {
        k61.e(tabBar, "tabBar");
        k61.e(jg2Var, "router");
        this.m = tabBar;
        this.n = jg2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        k61.e(view, "v");
        int selected = this.m.getSelected();
        if (selected == 0) {
            this.n.d(R.id.content_bottom, R.id.nav_trade, null);
        } else if (selected == 1) {
            this.n.d(R.id.content_bottom, R.id.nav_history, null);
        } else {
            if (selected != 2) {
                return;
            }
            this.n.d(R.id.content_bottom, R.id.nav_journal, null);
        }
    }
}
