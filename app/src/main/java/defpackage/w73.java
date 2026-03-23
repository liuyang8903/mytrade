package defpackage;

import android.content.Intent;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class w73 extends y73 {
    final /* synthetic */ Intent m;
    final /* synthetic */ n61 n;

    w73(Intent intent, n61 n61Var, int i) {
        this.m = intent;
        this.n = n61Var;
    }

    @Override // defpackage.y73
    public final void a() {
        Intent intent = this.m;
        if (intent != null) {
            this.n.startActivityForResult(intent, 2);
        }
    }
}
