package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.drawerlayout.widget.DrawerLayout;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class au1 extends xl1 {
    private final DrawerLayout a;
    private final e62 b;
    private final View c;
    private cg0 d;
    private ag0 e;
    private final dg0 f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends cg0 {
        a(View view) {
            super(view);
        }

        @Override // defpackage.cg0
        public void c() {
            au1.this.b.d(R.id.content, R.id.nav_accounts, null);
            au1.this.a.i();
            au1.this.e.d();
            au1.this.e.notifyDataSetChanged();
        }
    }

    public au1(DrawerLayout drawerLayout, ListView listView, e62 e62Var, Context context, wu2 wu2Var, rv2 rv2Var) {
        v11.e(drawerLayout, "drawerLayout");
        v11.e(listView, "listView");
        v11.e(e62Var, "router");
        v11.e(context, "context");
        v11.e(wu2Var, "unreadMessages");
        v11.e(rv2Var, "urlManager");
        this.a = drawerLayout;
        this.b = e62Var;
        View findViewById = drawerLayout.findViewById(R.id.drawer);
        v11.d(findViewById, "findViewById(...)");
        this.c = findViewById;
        ag0 ag0Var = new ag0(context, wu2Var);
        this.e = ag0Var;
        dg0 dg0Var = new dg0(ag0Var, drawerLayout, context, e62Var, rv2Var);
        this.f = dg0Var;
        listView.setAdapter(this.e);
        listView.setOnItemClickListener(dg0Var);
        a aVar = new a(drawerLayout.findViewById(R.id.drawer_connected));
        this.d = aVar;
        aVar.b(context, listView);
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        v11.c(layoutParams, "null cannot be cast to non-null type androidx.drawerlayout.widget.DrawerLayout.LayoutParams");
        DrawerLayout.LayoutParams layoutParams2 = (DrawerLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) of1.b(320.0f);
        findViewById.setLayoutParams(layoutParams2);
    }

    @Override // defpackage.xl1
    protected ag0 a() {
        return this.e;
    }

    @Override // defpackage.xl1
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
