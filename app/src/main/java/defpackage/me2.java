package defpackage;

import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class me2 extends le2 {
    me2() {
    }

    @Override // defpackage.le2
    void b(View view) {
        if (this.c == null || this.d.isEmpty() || !j()) {
            return;
        }
        view.invalidate();
    }

    @Override // defpackage.le2
    boolean j() {
        return true;
    }
}
