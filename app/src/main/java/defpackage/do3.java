package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class do3 extends BasePendingResult {
    private final xe2 n;

    public do3(yx0 yx0Var, xe2 xe2Var) {
        super(yx0Var);
        this.n = xe2Var;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final xe2 c(Status status) {
        return this.n;
    }
}
