package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class sm2 extends xl1 {
    private final e62 a;
    private ag0 b;
    private final a03 c;

    public sm2(ListView listView, e62 e62Var, Context context, rv2 rv2Var, wu2 wu2Var) {
        v11.e(listView, "listView");
        v11.e(e62Var, "router");
        v11.e(context, "context");
        v11.e(rv2Var, "urlManager");
        v11.e(wu2Var, "unreadMessages");
        this.a = e62Var;
        ag0 ag0Var = new ag0(context, wu2Var);
        this.b = ag0Var;
        a03 a03Var = new a03(ag0Var, context, e62Var, rv2Var);
        this.c = a03Var;
        listView.setAdapter(this.b);
        listView.setOnItemClickListener(a03Var);
        View inflate = i(context).inflate(R.layout.menu_footer_items, (ViewGroup) null);
        v11.d(inflate, "inflate(...)");
        View findViewById = inflate.findViewById(R.id.settings);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: qm2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    sm2.g(sm2.this, view);
                }
            });
        }
        View findViewById2 = inflate.findViewById(R.id.about);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: rm2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    sm2.h(sm2.this, view);
                }
            });
        }
        listView.addFooterView(inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(sm2 sm2Var, View view) {
        sm2Var.j(R.id.nav_settings, new de2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(sm2 sm2Var, View view) {
        sm2Var.j(R.id.nav_about, new b());
    }

    private final LayoutInflater i(Context context) {
        Object systemService = context.getSystemService("layout_inflater");
        v11.c(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        return (LayoutInflater) systemService;
    }

    private final void j(int i, q21 q21Var) {
        this.a.d(R.id.content_dialog, i, q21Var.b());
    }

    @Override // defpackage.xl1
    protected ag0 a() {
        return this.b;
    }

    @Override // defpackage.xl1
    public void b(int i) {
        this.c.a(i);
        super.b(i);
    }
}
