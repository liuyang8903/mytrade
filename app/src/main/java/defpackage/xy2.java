package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xy2 extends is1 {
    private final jg2 a;
    private ei0 b;
    private final vd3 c;

    public xy2(ListView listView, jg2 jg2Var, Context context, h93 h93Var, k83 k83Var) {
        k61.e(listView, "listView");
        k61.e(jg2Var, "router");
        k61.e(context, "context");
        k61.e(h93Var, "urlManager");
        k61.e(k83Var, "unreadMessages");
        this.a = jg2Var;
        ei0 ei0Var = new ei0(context, k83Var);
        this.b = ei0Var;
        vd3 vd3Var = new vd3(ei0Var, context, jg2Var, h93Var);
        this.c = vd3Var;
        listView.setAdapter(this.b);
        listView.setOnItemClickListener(vd3Var);
        View inflate = i(context).inflate(R.layout.menu_footer_items, (ViewGroup) null);
        k61.d(inflate, "inflate(...)");
        View findViewById = inflate.findViewById(R.id.settings);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: vy2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    xy2.g(xy2.this, view);
                }
            });
        }
        View findViewById2 = inflate.findViewById(R.id.about);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: wy2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    xy2.h(xy2.this, view);
                }
            });
        }
        listView.addFooterView(inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(xy2 xy2Var, View view) {
        xy2Var.j(R.id.nav_settings, new fp2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(xy2 xy2Var, View view) {
        xy2Var.j(R.id.nav_about, new b());
    }

    private final LayoutInflater i(Context context) {
        Object systemService = context.getSystemService("layout_inflater");
        k61.c(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        return (LayoutInflater) systemService;
    }

    private final void j(int i, m71 m71Var) {
        this.a.d(R.id.content_dialog, i, m71Var.b());
    }

    @Override // defpackage.is1
    protected ei0 a() {
        return this.b;
    }

    @Override // defpackage.is1
    public void b(int i) {
        this.c.a(i);
        super.b(i);
    }
}
