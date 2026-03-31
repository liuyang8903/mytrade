package defpackage;

import androidx.lifecycle.x;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ti2 {
    private la0 a;
    private x b;
    private final boolean c;

    public ti2(la0 la0Var) {
        this.c = la0Var != null;
        this.a = la0Var;
    }

    public void a() {
        this.a = null;
    }

    public boolean b() {
        return this.b == null && this.a == null;
    }

    public void c(la0 la0Var) {
        z42.d(this.c, "setExtras should only be called for an Activity that extends ComponentActivity", new Object[0]);
        if (this.b != null) {
            return;
        }
        this.a = la0Var;
    }
}
