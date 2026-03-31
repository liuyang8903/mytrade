package defpackage;

import android.os.Looper;
import com.google.android.gms.common.api.internal.a;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class wm3 extends gm3 {
    private final sx0 c;

    public wm3(sx0 sx0Var) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.c = sx0Var;
    }

    @Override // defpackage.yx0
    public final a a(a aVar) {
        return this.c.e(aVar);
    }

    @Override // defpackage.yx0
    public final Looper c() {
        return this.c.k();
    }
}
