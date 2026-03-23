package defpackage;

import androidx.lifecycle.x;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class d82 {
    private z80 a;
    private x b;
    private final boolean c;

    public d82(z80 z80Var) {
        this.c = z80Var != null;
        this.a = z80Var;
    }

    public void a() {
        this.a = null;
    }

    public boolean b() {
        return this.b == null && this.a == null;
    }

    public void c(z80 z80Var) {
        mw1.d(this.c, "setExtras should only be called for an Activity that extends ComponentActivity", new Object[0]);
        if (this.b != null) {
            return;
        }
        this.a = z80Var;
    }
}
