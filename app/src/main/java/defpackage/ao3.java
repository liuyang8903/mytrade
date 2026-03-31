package defpackage;

import android.content.Intent;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ao3 extends co3 {
    final /* synthetic */ Intent m;
    final /* synthetic */ mb1 n;

    ao3(Intent intent, mb1 mb1Var, int i) {
        this.m = intent;
        this.n = mb1Var;
    }

    @Override // defpackage.co3
    public final void a() {
        Intent intent = this.m;
        if (intent != null) {
            this.n.startActivityForResult(intent, 2);
        }
    }
}
