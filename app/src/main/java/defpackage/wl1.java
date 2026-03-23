package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.g;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class wl1 extends e {
    private final Class N;
    private final int O;

    public wl1(Context context, Class cls, int i) {
        super(context);
        this.N = cls;
        this.O = i;
    }

    @Override // androidx.appcompat.view.menu.e
    protected MenuItem a(int i, int i2, int i3, CharSequence charSequence) {
        if (size() + 1 <= this.O) {
            i0();
            MenuItem a = super.a(i, i2, i3, charSequence);
            if (a instanceof g) {
                ((g) a).t(true);
            }
            h0();
            return a;
        }
        String simpleName = this.N.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + this.O + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.e, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.N.getSimpleName() + " does not support submenus");
    }
}
