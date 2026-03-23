package defpackage;

import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class nn3 extends ContentObserver {
    final /* synthetic */ on3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    nn3(on3 on3Var, Handler handler) {
        super(null);
        this.a = on3Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.f();
    }
}
