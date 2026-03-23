package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class z73 extends BasePendingResult {
    private final c52 n;

    public z73(ut0 ut0Var, c52 c52Var) {
        super(ut0Var);
        this.n = c52Var;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final c52 c(Status status) {
        return this.n;
    }
}
