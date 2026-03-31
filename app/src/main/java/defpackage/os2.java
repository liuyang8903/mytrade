package defpackage;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContextView;
import defpackage.f2;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class os2 extends f2 implements e.a {
    private Context o;
    private ActionBarContextView p;
    private f2.a q;
    private WeakReference r;
    private boolean s;
    private boolean t;
    private e u;

    public os2(Context context, ActionBarContextView actionBarContextView, f2.a aVar, boolean z) {
        this.o = context;
        this.p = actionBarContextView;
        this.q = aVar;
        e X = new e(actionBarContextView.getContext()).X(1);
        this.u = X;
        X.W(this);
        this.t = z;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(e eVar, MenuItem menuItem) {
        return this.q.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(e eVar) {
        k();
        this.p.l();
    }

    @Override // defpackage.f2
    public void c() {
        if (this.s) {
            return;
        }
        this.s = true;
        this.q.b(this);
    }

    @Override // defpackage.f2
    public View d() {
        WeakReference weakReference = this.r;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.f2
    public Menu e() {
        return this.u;
    }

    @Override // defpackage.f2
    public MenuInflater f() {
        return new zv2(this.p.getContext());
    }

    @Override // defpackage.f2
    public CharSequence g() {
        return this.p.getSubtitle();
    }

    @Override // defpackage.f2
    public CharSequence i() {
        return this.p.getTitle();
    }

    @Override // defpackage.f2
    public void k() {
        this.q.d(this, this.u);
    }

    @Override // defpackage.f2
    public boolean l() {
        return this.p.j();
    }

    @Override // defpackage.f2
    public void m(View view) {
        this.p.setCustomView(view);
        this.r = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.f2
    public void n(int i) {
        o(this.o.getString(i));
    }

    @Override // defpackage.f2
    public void o(CharSequence charSequence) {
        this.p.setSubtitle(charSequence);
    }

    @Override // defpackage.f2
    public void q(int i) {
        r(this.o.getString(i));
    }

    @Override // defpackage.f2
    public void r(CharSequence charSequence) {
        this.p.setTitle(charSequence);
    }

    @Override // defpackage.f2
    public void s(boolean z) {
        super.s(z);
        this.p.setTitleOptional(z);
    }
}
