package defpackage;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class jd4 extends ws3 {
    private final Callable o;

    public jd4(String str, Callable callable) {
        super("internal.appMetadata");
        this.o = callable;
    }

    @Override // defpackage.ws3
    public final rt3 b(v14 v14Var, List list) {
        try {
            return p44.b(this.o.call());
        } catch (Exception unused) {
            return rt3.e;
        }
    }
}
