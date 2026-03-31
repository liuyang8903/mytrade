package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.e;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class m extends e implements SubMenu {
    private e N;
    private g O;

    public m(Context context, e eVar, g gVar) {
        super(context);
        this.N = eVar;
        this.O = gVar;
    }

    @Override // androidx.appcompat.view.menu.e
    public e F() {
        return this.N.F();
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean I() {
        return this.N.I();
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean J() {
        return this.N.J();
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean K() {
        return this.N.K();
    }

    @Override // androidx.appcompat.view.menu.e
    public void W(e.a aVar) {
        this.N.W(aVar);
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean f(g gVar) {
        return this.N.f(gVar);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.O;
    }

    @Override // androidx.appcompat.view.menu.e
    boolean h(e eVar, MenuItem menuItem) {
        return super.h(eVar, menuItem) || this.N.h(eVar, menuItem);
    }

    public Menu j0() {
        return this.N;
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean m(g gVar) {
        return this.N.m(gVar);
    }

    @Override // androidx.appcompat.view.menu.e, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.N.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.a0(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.d0(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.e0(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.O.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.e, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.N.setQwertyMode(z);
    }

    @Override // androidx.appcompat.view.menu.e
    public String v() {
        g gVar = this.O;
        int itemId = gVar != null ? gVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.v() + ":" + itemId;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.Z(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.c0(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.O.setIcon(i);
        return this;
    }
}
