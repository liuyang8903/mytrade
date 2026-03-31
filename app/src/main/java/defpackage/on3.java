package defpackage;

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class on3 extends co3 {
    final /* synthetic */ Intent m;
    final /* synthetic */ Activity n;
    final /* synthetic */ int o;

    on3(Intent intent, Activity activity, int i) {
        this.m = intent;
        this.n = activity;
        this.o = i;
    }

    @Override // defpackage.co3
    public final void a() {
        Intent intent = this.m;
        if (intent != null) {
            this.n.startActivityForResult(intent, this.o);
        }
    }
}
