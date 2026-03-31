package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import androidx.drawerlayout.widget.DrawerLayout;
import defpackage.ei0;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class hi0 implements AdapterView.OnItemClickListener {
    private final ei0 m;
    private final DrawerLayout n;
    private final Context o;
    private final jg2 p;
    private final h93 q;

    public hi0(ei0 ei0Var, DrawerLayout drawerLayout, Context context, jg2 jg2Var, h93 h93Var) {
        k61.e(ei0Var, "_mDrawerAdapter");
        k61.e(drawerLayout, "_mDrawerLayout");
        k61.e(context, "context");
        k61.e(jg2Var, "router");
        k61.e(h93Var, "urlManager");
        this.m = ei0Var;
        this.n = drawerLayout;
        this.o = context;
        this.p = jg2Var;
        this.q = h93Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        boolean z;
        k61.e(adapterView, "parent");
        k61.e(view, "view");
        Object item = this.m.getItem(i);
        k61.c(item, "null cannot be cast to non-null type net.metaquotes.metatrader4.ui.drawer.DrawerAdapter.DrawerRecord");
        ei0.a aVar = (ei0.a) item;
        int i2 = aVar.c;
        if (i2 == R.id.drawer_item_tradays_app) {
            m33.h(this.o);
            return;
        }
        boolean z2 = false;
        if (i2 == R.id.drawer_item_traders_community) {
            this.q.e(this.o);
            z = false;
        } else {
            z = true;
        }
        if (aVar.c == R.id.drawer_item_algo_trading) {
            this.q.d(this.o);
        } else {
            z2 = z;
        }
        this.n.i();
        if (z2) {
            this.m.m(i);
            this.m.notifyDataSetChanged();
            this.p.d(R.id.content, this.m.g(), null);
        }
    }
}
