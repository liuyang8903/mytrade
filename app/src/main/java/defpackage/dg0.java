package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import androidx.drawerlayout.widget.DrawerLayout;
import defpackage.ag0;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class dg0 implements AdapterView.OnItemClickListener {
    private final ag0 m;
    private final DrawerLayout n;
    private final Context o;
    private final e62 p;
    private final rv2 q;

    public dg0(ag0 ag0Var, DrawerLayout drawerLayout, Context context, e62 e62Var, rv2 rv2Var) {
        v11.e(ag0Var, "_mDrawerAdapter");
        v11.e(drawerLayout, "_mDrawerLayout");
        v11.e(context, "context");
        v11.e(e62Var, "router");
        v11.e(rv2Var, "urlManager");
        this.m = ag0Var;
        this.n = drawerLayout;
        this.o = context;
        this.p = e62Var;
        this.q = rv2Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        boolean z;
        v11.e(adapterView, "parent");
        v11.e(view, "view");
        Object item = this.m.getItem(i);
        v11.c(item, "null cannot be cast to non-null type net.metaquotes.metatrader4.ui.drawer.DrawerAdapter.DrawerRecord");
        ag0.a aVar = (ag0.a) item;
        int i2 = aVar.c;
        if (i2 == R.id.drawer_item_tradays_app) {
            ar2.h(this.o);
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
