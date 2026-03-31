package defpackage;

import android.os.Bundle;
import defpackage.v5;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class bq3 implements v5.d {
    public static final bq3 p = new bq3(new yp3());
    private final String m = null;
    private final boolean n;
    private final String o;

    public bq3(yp3 yp3Var) {
        this.n = yp3Var.a.booleanValue();
        this.o = yp3Var.b;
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
        if (!(obj instanceof bq3)) {
            return false;
        }
        bq3 bq3Var = (bq3) obj;
        return rx1.a(null, null) && this.n == bq3Var.n && rx1.a(this.o, bq3Var.o);
    }

    public final int hashCode() {
        return rx1.b(null, Boolean.valueOf(this.n), this.o);
    }
}
