package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class m80 implements ContextMenu {
    private final Menu m;
    private final Context n;
    private CharSequence o;
    private View p;

    public m80(Context context, ContextMenu contextMenu) {
        this.n = context;
        this.m = contextMenu;
    }

    public CharSequence a() {
        return this.o;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return this.m.add(charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        return this.m.addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return this.m.addSubMenu(charSequence);
    }

    public View b() {
        return this.p;
    }

    @Override // android.view.Menu
    public void clear() {
        this.m.clear();
    }

    @Override // android.view.ContextMenu
    public void clearHeader() {
        this.o = null;
        this.p = null;
    }

    @Override // android.view.Menu
    public void close() {
        this.m.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        return this.m.findItem(i);
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.m.getItem(i);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.m.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.m.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return this.m.performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return this.m.performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        this.m.removeGroup(i);
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        this.m.removeItem(i);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        this.m.setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        this.m.setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        this.m.setGroupVisible(i, z);
    }

    @Override // android.view.ContextMenu
    public ContextMenu setHeaderIcon(int i) {
        return this;
    }

    @Override // android.view.ContextMenu
    public ContextMenu setHeaderTitle(int i) {
        this.o = this.n.getString(i);
        return this;
    }

    @Override // android.view.ContextMenu
    public ContextMenu setHeaderView(View view) {
        this.p = view;
        return this;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.m.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public int size() {
        return this.m.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return this.m.add(i);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return this.m.addSubMenu(i);
    }

    @Override // android.view.ContextMenu
    public ContextMenu setHeaderIcon(Drawable drawable) {
        return this;
    }

    @Override // android.view.ContextMenu
    public ContextMenu setHeaderTitle(CharSequence charSequence) {
        this.o = charSequence;
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return this.m.add(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return this.m.addSubMenu(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return this.m.add(i, i2, i3, i4);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return this.m.addSubMenu(i, i2, i3, i4);
    }
}
