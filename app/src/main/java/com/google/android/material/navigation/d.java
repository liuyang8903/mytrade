package com.google.android.material.navigation;

import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.j;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class d {
    private final androidx.appcompat.view.menu.e a;
    private int c = 0;
    private int d = 0;
    private int e = 0;
    private final List b = new ArrayList();

    d(androidx.appcompat.view.menu.e eVar) {
        this.a = eVar;
        f();
    }

    public int a() {
        return this.c;
    }

    public MenuItem b(int i) {
        return (MenuItem) this.b.get(i);
    }

    public int c() {
        return this.d;
    }

    public int d() {
        return this.e;
    }

    public boolean e(MenuItem menuItem, j jVar, int i) {
        return this.a.P(menuItem, jVar, i);
    }

    public void f() {
        this.b.clear();
        this.c = 0;
        this.d = 0;
        this.e = 0;
        for (int i = 0; i < this.a.size(); i++) {
            MenuItem item = this.a.getItem(i);
            if (item.hasSubMenu()) {
                if (!this.b.isEmpty()) {
                    if (!(this.b.get(r3.size() - 1) instanceof a) && item.isVisible()) {
                        this.b.add(new a());
                    }
                }
                this.b.add(item);
                SubMenu subMenu = item.getSubMenu();
                for (int i2 = 0; i2 < subMenu.size(); i2++) {
                    MenuItem item2 = subMenu.getItem(i2);
                    if (!item.isVisible()) {
                        item2.setVisible(false);
                    }
                    this.b.add(item2);
                    this.c++;
                    if (item2.isVisible()) {
                        this.d++;
                    }
                }
                this.b.add(new a());
            } else {
                this.b.add(item);
                this.c++;
                if (item.isVisible()) {
                    this.d++;
                    this.e++;
                }
            }
        }
        if (this.b.isEmpty()) {
            return;
        }
        if (this.b.get(r0.size() - 1) instanceof a) {
            this.b.remove(r0.size() - 1);
        }
    }

    public int g() {
        return this.b.size();
    }
}
