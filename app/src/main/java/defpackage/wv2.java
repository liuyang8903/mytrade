package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import defpackage.f2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class wv2 extends ActionMode {
    final Context a;
    final f2 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a implements f2.a {
        final ActionMode.Callback a;
        final Context b;
        final ArrayList c = new ArrayList();
        final br2 d = new br2();

        public a(Context context, ActionMode.Callback callback) {
            this.b = context;
            this.a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = (Menu) this.d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            tj1 tj1Var = new tj1(this.b, (yv2) menu);
            this.d.put(menu, tj1Var);
            return tj1Var;
        }

        @Override // f2.a
        public boolean a(f2 f2Var, MenuItem menuItem) {
            return this.a.onActionItemClicked(e(f2Var), new qj1(this.b, (aw2) menuItem));
        }

        @Override // f2.a
        public void b(f2 f2Var) {
            this.a.onDestroyActionMode(e(f2Var));
        }

        @Override // f2.a
        public boolean c(f2 f2Var, Menu menu) {
            return this.a.onCreateActionMode(e(f2Var), f(menu));
        }

        @Override // f2.a
        public boolean d(f2 f2Var, Menu menu) {
            return this.a.onPrepareActionMode(e(f2Var), f(menu));
        }

        public ActionMode e(f2 f2Var) {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                wv2 wv2Var = (wv2) this.c.get(i);
                if (wv2Var != null && wv2Var.b == f2Var) {
                    return wv2Var;
                }
            }
            wv2 wv2Var2 = new wv2(this.b, f2Var);
            this.c.add(wv2Var2);
            return wv2Var2;
        }
    }

    public wv2(Context context, f2 f2Var) {
        this.a = context;
        this.b = f2Var;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new tj1(this.a, (yv2) this.b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.b.s(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.b.n(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.b.q(i);
    }
}
