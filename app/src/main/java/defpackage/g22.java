package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.drawerlayout.widget.DrawerLayout;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class g22 extends is1 {
    private final DrawerLayout a;
    private final jg2 b;
    private final View c;
    private gi0 d;
    private ei0 e;
    private final hi0 f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends gi0 {
        a(View view) {
            super(view);
        }

        @Override // defpackage.gi0
        public void c() {
            g22.this.b.d(R.id.content, R.id.nav_accounts, null);
            g22.this.a.i();
            g22.this.e.d();
            g22.this.e.notifyDataSetChanged();
        }
    }

    public g22(DrawerLayout drawerLayout, ListView listView, jg2 jg2Var, Context context, k83 k83Var, h93 h93Var) {
        k61.e(drawerLayout, "drawerLayout");
        k61.e(listView, "listView");
        k61.e(jg2Var, "router");
        k61.e(context, "context");
        k61.e(k83Var, "unreadMessages");
        k61.e(h93Var, "urlManager");
        this.a = drawerLayout;
        this.b = jg2Var;
        View findViewById = drawerLayout.findViewById(R.id.drawer);
        k61.d(findViewById, "findViewById(...)");
        this.c = findViewById;
        ei0 ei0Var = new ei0(context, k83Var);
        this.e = ei0Var;
        hi0 hi0Var = new hi0(ei0Var, drawerLayout, context, jg2Var, h93Var);
        this.f = hi0Var;
        listView.setAdapter(this.e);
        listView.setOnItemClickListener(hi0Var);
        a aVar = new a(drawerLayout.findViewById(R.id.drawer_connected));
        this.d = aVar;
        aVar.b(context, listView);
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        k61.c(layoutParams, "null cannot be cast to non-null type androidx.drawerlayout.widget.DrawerLayout.LayoutParams");
        DrawerLayout.LayoutParams layoutParams2 = (DrawerLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) ml1.b(320.0f);
        findViewById.setLayoutParams(layoutParams2);
    }

    @Override // defpackage.is1
    protected ei0 a() {
        return this.e;
    }

    @Override // defpackage.is1
    public void c() {
        super.c();
        m();
    }

    public final void h() {
        this.a.setDrawerLockMode(1);
    }

    public final boolean i() {
        if (!this.a.E(this.c)) {
            return false;
        }
        this.a.g(this.c);
        return true;
    }

    public final void j() {
        this.a.setDrawerLockMode(0);
    }

    public final void k() {
        if (this.a.E(this.c)) {
            this.a.g(this.c);
        } else {
            this.a.setFocusable(false);
            this.a.M(this.c);
        }
    }

    public void l(int i) {
        this.d.e(i);
    }

    public final void m() {
        this.d.a();
    }
}
