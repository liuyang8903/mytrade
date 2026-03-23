package defpackage;

import android.os.Bundle;
import defpackage.u5;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class x93 implements u5.d {
    public static final x93 p = new x93(new u93());
    private final String m = null;
    private final boolean n;
    private final String o;

    public x93(u93 u93Var) {
        this.n = u93Var.a.booleanValue();
        this.o = u93Var.b;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", this.n);
        bundle.putString("log_session_id", this.o);
        return bundle;
    }

    final /* synthetic */ boolean b() {
        return this.n;
    }

    final /* synthetic */ String c() {
        return this.o;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x93)) {
            return false;
        }
        x93 x93Var = (x93) obj;
        return sp1.a(null, null) && this.n == x93Var.n && sp1.a(this.o, x93Var.o);
    }

    public final int hashCode() {
        return sp1.b(null, Boolean.valueOf(this.n), this.o);
    }
}
