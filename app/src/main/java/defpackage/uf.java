package defpackage;

import android.view.View;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.common.TabBar;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class uf implements View.OnClickListener {
    public static final a o = new a(null);
    private final TabBar m;
    private final e62 n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    public uf(TabBar tabBar, e62 e62Var) {
        v11.e(tabBar, "tabBar");
        v11.e(e62Var, "router");
        this.m = tabBar;
        this.n = e62Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        v11.e(view, "v");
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
