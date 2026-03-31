package defpackage;

import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class q34 extends ContentObserver {
    final /* synthetic */ r34 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q34(r34 r34Var, Handler handler) {
        super(null);
        this.a = r34Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.f();
    }
}
