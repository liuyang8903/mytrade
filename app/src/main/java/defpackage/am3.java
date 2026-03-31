package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import defpackage.x12;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class am3 implements x12.a {
    final /* synthetic */ BasePendingResult a;
    final /* synthetic */ em3 b;

    am3(em3 em3Var, BasePendingResult basePendingResult) {
        this.b = em3Var;
        this.a = basePendingResult;
    }

    @Override // x12.a
    public final void a(Status status) {
        Map map;
        map = this.b.a;
        map.remove(this.a);
    }
}
