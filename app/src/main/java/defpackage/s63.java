package defpackage;

import android.os.Looper;
import com.google.android.gms.common.api.internal.a;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class s63 extends c63 {
    private final ot0 c;

    public s63(ot0 ot0Var) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.c = ot0Var;
    }

    @Override // defpackage.ut0
    public final a a(a aVar) {
        return this.c.e(aVar);
    }

    @Override // defpackage.ut0
    public final Looper c() {
        return this.c.k();
    }
}
