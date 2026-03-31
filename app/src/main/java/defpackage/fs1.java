package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.g;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fs1 extends e {
    private final Class N;
    private final int O;
    private final boolean P;

    public fs1(Context context, Class cls, int i, boolean z) {
        super(context);
        this.N = cls;
        this.O = i;
        this.P = z;
    }

    @Override // androidx.appcompat.view.menu.e
    protected MenuItem a(int i, int i2, int i3, CharSequence charSequence) {
        if (size() + 1 <= this.O) {
            i0();
            MenuItem a = super.a(i, i2, i3, charSequence);
            h0();
            return a;
        }
        String simpleName = this.N.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + this.O + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.e, android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        if (this.P) {
            g gVar = (g) a(i, i2, i3, charSequence);
            hs1 hs1Var = new hs1(w(), this, gVar);
            gVar.x(hs1Var);
            return hs1Var;
        }
        throw new UnsupportedOperationException(this.N.getSimpleName() + " does not support submenus");
    }
}
