package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import defpackage.pt1;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class w53 implements pt1.a {
    final /* synthetic */ BasePendingResult a;
    final /* synthetic */ a63 b;

    w53(a63 a63Var, BasePendingResult basePendingResult) {
        this.b = a63Var;
        this.a = basePendingResult;
    }

    @Override // pt1.a
    public final void a(Status status) {
        Map map;
        map = this.b.a;
        map.remove(this.a);
    }
}
